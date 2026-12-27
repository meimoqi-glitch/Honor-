package com.ios18honor.app.hook

import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.XC_MethodHook.MethodHookParam

object ControlCenterHook {
    // ⚠️ 需要根据你手机上实际的 SystemUI 类名填写。
    private const val CC_CLASS = "com.android.systemui.statusbar.phone.ControlCenterView"
    private const val METHOD_EXPANSION = "setExpansion"

    fun init(classLoader: ClassLoader) {
        try {
            val clazz = classLoader.loadClass(CC_CLASS)
            XposedBridge.hookAllMethods(clazz, METHOD_EXPANSION, object : XC_MethodHook() {
                override fun afterHookedMethod(param: MethodHookParam) {
                    // 可在此调整控制中心展开动画、圆角、毛玻璃浓度等
                }
            })
            XposedBridge.log("iOS18Honor: ControlCenterHook installed on $CC_CLASS")
        } catch (e: Exception) {
            XposedBridge.log("iOS18Honor: ControlCenterHook failed: ${e.message}")
        }
    }
}
