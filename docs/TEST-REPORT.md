# Aerial TV 2.38-c5.8 验收

- C5 Pro Max Android 14 / Q1024：standard 版 2.38-c5.8（versionCode 209）同签名覆盖安装通过。
- 首页：下滑网速/RAM 隐藏；截图核对焦点缩放与图标清晰度，未改变原厂显示参数。
- 控制中心：CPU/RAM 可显示；C5 不显示未能可靠控制原厂音量的滑块。遥控器原厂音量键保留。
- 亮度：验证原厂图像菜单可打开，未发现可靠的独立亮度入口。
- 仅隐藏 C5 诊断及符合条件的会员中心桌面图标，保留系统应用和原厂恢复通道。
- YouTube TV：原始横向图标在手机设置选择后，实机桌面截图验证；这是用户设置，不是 APK 内置专用图标。
- 原厂系统组件保留；无 Root，无系统 APK 修改。公开 guard 版与实机 standard 版的 HOME 注册方式不同，不能以 standard 实测替代 guard 独立安装验收。
- Public guard build: 448 unit tests, 0 failures, 0 errors; R8 and lintVital passed. Signature matches the C5.7 public release; SHA-256: `b6a8911c15cf967487a69c73456e6afa596468839bd6a9cfc65663200e5f9d01`.
