package com.ios18honor.app.hook

import de.robv.android.xposed.IXposedHookLoadPackage
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.callbacks.XC_LoadPackage

class ModuleEntry : IXposedHookLoadPackage {
    override fun handleLoadPackage(lpparam: XC_LoadPackage.LoadPackageParam) {
        if (lpparam.packageName == "com.android.systemui") {
            XposedBridge.log("iOS18Honor: SystemUI loaded, installing hooks")
            NotifyPanelHook.init(lpparam.classLoader)
            ControlCenterHook.init(lpparam.classLoader)
        }
    }
}
