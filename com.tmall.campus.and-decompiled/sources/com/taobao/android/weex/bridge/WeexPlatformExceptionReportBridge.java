package com.taobao.android.weex.bridge;

import androidx.annotation.Keep;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexAdapterFactory;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex_framework.adapter.IWeex2ExceptionAdapter;
import com.taobao.android.weex_framework.util.CalledByNative;
import com.taobao.android.weex_framework.util.MUSLog;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
@CalledByNative
@Keep
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexPlatformExceptionReportBridge implements Serializable {
    @CalledByNative
    public static void ReportException(String str, String str2, String str3, String str4, String str5, String str6, WeexValue weexValue, String str7) {
        try {
            IWeex2ExceptionAdapter exceptionAdapter = WeexAdapterFactory.getExceptionAdapter();
            if (exceptionAdapter != null) {
                JSONObject jSONObjectOrNull = null;
                if (weexValue != null && weexValue.isObject()) {
                    jSONObjectOrNull = weexValue.toJSONObjectOrNull();
                }
                exceptionAdapter.reportException(str, str2, str3, str4, str5, str6, jSONObjectOrNull, str7);
            }
        } catch (Throwable th) {
            MUSLog.m78528e(th);
        }
    }
}
