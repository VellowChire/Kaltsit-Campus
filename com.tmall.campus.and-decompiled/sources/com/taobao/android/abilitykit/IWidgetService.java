package com.taobao.android.abilitykit;

import android.content.Context;
import android.view.View;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXRootView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IWidgetService.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IWidgetService {
    void createWidget(@NotNull String str, @Nullable JSONObject jSONObject, @NotNull Context context, @NotNull IWidgetCallback iWidgetCallback);

    void destroy();

    void release(@Nullable Context context);

    @Nullable
    View renderTemplate(@NotNull Context context, @NotNull DXRootView dXRootView, @NotNull JSONObject jSONObject);
}
