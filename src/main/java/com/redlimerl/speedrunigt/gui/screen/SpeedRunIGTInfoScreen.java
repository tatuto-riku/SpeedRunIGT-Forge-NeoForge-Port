package com.redlimerl.speedrunigt.gui.screen;

import com.redlimerl.speedrunigt.SpeedRunIGT;
import com.redlimerl.speedrunigt.utils.ButtonWidgetHelper;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Util;

import java.util.Locale;

import static com.redlimerl.speedrunigt.SpeedRunIGTUpdateChecker.*;

public class SpeedRunIGTInfoScreen extends Screen {

    private final Screen parent;

    private ButtonWidget update;

    public SpeedRunIGTInfoScreen(Screen parent) {
        super(Text.translatable("speedrunigt.port.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        checkUpdate();
        assert client != null;
        update = addDrawableChild(ButtonWidgetHelper.create(width / 2 - 155, height - 104, 150, 20, Text.translatable("speedrunigt.menu.download_port_update"), (ButtonWidget button) -> Util.getOperatingSystem().open(UPDATE_URL)));
        update.active = false;
        addDrawableChild(ButtonWidgetHelper.create(width / 2 + 5, height - 104, 150, 20, Text.translatable("speedrunigt.menu.port_releases"), (ButtonWidget button) -> Util.getOperatingSystem().open(SpeedRunIGT.PORT_RELEASES_URL)));

        addDrawableChild(ButtonWidgetHelper.create(width / 2 - 155, height - 80, 150, 20, Text.translatable("speedrunigt.menu.port_repository"), (ButtonWidget button) -> Util.getOperatingSystem().open(SpeedRunIGT.PORT_REPOSITORY_URL)));
        addDrawableChild(ButtonWidgetHelper.create(width / 2 + 5, height - 80, 150, 20, Text.translatable("speedrunigt.menu.report_port_issue"), (ButtonWidget button) -> Util.getOperatingSystem().open(SpeedRunIGT.PORT_ISSUES_URL)));

        addDrawableChild(ButtonWidgetHelper.create(width / 2 - 155, height - 56, 150, 20, Text.translatable("speedrunigt.menu.original_project"), (ButtonWidget button) -> Util.getOperatingSystem().open(SpeedRunIGT.UPSTREAM_REPOSITORY_URL)));
        addDrawableChild(ButtonWidgetHelper.create(width / 2 + 5, height - 56, 150, 20, Text.translatable("speedrunigt.menu.original_support"), (ButtonWidget button) -> Util.getOperatingSystem().open(SpeedRunIGT.UPSTREAM_SUPPORT_URL)));
        addDrawableChild(ButtonWidgetHelper.create(width / 2 - 100, height - 28, 200, 20, ScreenTexts.BACK, (ButtonWidget button) -> client.setScreen(parent)));
    }

    @Override
    public void render(DrawContext drawContext, int mouseX, int mouseY, float delta) {
        // Screen#render already draws and blurs the background on 1.21.1.
        // Drawing the background here as well applied the second blur pass to
        // the information text rendered between the two calls.
        super.render(drawContext, mouseX, mouseY, delta);
        drawContext.getMatrices().push();
        drawContext.getMatrices().scale(1.5F, 1.5F, 1.5F);
        drawContext.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 3, 15, 16777215);
        drawContext.getMatrices().pop();
        drawContext.drawCenteredTextWithShadow(this.textRenderer, Text.translatable("speedrunigt.info.unofficial_port").formatted(Formatting.YELLOW), this.width / 2, 48, 16777215);
        drawContext.drawCenteredTextWithShadow(this.textRenderer, Text.translatable("speedrunigt.info.original_author", "RedLime"), this.width / 2, 62, 16777215);
        drawContext.drawCenteredTextWithShadow(this.textRenderer, Text.translatable("speedrunigt.info.port_maintainer", "tatuto-riku"), this.width / 2, 74, 16777215);
        drawContext.drawCenteredTextWithShadow(this.textRenderer,
                Text.translatable("speedrunigt.info.version", SpeedRunIGT.MOD_VERSION), this.width / 2, 88, 16777215);
        drawContext.drawCenteredTextWithShadow(this.textRenderer,
                Text.translatable("speedrunigt.info.environment"), this.width / 2, 100, 16777215);
        if (UPDATE_STATUS != UpdateStatus.NONE) {
            if (UPDATE_STATUS == UpdateStatus.OUTDATED) {
                update.active = true;
                drawContext.drawCenteredTextWithShadow(this.textRenderer, Text.translatable("speedrunigt.info.available_version", UPDATE_VERSION).formatted(Formatting.YELLOW), this.width / 2, 112, 16777215);
            }
            drawContext.drawCenteredTextWithShadow(this.textRenderer,
                    Text.translatable("speedrunigt.message.update."+UPDATE_STATUS.name().toLowerCase(Locale.ROOT)),
                    this.width / 2, 124, 16777215);
        }

    }

    @Override
    public void close() {
        if (client != null) {
            client.setScreen(parent);
        }
    }
}
