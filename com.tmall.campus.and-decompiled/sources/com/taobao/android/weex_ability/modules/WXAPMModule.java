package com.taobao.android.weex_ability.modules;

import android.os.SystemClock;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexInstanceStatus;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.ext.WeexApmExtendImpl;
import com.taobao.android.weex.module.WeexInnerModule;
import com.taobao.android.weex_framework.performance.WMInstanceApm;
import com.taobao.android.weex_framework.util.RunnableEx;

/* JADX INFO: loaded from: classes6.dex */
public final class WXAPMModule extends WeexInnerModule {
    public static final String[] METHODS = {"onStage", "addProperty", "mark"};
    public static final String NAME = "apm";

    @Override // com.taobao.android.weex.module.WeexInnerModule
    public WeexValue callModuleMethod(WeexInstanceImpl weexInstanceImpl, String str, String str2, WeexValue[] weexValueArr) throws Exception {
        str2.hashCode();
        switch (str2) {
            case "addProperty":
                argCount(weexValueArr, 2);
                final String stringValueOrNull = getArg(weexValueArr, 0).toStringValueOrNull();
                final String stringValueOrNull2 = getArg(weexValueArr, 1).toStringValueOrNull();
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_ability.modules.WXAPMModule.2
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXAPMModule.this.addProperty(stringValueOrNull, stringValueOrNull2);
                    }
                });
                break;
            case "onStage":
                argCount(weexValueArr, 2);
                final String stringValueOrNull3 = getArg(weexValueArr, 0).toStringValueOrNull();
                final String stringValueOrNull4 = getArg(weexValueArr, 1).toStringValueOrNull();
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_ability.modules.WXAPMModule.1
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXAPMModule.this.onStage(stringValueOrNull3, stringValueOrNull4);
                    }
                });
                break;
            case "mark":
                argCount(weexValueArr, 2);
                final String stringValueOrNull5 = getArg(weexValueArr, 0).toStringValueOrNull();
                final JSONObject jSONObjectOrNull = getArg(weexValueArr, 1).toJSONObjectOrNull();
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_ability.modules.WXAPMModule.3
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXAPMModule.this.mark(stringValueOrNull5, jSONObjectOrNull);
                    }
                });
                break;
        }
        return null;
    }

    private WMInstanceApm getApm() {
        WeexApmExtendImpl weexApmExtendImpl;
        WeexInstanceImpl weexInstanceImpl = (WeexInstanceImpl) getWeexInstance();
        if (weexInstanceImpl == null || weexInstanceImpl.getInstanceStatus() == WeexInstanceStatus.DESTROYED || (weexApmExtendImpl = (WeexApmExtendImpl) weexInstanceImpl.getExtend(WeexApmExtendImpl.class)) == null) {
            return null;
        }
        return weexApmExtendImpl.getApm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onStage(String str, String str2) {
        WMInstanceApm apm = getApm();
        if (apm != null) {
            long jGenerateUptimeFromCurrentTime = generateUptimeFromCurrentTime((long) Double.parseDouble(str2));
            apm.addStage(str, jGenerateUptimeFromCurrentTime);
            apm.pageApmOnStage(getWeexInstance().getInstanceId(), str, jGenerateUptimeFromCurrentTime);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addProperty(String str, String str2) {
        WMInstanceApm apm = getApm();
        if (apm != null) {
            apm.addProperty(str, str2);
            if (apm.getIWMApmMonitorAdapter() != null) {
                apm.getIWMApmMonitorAdapter().addProperty(str, str2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mark(String str, JSONObject jSONObject) {
        WMInstanceApm apm = getApm();
        if (apm == null) {
            return;
        }
        apm.addBiz(str, jSONObject);
        if (apm.getIWMApmMonitorAdapter() != null) {
            apm.getIWMApmMonitorAdapter().pageApmAddBiz(getWeexInstance().getInstanceId(), str, jSONObject);
        }
    }

    public static long generateUptimeFromCurrentTime(long j) {
        if (j > 0) {
            return (SystemClock.uptimeMillis() - System.currentTimeMillis()) + j;
        }
        return 0L;
    }
}
