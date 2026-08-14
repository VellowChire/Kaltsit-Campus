package com.alibaba.analytics.core.logbuilder;

import android.content.Context;
import com.alibaba.analytics.utils.ReflectUtils;

/* JADX INFO: loaded from: classes2.dex */
public class LogAssembleHelper {
    public static String mUMID = null;
    public static boolean mUMIDGetSwitch = true;

    public static String getSecurityToken(Context context) {
        if (context == null || !mUMIDGetSwitch) {
            return null;
        }
        try {
            Object objInvokeStaticMethod = ReflectUtils.invokeStaticMethod(Class.forName("com.taobao.dp.DeviceSecuritySDK"), "getInstance", new Object[]{context}, Context.class);
            if (objInvokeStaticMethod == null) {
                return null;
            }
            Object objInvokeMethod = ReflectUtils.invokeMethod(objInvokeStaticMethod, "getSecurityToken");
            if (objInvokeMethod != null) {
                mUMID = (String) objInvokeMethod;
            }
            return (String) objInvokeMethod;
        } catch (Exception unused) {
            return null;
        }
    }
}
