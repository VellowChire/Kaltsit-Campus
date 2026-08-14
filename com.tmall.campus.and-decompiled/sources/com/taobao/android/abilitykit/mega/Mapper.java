package com.taobao.android.abilitykit.mega;

import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.fastjson.JSONObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MegaHubBuilder.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface Mapper {
    @Nullable
    JSONObject convertParams(@Nullable JSONObject jSONObject);

    @NotNull
    ExecuteResult convertResultWithAsyncCall(@NotNull ExecuteResult executeResult);

    @NotNull
    ExecuteResult convertResultWithSyncCall(@NotNull ExecuteResult executeResult);
}
