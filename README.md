<div align="center">

<img src="docs/brand/icon.png" width="92" alt="Aerial TV 图标">

# Aerial TV · Vidda C5 Pro Max 社区版

**专为 Vidda C5 Pro Max 实机适配、面向 C5 系列用户打造的轻量、干净、可定制 Android TV 桌面。**

[![Release](https://img.shields.io/github/v/release/Alfred-lei/aerial-tv-c5?style=flat-square)](https://github.com/Alfred-lei/aerial-tv-c5/releases/latest)
[![MIT](https://img.shields.io/badge/license-MIT-blue?style=flat-square)](LICENSE)
[![Test](https://img.shields.io/badge/unit%20tests-908%20checks%20passed-2ea44f?style=flat-square)](docs/TEST-REPORT.md)

**[下载 APK](https://github.com/Alfred-lei/aerial-tv-c5/releases/latest)** · [安装与恢复](docs/INSTALL.md) · [更新记录](CHANGELOG-C5.md) · [English](README.en.md)

</div>

> 非官方社区衍生项目，基于 [pengchujin/aerial-tv](https://github.com/pengchujin/aerial-tv) 2.38，保留上游 MIT 许可与原作者署名。不是 Vidda、海信、Apple 或 Aerial 原作者的官方产品。

## 实机界面

以下为历史实机界面示意（C5.7；C5.11 已重构控制中心，界面有变化），截图来自 Vidda C5 Pro Max（Android 14 / Q1024），非设计效果图。首页与控制中心为原始 1920 × 1080 截图；个性化设置仅裁切掉含局域网配置二维码的右侧区域。

| 首页 · 待机 | 首页 · 遥控器焦点 |
| --- | --- |
| ![待机首页](docs/screenshots/home-idle.png) | ![遥控器焦点](docs/screenshots/home-focus.png) |
| **控制中心 · 实时资源监测** | **个性化 · 时钟与日期** |
| ![控制中心](docs/screenshots/control-center.png) | ![时钟设置](docs/screenshots/clock-settings.png) |

[查看布局设置实机截图](docs/screenshots/layout-settings.png)


## 设计理念

在保留 Aerial 原有简洁桌面、遥控操作、壁纸及应用管理能力的基础上，为投影机提供克制的玻璃化视觉与实用设备状态。无需 Root 即可安装体验，不以删除系统应用或修改固件换取所谓性能提升。

| 模块 | 社区版增强 |
| --- | --- |
| 首页 | 透明、磨砂、关闭三档底板；四种焦点样式（含无边框玻璃）；共享滑动焦点，静置 4.5 秒收起视觉效果 |
| 图标 | 优先使用厂商原始横版图标，保留原始色彩；自定义图标优先 |
| 状态区域 | 自定义时钟大小、日期、农历、天气、实时网速及 RAM 剩余/已用/占用率，下滑自动隐藏，避免遮挡应用 |
| 控制中心 | 模块化玻璃卡片；信号源、网络、图像模式、声音模式、亮度设置入口、实时内存与 CPU、一键清理；右上角进入桌面设置，不再重复个性化按钮 |
| 手机设置 | 局域网二维码配对入口；端口 8791–8795 回退 |
| 安装 | 独立包名，可与原厂桌面共存；标准版可由系统选择 HOME，守护版不注册 HOME；首次体验保留原厂桌面 |

## 兼容性与验证

| 设备 / 环境 | 状态 |
| --- | --- |
| Vidda C5 Pro Max（VL7S-PRO，Android 14，JUOS 2.09 / Q1024） | 已实机验证桌面、焦点、控制中心及原厂清理入口 |
| 其他 C5 机型、其他电视及固件 | 尚未实机验证；欢迎反馈实际型号、系统版本和复现步骤 |
| 自动化 | 标准与守护两套共 908 次单元测试通过（每套 454 项）；Release 构建、R8 与 lintVital 通过 |

实机使用同源代码的本机升级签名包完成测试；公开发行包已独立签名并验证，尚未在独立 C5 全新安装环境完成同等测试。详见 [验收报告](docs/TEST-REPORT.md)。

**内存/CPU 数值是真实采样，不是模拟数据。** CPU 不可读取时显示「—」；控制中心关闭后停止采样。一键清理仅在厂商提供受支持入口时显示，使用原厂清理界面，不提供静默强杀应用。

## 安装

1. 在 [Releases](https://github.com/Alfred-lei/aerial-tv-c5/releases/latest) 下载 **Aerial-TV-C5-2.38-c5.11-standard.apk**，核对 SHA-256。之前安装 guard 版的用户下载 **Aerial-TV-C5-2.38-c5.11-guard.apk**，保持原安装方式。
2. 通过投影机支持的 USB 应用安装方式，或通过 ADB 无线安装。
3. 在原厂应用列表打开 Aerial，先体验；如固件不允许标准 HOME 包，再选择 guard 兼容版。
4. 保留原厂桌面；不要执行删除/冻结系统应用、root 或更改工程菜单项目等操作。

完整步骤及卸载恢复见 [安装指南](docs/INSTALL.md)。旧本机调试/升级签名包、上游原版与公开签名包的升级关系不同，遇到签名冲突时不要直接卸载以免丢失设置。

## 构建与贡献

JDK 17、Android SDK 36；使用 Gradle Wrapper：

```bash
./gradlew :app:testGuardDebugUnitTest :app:assembleGuardRelease
```

Windows：

```powershell
.\gradlew.bat :app:testGuardDebugUnitTest :app:assembleGuardRelease
```

APK 位于 `app/build/outputs/apk/guard/release/`。未配置个人签名密钥时，本地构建使用调试证书，不能覆盖正式包。仅公开社区发行 APK；不分发 Lite 或 standard 构建。详细权限与第三方服务见 [安全与隐私](SECURITY.md)。

欢迎通过 [Issues](https://github.com/Alfred-lei/aerial-tv-c5/issues) 提交问题。请附机型、固件、版本、操作步骤和脱敏日志，不要上传家庭网络地址、二维码、序列号或账号信息。

## 许可证与免责声明

基于 [Aerial TV](https://github.com/pengchujin/aerial-tv)，原作者 [pengchujin](https://github.com/pengchujin) 及其贡献者拥有对应版权，完整保留 [MIT License](LICENSE)。Inter 字体遵循 [SIL OFL](FONT-LICENSE-OFL.txt)，第三方组件与内容遵守各自许可。本项目独立维护，并非品牌官方产品。

软件按现状提供，不承诺所有设备或固件适配，不承诺性能提升、系统稳定性、售后或未来持续维护。使用前请备份设置；勿为安装本项目修改系统分区、关闭安全机制或卸载原厂桌面。具体见 [免责声明](DISCLAIMER.md)。
