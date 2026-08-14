package com.taobao.android.stdpop.api;

import com.alibaba.fastjson.JSONObject;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Callback.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface Callback {
    void onBlockBackDismissed(@Nullable JSONObject jSONObject);

    void onClose(@Nullable JSONObject jSONObject);
}
