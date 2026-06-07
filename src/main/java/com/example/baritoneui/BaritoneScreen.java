package com.example.baritoneui;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

public class BaritoneScreen extends Screen {
    private Screen parent;
    private boolean baritoneLoaded;
    private TextFieldWidget xField;
    private TextFieldWidget yField;
    private TextFieldWidget zField;
    private TextFieldWidget mineBlockField;  // 挖掘方块输入
    private TextFieldWidget findItemField;   // 寻找物品输入
    private boolean elytraFlying = false;

    public BaritoneScreen(Text title) {
        super(title);
        this.parent = null;
        this.baritoneLoaded = FabricLoader.getInstance().isModLoaded("baritone");
    }

    @Override
    protected void init() {
        int bw = 150;
        int bh = 20;
        
        // ===== 坐标输入 =====
        this.addDrawableChild(ButtonWidget.builder(Text.literal("目标坐标 X Y Z:"), button -> {})
            .dimensions(this.width / 2 - 80, 60, 160, bh)
            .build());
        
        this.xField = new TextFieldWidget(this.textRenderer, this.width/2-90, 85, 50, bh, Text.literal("X"));
        this.xField.setText("0");
        this.addDrawableChild(this.xField);
        
        this.yField = new TextFieldWidget(this.textRenderer, this.width/2-15, 85, 50, bh, Text.literal("Y"));
        this.yField.setText("64");
        this.addDrawableChild(this.yField);
        
        this.zField = new TextFieldWidget(this.textRenderer, this.width/2+60, 85, 50, bh, Text.literal("Z"));
        this.zField.setText("0");
        this.addDrawableChild(this.zField);

        // ===== 功能按钮 =====
        int by = 120;
        
        // Goto 按钮
        ButtonWidget btnGoto = ButtonWidget.builder(Text.literal("前往坐标 (Goto)"), button -> {
            if (this.baritoneLoaded) {
                sendCommand("#goto " + getCoordText());
            }
        }).dimensions(this.width/2 - bw/2, by, bw, bh).build();
        this.addDrawableChild(btnGoto);

        // Path 按钮
        ButtonWidget btnPath = ButtonWidget.builder(Text.literal("自动寻路 (Path)"), button -> {
            if (this.baritoneLoaded) {
                sendCommand("#path");
            }
        }).dimensions(this.width/2 - bw/2, by + 25, bw, bh).build();
        this.addDrawableChild(btnPath);

        // ===== 挖掘区块 =====
        int mineY = by + 55;
        this.addDrawableChild(ButtonWidget.builder(Text.literal("挖掘方块:"), button -> {})
            .dimensions(this.width/2 - 80, mineY, 160, bh)
            .build());
        
        // 挖掘方块输入框
        this.mineBlockField = new TextFieldWidget(this.textRenderer, 
            this.width/2 - 80, mineY + 25, 160, bh, Text.literal("block name"));
        this.mineBlockField.setText("diamond_ore");
        this.addDrawableChild(this.mineBlockField);
        
        // Mine 按钮（使用输入框的方块名）
        ButtonWidget btnMine = ButtonWidget.builder(Text.literal("开始挖掘 (Mine)"), button -> {
            if (this.baritoneLoaded) {
                String block = this.mineBlockField.getText();
                sendCommand("#mine " + block);
            }
        }).dimensions(this.width/2 - bw/2, mineY + 50, bw, bh).build();
        this.addDrawableChild(btnMine);

        // ===== 寻找物品区块 =====
        int findY = mineY + 80;
        this.addDrawableChild(ButtonWidget.builder(Text.literal("寻找物品:"), button -> {})
            .dimensions(this.width/2 - 80, findY, 160, bh)
            .build());
        
        // 寻找物品输入框
        this.findItemField = new TextFieldWidget(this.textRenderer, 
            this.width/2 - 80, findY + 25, 160, bh, Text.literal("item name"));
        this.findItemField.setText("diamond");
        this.addDrawableChild(this.findItemField);
        
        // Find 按钮（使用输入框的物品名）
        ButtonWidget btnFind = ButtonWidget.builder(Text.literal("开始寻找 (Find)"), button -> {
            if (this.baritoneLoaded) {
                String item = this.findItemField.getText();
                sendCommand("#find " + item);
            }
        }).dimensions(this.width/2 - bw/2, findY + 50, bw, bh).build();
        this.addDrawableChild(btnFind);

        // ===== 鞘翅飞行模块 =====
        int elytraY = findY + 85;
        
        this.addDrawableChild(ButtonWidget.builder(Text.literal("=== 鞘翅飞行 ==="), button -> {})
            .dimensions(this.width/2 - bw/2, elytraY, bw, bh)
            .build());
        
        // 启动鞘翅飞行
        ButtonWidget btnElytraStart = ButtonWidget.builder(Text.literal("启动鞘翅飞行"), button -> {
            if (this.baritoneLoaded) {
                this.elytraFlying = true;
                sendCommand("#elytra");
                sendMessage("鞘翅飞行已启动（确保装备鞘翅和烟花）");
            }
        }).dimensions(this.width/2 - bw/2, elytraY + 25, bw, bh).build();
        this.addDrawableChild(btnElytraStart);
        
        // 停止鞘翅飞行
        ButtonWidget btnElytraStop = ButtonWidget.builder(Text.literal("停止鞘翅飞行"), button -> {
            if (this.baritoneLoaded) {
                this.elytraFlying = false;
                sendCommand("#stop");
                sendMessage("鞘翅飞行已停止");
            }
        }).dimensions(this.width/2 - bw/2, elytraY + 50, bw, bh).build();
        this.addDrawableChild(btnElytraStop);

        // 停止所有操作
        ButtonWidget btnStop = ButtonWidget.builder(Text.literal("停止所有操作 (STOP)"), button -> {
            if (this.baritoneLoaded) {
                this.elytraFlying = false;
                sendCommand("#stop");
            }
        }).dimensions(this.width/2 - bw/2, elytraY + 80, bw, bh).build();
        this.addDrawableChild(btnStop);

        // 返回按钮
        ButtonWidget btnBack = ButtonWidget.builder(Text.literal("返回"), button -> {
            this.close();
        }).dimensions(this.width/2 - bw/2, elytraY + 110, bw, bh).build();
        this.addDrawableChild(btnBack);
    }
    
    private void sendCommand(String cmd) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.getNetworkHandler() == null) {
            return;
        }
        // 真正发送命令让 Baritone 执行
        client.getNetworkHandler().sendChatMessage(cmd);
    }
    
    private String getCoordText() {
        return this.xField.getText() + " " + this.yField.getText() + " " + this.zField.getText();
    }

    private void sendMessage(String message) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null) {
            client.player.sendMessage(Text.literal(message), false);
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // 半透明黑色背景
        context.fill(0, 0, this.width, this.height, 0x90000000);
        
        // 标题
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 20, 0x00FF00);
        
        // 副标题
        context.drawCenteredTextWithShadow(this.textRenderer, 
            Text.literal("Baritone UI - Control Panel"), 
            this.width / 2, 35, 0xCCCCCC);
        
        // Baritone 状态
        Text statusText = this.baritoneLoaded ? 
            Text.literal("Baritone 已加载") : 
            Text.literal("Baritone 未加载");
        int statusColor = this.baritoneLoaded ? 0x00FF00 : 0xFF0000;
        context.drawCenteredTextWithShadow(this.textRenderer, statusText, this.width / 2, 50, statusColor);
        
        // 鞘翅飞行状态
        if (this.elytraFlying) {
            context.drawCenteredTextWithShadow(this.textRenderer, 
                Text.literal("鞘翅飞行中..."), this.width / 2, 65, 0x00FF00);
        }
        
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() {
        MinecraftClient.getInstance().setScreen(this.parent);
    }
}
