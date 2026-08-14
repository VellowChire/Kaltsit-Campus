package com.taobao.android.abilitykit.ability.pop;

import com.alibaba.fastjson.JSONObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IStdPopAnimateListener.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IStdPopAnimateListener {
    void onPopPositionChanged(@Nullable JSONObject jSONObject);

    void onPopStateChanged(@NotNull String str, @Nullable JSONObject jSONObject);
}
