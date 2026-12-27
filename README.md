# iOS18 风格通知中心（Honor MagicOS 11 LSPosed 模块）

为 Honor MagicOS 11 制作的 LSPosed 模块，实现类似 iOS 18 的通知中心下拉效果与控制中心集成。包含配置 App，可在 App 内开关、调整毛玻璃浓度与圆角半径。

## 功能
- 通知中心下拉手势风格调整
- 控制中心是否包含在下拉区域（可配置）
- 毛玻璃模糊浓度、圆角半径可调
- 配置 App 实时生效

## 安装
1. 从 GitHub Releases 或 Actions 页面下载最新 `app-release.apk`
2. 安装到已 Root 并安装 LSPosed 的 Honor MagicOS 11 设备
3. 打开 LSPosed Manager，启用本模块，作用域勾选 `com.android.systemui`
4. 重启 SystemUI（`su -c "kill $(pidof com.android.systemui)"`）或重启手机
5. 打开本 App 进行配置

## 构建
推代码到 `main` 分支会自动通过 GitHub Actions 编译 APK，构建产物在 Actions 页面下载。

## ⚠️ 重要说明
本模块需要 Hook 荣耀 SystemUI 的具体类。代码中 `NotifyPanelHook.kt` 和 `ControlCenterHook.kt` 里的类名与方法名为占位符，如未生效，请将其改为你手机上实际的 SystemUI 类名，然后重新推代码编译即可。
