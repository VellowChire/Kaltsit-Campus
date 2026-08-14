package com.taobao.android.weex.ext;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.config.WeexInstanceConfig;

/* JADX INFO: loaded from: classes6.dex */
public interface WeexInstanceGroupExt {
    WeexInstance createChildInstance(Context context, String str, @Nullable JSONObject jSONObject, WeexInstanceConfig weexInstanceConfig);

    WeexInstance createChildInstance(Context context, String str, @Nullable JSONObject jSONObject, WeexInstanceConfig weexInstanceConfig, WeexInstance weexInstance, int i);

    void registerSourceMapURL(@NonNull String str, @NonNull String str2);
}
