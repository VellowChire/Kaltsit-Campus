package com.taobao.android.weex.ext;

import androidx.annotation.MainThread;
import com.alibaba.fastjson.JSONArray;
import com.taobao.android.weex.WeexValue;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public interface WeexInstanceLegacyScriptOnlyExt {
    @MainThread
    void execute(WeexValue[] weexValueArr);

    @MainThread
    void register(JSONArray jSONArray, String str);
}
