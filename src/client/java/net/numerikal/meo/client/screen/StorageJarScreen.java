package net.numerikal.meo.client.screen;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.numerikal.meo.MEO;
import net.numerikal.meo.menu.StorageJarMenu;

public class StorageJarScreen extends AbstractContainerScreen<StorageJarMenu> {
    private static final Identifier CONTAINER_TEXTURE = MEO.id("textures/gui/container/storage_jar.png");

    public StorageJarScreen(StorageJarMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);

        this.titleLabelX = (this.imageWidth - this.font.width(this.title)) / 2;
    }
    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractBackground(graphics, mouseX, mouseY, delta);
        graphics.blit(RenderPipelines.GUI_TEXTURED, CONTAINER_TEXTURE, this.leftPos, this.topPos, 0.0F, 0.0F, this.imageWidth, this.imageHeight, BACKGROUND_TEXTURE_WIDTH, BACKGROUND_TEXTURE_HEIGHT);
    }
}
