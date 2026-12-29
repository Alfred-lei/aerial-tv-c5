# Aerial TV 2.38-c5.11 验收

- 实机：Vidda C5 Pro Max（VL7S-PRO，Android 14，JUOS 2.09 / Q1024），standard 版 versionCode 212 同签名覆盖安装通过。
- C5.11 控制中心模块布局、右上角桌面设置入口、返回焦点实测通过。C5.10 原厂氛围模式启动和返回实测通过。
- 原厂图像、声音模式走原厂入口，亮度打开图像设置；不模拟亮度/音量。
- 两套单元测试各 454 项，合计 908 次执行，0 failures / 0 errors。standard Release、R8 和 lintVital 构建成功。
- 公开签名与 C5.8 相同，公开发行包未在独立新设备全新安装。guard 与 standard 的 HOME 注册方式不同，不能以 standard 实测替代 guard 实机验收。
- 其他 C5 机型/固件尚未验证；不含小聚 NAS 搜索试验、Root 或固件改动。