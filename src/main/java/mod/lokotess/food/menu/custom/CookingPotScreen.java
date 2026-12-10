package mod.lokotess.food.menu.custom;

import mod.lokotess.food.FoodKotess;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class CookingPotScreen extends AbstractContainerScreen<CookingPotMenu> {
    private static final Identifier GUI_TEXTURE =
            Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID,"textures/gui/cooking_pot/cooking_pot.png");
    private static final Identifier ARROW_TEXTURE =
            Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID,"textures/gui/cooking_pot/burn_progress.png");
    private static final Identifier FIRE_TEXTURE =
            Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID,"textures/gui/cooking_pot/lit_progress.png");
    private static final Identifier WATER_BAR_TEXTURE =
            Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID,"textures/gui/cooking_pot/water_bar.png");
    private static final Identifier OIL_BAR_TEXTURE =
            Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID,"textures/gui/cooking_pot/oil_bar.png");

    public CookingPotScreen(CookingPotMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    protected void init() {
        super.init();
        this.titleLabelX = (this.imageWidth - this.font.width(this.title)) / 2;
    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor graphics, int xm, int ym) {
        super.extractLabels(graphics, xm, ym);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractBackground(graphics, mouseX, mouseY, a);
        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        graphics.blit(RenderPipelines.GUI_TEXTURED, GUI_TEXTURE, x, y, 0, 0, imageWidth, imageHeight, 256, 256);

        renderWaterBar(graphics, x, y);
        renderFireProgress(graphics, x, y);
        renderArrowProgress(graphics, x, y);
    }

    private void renderWaterBar(GuiGraphicsExtractor guiGraphics, int x, int y) {

        int oilLevel = menu.getScaledOilLevel();
        if (oilLevel > 0) {
            guiGraphics.blit(RenderPipelines.GUI_TEXTURED, OIL_BAR_TEXTURE,
                    x + 19, y + 51,
                    0, 0,
                    oilLevel, 4,
                    18, 4);
            return;
        }
        int waterLevel = menu.getScaledWaterLevel();
        if (waterLevel > 0) {
            guiGraphics.blit(RenderPipelines.GUI_TEXTURED, WATER_BAR_TEXTURE,
                    x + 19, y + 51,
                    0, 0,
                    waterLevel, 4,
                    18, 4);
        }
    }

    private void renderFireProgress(GuiGraphicsExtractor guiGraphics, int x, int y) {
        if(menu.hasFuel()) {
            int litProgress = menu.getScaledLitProgress();
            guiGraphics.blit(RenderPipelines.GUI_TEXTURED, FIRE_TEXTURE,
                    x + 56, y + 36 + 14 - litProgress,
                    0, 14 - litProgress,
                    14, litProgress,
                    14, 14);
        }
    }

    private void renderArrowProgress(GuiGraphicsExtractor guiGraphics, int x, int y) {
        if(menu.isCrafting()) {
            int arrowProgress = menu.getScaledArrowProgress();
            guiGraphics.blit(RenderPipelines.GUI_TEXTURED, ARROW_TEXTURE,
                    x + 79, y + 34,
                    0, 0,
                    arrowProgress, 16,
                    24, 16);
        }
    }
}