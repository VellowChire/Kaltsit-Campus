package com.taobao.android.weex_framework.adapter;

import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexErrorType;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface IWeex2ExceptionAdapter {
    public static final String KEY_CRASH_INFO_JS_VERSION = "js_version";
    public static final String KEY_CRASH_INFO_URL = "page_url";

    void reportException(String str, String str2, String str3, String str4, String str5, String str6, JSONObject jSONObject, String str7);

    void reportWXEnvException(WeexErrorType weexErrorType, String str, String str2, String str3);

    void setCrashInfo(@NonNull Map<String, String> map);
}
