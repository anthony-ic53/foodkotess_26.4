import re
import json
import os

def generar_item_texture():
    # 1. Leer el archivo Java
    try:
        with open("ModItems.java", "r", encoding="utf-8") as f:
            items_text = f.read()
    except FileNotFoundError:
        print("Error: Asegúrate de tener ModItems.java en esta carpeta.")
        return

    # 2. Expresión regular para encontrar los nombres entre comillas
    # Busca 'ITEMS.registerItem("nombre"' o 'ITEMS.register("nombre"'
    pattern = re.compile(r'ITEMS\.register(?:Item)?\("([\w_]+)"')
    
    texture_data = {}
    contador = 0
    
    # 3. Extraer cada nombre y crear su ruta de textura
    for match in pattern.finditer(items_text):
        item_id = match.group(1)
        
        # Asignamos la llave con tu identificador y la ruta a la imagen
        texture_data[f"foodkotess:{item_id}"] = {
            "textures": f"textures/items/{item_id}"
        }
        contador += 1

    # 4. Estructura principal del archivo JSON para Bedrock
    item_texture_json = {
        "resource_pack_name": "foodkotess_resource_pack",
        "texture_name": "atlas.items",
        "texture_data": texture_data
    }

    # 5. Guardar el archivo exactamente al lado de este script
    ruta_script = os.path.dirname(os.path.abspath(__file__))
    ruta_salida = os.path.join(ruta_script, "item_texture.json")

    with open(ruta_salida, "w", encoding="utf-8") as out:
        # json.dump se encarga de darle el formato bonito con indentación
        json.dump(item_texture_json, out, indent=2, ensure_ascii=False)

    print(f"¡Éxito! Se generó el archivo item_texture.json con {contador} texturas vinculadas.")
    print(f"Puedes encontrarlo aquí: {ruta_salida}")

# Ejecutar el script
generar_item_texture()