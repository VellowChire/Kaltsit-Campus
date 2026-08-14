package com.taobao.android.weex_framework.module.builtin;

import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.ext.WeexInstanceUIKitExt;
import com.taobao.android.weex.module.WeexInnerModule;
import com.taobao.android.weex_framework.MUSAppMonitor;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class WXAppMonitorModule extends WeexInnerModule {
    public static final String[] METHODS = {"commitCustomError", "commitCustomPerf"};
    public static final String NAME = "MUSAppMonitor";

    @Override // com.taobao.android.weex.module.WeexInnerModule
    public WeexValue callModuleMethod(WeexInstanceImpl weexInstanceImpl, String str, String str2, WeexValue[] weexValueArr) throws Exception {
        str2.hashCode();
        if (str2.equals("commitCustomPerf")) {
            commitCustomPerf(weexValueArr);
            return null;
        }
        if (!str2.equals("commitCustomError")) {
            return null;
        }
        commitCustomError(weexValueArr);
        return null;
    }

    private void commitCustomError(WeexValue[] weexValueArr) {
        argCount(weexValueArr, 2);
        String stringValueOrNull = getArg(weexValueArr, 0).toStringValueOrNull();
        String stringValueOrNull2 = getArg(weexValueArr, 1).toStringValueOrNull();
        WeexInstanceUIKitExt weexInstanceUIKitExt = (WeexInstanceUIKitExt) getWeexInstance().getExtend(WeexInstanceUIKitExt.class);
        if (weexInstanceUIKitExt != null) {
            MUSAppMonitor.reportCustomError(weexInstanceUIKitExt.getMonitorInfo(), stringValueOrNull, stringValueOrNull2);
        }
    }

    private void commitCustomPerf(WeexValue[] weexValueArr) throws Exception {
        argCount(weexValueArr, 2);
        String stringValueOrNull = getArg(weexValueArr, 0).toStringValueOrNull();
        float floatValue = getArg(weexValueArr, 1).toFloatValue();
        WeexInstanceUIKitExt weexInstanceUIKitExt = (WeexInstanceUIKitExt) getWeexInstance().getExtend(WeexInstanceUIKitExt.class);
        if (weexInstanceUIKitExt != null) {
            weexInstanceUIKitExt.getMonitor().setDetailTime(stringValueOrNull, Math.round(floatValue));
        }
    }
}
