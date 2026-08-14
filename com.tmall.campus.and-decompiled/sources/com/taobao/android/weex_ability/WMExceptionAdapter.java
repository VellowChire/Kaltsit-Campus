package com.taobao.android.weex_ability;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.p035ha.bizerrorreporter.BizErrorReporter;
import com.alibaba.p035ha.bizerrorreporter.module.AggregationType;
import com.alibaba.p035ha.bizerrorreporter.module.BizErrorModule;
import com.taobao.android.tcrash.TCrashSDK;
import com.taobao.android.tcrash.UncaughtCrashHeader;
import com.taobao.android.weex.WeexEngineConfig;
import com.taobao.android.weex.WeexErrorType;
import com.taobao.android.weex_framework.adapter.IWeex2ExceptionAdapter;
import com.taobao.android.weex_framework.common.expection.WXExceptionConfig;
import com.taobao.android.weex_framework.util.MUSLog;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class WMExceptionAdapter implements IWeex2ExceptionAdapter {
    private static final String KEY_WEEX2_CRASH_URL = "wx2_current_url";
    private static final String KEY_WEEX2_JS_ERROR = "WEEX2_JS_ERROR";
    private static final String KEY_WEEX2_JS_VERSION = "js_version";
    private static final String TAG = "Exception";

    @Override // com.taobao.android.weex_framework.adapter.IWeex2ExceptionAdapter
    public void setCrashInfo(Map<String, String> map) {
        String str = map.get(IWeex2ExceptionAdapter.KEY_CRASH_INFO_URL);
        String str2 = map.get("js_version");
        UncaughtCrashHeader crashCaughtHeader = TCrashSDK.instance().getCrashCaughtHeader();
        if (TextUtils.isEmpty(str)) {
            crashCaughtHeader.addHeaderInfo(KEY_WEEX2_CRASH_URL, "default");
        } else {
            crashCaughtHeader.addHeaderInfo(KEY_WEEX2_CRASH_URL, str);
        }
        crashCaughtHeader.addHeaderInfo("js_version", str2);
    }

    @Override // com.taobao.android.weex_framework.adapter.IWeex2ExceptionAdapter
    public void reportWXEnvException(WeexErrorType weexErrorType, String str, String str2, String str3) {
        try {
            BizErrorModule bizErrorModuleCreateCommonBizModule = createCommonBizModule(weexErrorType.errCode, str2, str3, str);
            bizErrorModuleCreateCommonBizModule.thread = Thread.currentThread();
            BizErrorReporter.getInstance().send(WeexEngineConfig.application, bizErrorModuleCreateCommonBizModule);
        } catch (Throwable th) {
            MUSLog.m78526e(TAG, "weex report exception error", th);
        }
    }

    private BizErrorModule createCommonBizModule(int i, String str, String str2, String str3) {
        BizErrorModule bizErrorModule = new BizErrorModule();
        bizErrorModule.aggregationType = AggregationType.CONTENT;
        bizErrorModule.businessType = KEY_WEEX2_JS_ERROR;
        bizErrorModule.exceptionId = String.valueOf(i);
        bizErrorModule.exceptionArg1 = str;
        bizErrorModule.exceptionArg3 = str2;
        if (TextUtils.isEmpty(str2)) {
            bizErrorModule.exceptionArg3 = str;
        }
        bizErrorModule.exceptionArg3 = bizErrorModule.exceptionArg3.replace("\n", "_*n*_");
        HashMap map = new HashMap();
        bizErrorModule.exceptionArgs = map;
        map.put(WXExceptionConfig.KEY_GROUP_KEY, str3);
        return bizErrorModule;
    }

    @Override // com.taobao.android.weex_framework.adapter.IWeex2ExceptionAdapter
    public void reportException(String str, String str2, String str3, String str4, String str5, String str6, JSONObject jSONObject, String str7) {
        try {
            BizErrorModule bizErrorModule = new BizErrorModule();
            bizErrorModule.aggregationType = AggregationType.CONTENT;
            bizErrorModule.businessType = KEY_WEEX2_JS_ERROR;
            bizErrorModule.exceptionId = str;
            bizErrorModule.exceptionCode = str2;
            bizErrorModule.exceptionVersion = str3;
            bizErrorModule.exceptionArg1 = str4;
            bizErrorModule.exceptionArg2 = str5;
            bizErrorModule.exceptionArg3 = str6;
            bizErrorModule.exceptionArgs = jSONObject;
            bizErrorModule.exceptionDetail = str7;
            BizErrorReporter.getInstance().send(WeexEngineConfig.application, bizErrorModule);
        } catch (Throwable th) {
            MUSLog.m78528e(th);
        }
    }
}
