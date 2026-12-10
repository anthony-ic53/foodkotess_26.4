import re
import os

def generar_jsons_bedrock():
    # 1. Leer los archivos Java
    try:
        with open("ModFoodProperties.java", "r", encoding="utf-8") as f:
            food_props_text = f.read()
        with open("ModItems.java", "r", encoding="utf-8") as f:
            items_text = f.read()
    except FileNotFoundError:
        print("Error: Asegúrate de tener ModFoodProperties.java y ModItems.java en esta carpeta.")
        return

    # 2. Extraer las propiedades de ModFoodProperties
    properties = {}
    prop_pattern = re.compile(r'public static final FoodProperties (\w+).*?nutrition\((\d+)\).*?saturationModifier\(([\d\.]+)f\)(.*?)\.build\(\)')
    for match in prop_pattern.finditer(food_props_text):
        name = match.group(1)
        nut = int(match.group(2))
        sat = float(match.group(3))
        always = "alwaysEdible" in match.group(4)
        properties[name] = {"nutrition": nut, "saturation_modifier": sat, "can_always_eat": always}

    # 3. Propiedades base de Vanilla
    vanilla_props = {
        "Foods.BAKED_POTATO": {"nutrition": 5, "saturation_modifier": 0.6, "can_always_eat": False},
        "Foods.COOKIE": {"nutrition": 2, "saturation_modifier": 0.1, "can_always_eat": False},
        "Foods.COOKED_PORKCHOP": {"nutrition": 8, "saturation_modifier": 0.8, "can_always_eat": False},
        "Foods.RABBIT": {"nutrition": 3, "saturation_modifier": 0.3, "can_always_eat": False},
        "Foods.COOKED_RABBIT": {"nutrition": 5, "saturation_modifier": 0.6, "can_always_eat": False},
        "Foods.RABBIT_STEW": {"nutrition": 10, "saturation_modifier": 0.6, "can_always_eat": False},
        "Foods.BREAD": {"nutrition": 5, "saturation_modifier": 0.6, "can_always_eat": False},
        "Foods.CHICKEN": {"nutrition": 2, "saturation_modifier": 0.3, "can_always_eat": False},
        "Foods.COOKED_CHICKEN": {"nutrition": 6, "saturation_modifier": 0.6, "can_always_eat": False},
        "Foods.MELON_SLICE": {"nutrition": 2, "saturation_modifier": 0.3, "can_always_eat": False},
        "Foods.BEETROOT": {"nutrition": 1, "saturation_modifier": 1.2, "can_always_eat": False},
        "Foods.BEEF": {"nutrition": 3, "saturation_modifier": 0.3, "can_always_eat": False},
        "Foods.COOKED_BEEF": {"nutrition": 8, "saturation_modifier": 0.8, "can_always_eat": False},
        "Foods.POTATO": {"nutrition": 1, "saturation_modifier": 0.3, "can_always_eat": False},
        "Foods.APPLE": {"nutrition": 4, "saturation_modifier": 0.3, "can_always_eat": False},
        "Foods.SALMON": {"nutrition": 2, "saturation_modifier": 0.1, "can_always_eat": False},
        "Foods.COOKED_SALMON": {"nutrition": 6, "saturation_modifier": 0.8, "can_always_eat": False},
    }

    # 4. Asegurar que la carpeta se cree al lado del script (solución de rutas absolutas)
    ruta_script = os.path.dirname(os.path.abspath(__file__))
    ruta_salida = os.path.join(ruta_script, "bedrock_items")
    os.makedirs(ruta_salida, exist_ok=True)

    # 5. Nuevo Molde: Atrapa el nombre y todo el bloque hasta el ";"
    item_pattern = re.compile(r'ITEMS\.register(?:Item)?\("([\w_]+)",\s*([^;]+)\);', re.DOTALL)
    
    contador = 0
    for match in item_pattern.finditer(items_text):
        item_id = match.group(1)
        codigo_item = match.group(2).strip()

        # Valores por defecto para cualquier ítem
        stack_size = 64
        converts_to = None
        is_food = False
        is_drink = False
        nut = 4
        sat = 0.6
        always = False

        # Solo buscamos propiedades avanzadas si NO es un Item::new
        if "Item::new" not in codigo_item:
            
            # Buscar el tamaño máximo del stack sin importar dónde esté
            stack_match = re.search(r'\.stacksTo\((\d+)\)', codigo_item)
            if stack_match:
                stack_size = int(stack_match.group(1))

            # Buscar convertsTo O craftRemainder (en Bedrock ambos suelen ser lo que te queda en la mano)
            convert_match = re.search(r'\.(?:usingConvertsTo|craftRemainder)\([A-Za-z_]+\.([A-Z0-9_]+)\)', codigo_item)
            if convert_match:
                item_convert = convert_match.group(1).lower()
                converts_to = f"minecraft:{item_convert}"

            # Detectar si es una bebida basándonos en su nombre o si te devuelve una botella/balde
            if "bottle" in item_id or "bucket" in item_id or "beer" in item_id or "drink" in codigo_item.lower():
                is_drink = True
            if converts_to and ("bottle" in converts_to or "bucket" in converts_to):
                is_drink = True

            # Buscar .food y extraer el nombre de la propiedad
            food_match = re.search(r'\.food\((?:ModFoodProperties|Foods)\.([A-Z0-9_]+)', codigo_item)
            if food_match:
                is_food = True
                prop_key = food_match.group(1)
                
                # Asignar los valores correctos
                if prop_key in properties:
                    nut = properties[prop_key]["nutrition"]
                    sat = properties[prop_key]["saturation_modifier"]
                    always = properties[prop_key]["can_always_eat"]
                elif prop_key in vanilla_props:
                    nut = vanilla_props[prop_key]["nutrition"]
                    sat = vanilla_props[prop_key]["saturation_modifier"]
                    always = vanilla_props[prop_key]["can_always_eat"]

        # 6. Construir los componentes finales del JSON
        componentes = f'\n      "minecraft:max_stack_size": {stack_size},'
        componentes += f'\n      "minecraft:icon": "foodkotess:{item_id}"'
        
        # Agregar bloque de comida si lo detectó
        if is_food or (is_drink and nut > 0):
            always_str = "true" if always else "false"
            convert_str = f',\n        "using_converts_to": "{converts_to}"' if converts_to else ""
            
            comida_json = f"""\n      "minecraft:food": {{
        "nutrition": {nut},
        "saturation_modifier": {sat},
        "can_always_eat": {always_str}{convert_str}
      }},"""
            anim = "drink" if is_drink else "eat"
            uso_json = f"""\n      "minecraft:use_modifiers": {{
        "use_duration": 1.6,
        "movement_modifier": 0.35
      }},
      "minecraft:use_animation": "{anim}","""
            componentes = comida_json + uso_json + componentes

        # Unir todo el JSON final       
        json_output = f"""{{
  "format_version": "1.21.0",
  "minecraft:item": {{
    "description": {{
      "identifier": "foodkotess:{item_id}",
      "menu_category": {{
        "category": "nature"
      }}
    }},
    "components": {{{componentes}
    }}
  }}
}}"""
        # Guardar archivo
        with open(os.path.join(ruta_salida, f"{item_id}.json"), "w", encoding="utf-8") as out:
            out.write(json_output)
            contador += 1

    print(f"¡Éxito! Se generaron {contador} archivos JSON correctamente. Revisa la carpeta: {ruta_salida}")

generar_jsons_bedrock()