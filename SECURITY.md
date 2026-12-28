# 安全、隐私与第三方服务

- 初次试用只需安装并打开应用，不需要 root、系统权限授权或辅助功能。
- 源自上游的可选桌面守护可能请求辅助功能、通知访问、使用情况访问及其他系统权限，供桌面恢复、启动等功能使用。仅在理解其行为并确有必要时启用。不要盲目照搬高权限 ADB 安装脚本。
- 手机配置通过局域网服务与二维码提供设置入口；请只在可信家庭网络使用，操作完关闭配置页面，不要做公网端口映射。
- 应用继承上游的壁纸、航拍、天气、图标网络服务；启用此类功能可能连接相关第三方服务，受其隐私政策及可用性限制。MIT 代码许可不代表第三方媒体的再分发权。
- 本社区包独立包名，已禁用上游 APK 更新检查；请从本仓库 Releases 获取升级。部分继承的上游链接仍指向原项目服务，请勿由此安装上游 APK 覆盖社区包。
- 控制中心仅显示本机采样的 RAM/CPU；关闭后停止采样。CPU 读取失败显示不可用。内存清理调用受支持的厂商界面。
- 提交公开 Issue 前删去 IP、二维码、设备序列号、账号、密码、访问令牌、个人文件路径和私人日志。
- 安全问题可通过 GitHub 仓库的安全报告渠道（若已启用）私下提交；请勿公开发布可利用细节或隐私数据。

## Third-party notices
Upstream: [pengchujin/aerial-tv](https://github.com/pengchujin/aerial-tv), MIT. Inter font: SIL OFL. AndroidX, Kotlin, Media3, NanoHTTPD and ZXing are distributed under their own respective licenses; dependency versions are in Gradle build files. Original media assets and remote service content retain their respective rights.
