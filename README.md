# Baritone UI - Fabric 1.21.8 Mod

为 Baritone 添加图形界面的 Fabric mod，支持自动寻路、自动挖掘、自动寻找、Goto、种子设置等功能。

## 功能特性

- **自动寻路 (Pathfinding)**: 自动寻路到指定坐标
- **自动挖掘 (Mining)**: 自动寻找并挖掘指定方块
- **自动寻找 (Finding)**: 自动寻找最近的指定方块
- **Goto 命令**: 传送到指定坐标
- **种子设置**: 查看或设置世界种子
- **停止操作**: 停止所有 Baritone 自动化操作

## 安装要求

1. Minecraft 1.21.8
2. Fabric Loader 0.16.14+
3. Fabric API 0.116.0+1.21.8
4. Baritone Fabric 1.21.8-SNAPSHOT

## 使用方法

1. 将编译好的 `baritone-ui-1.0.0.jar` 放入 `.minecraft/mods/` 文件夹
2. 确保已安装 Fabric API 和 Baritone
3. 启动 Minecraft
4. 在游戏中按 **P 键** 打开 Baritone UI 控制面板
5. 点击相应按钮控制 Baritone 功能

## 构建步骤

```bash
# 1. 克隆或下载此项目
cd BaritoneUI

# 2. 构建 mod
./gradlew build

# 3. 构建完成的 jar 文件位于
# build/libs/baritone-ui-1.0.0.jar
```

## 按键绑定

- **P 键**: 打开/关闭 Baritone UI 控制面板

## 自定义

你可以修改 `BaritoneScreen.java` 中的按钮功能，添加更多 Baritone API 调用。

## 注意事项

- 此 mod 仅支持客户端
- 需要 Baritone Fabric 版本
- 部分功能可能需要在单人世界或有权限的服务器中使用

## 技术支持

- Baritone GitHub: https://github.com/cabaletta/baritone
- Fabric Wiki: https://fabricmc.net/wiki/
