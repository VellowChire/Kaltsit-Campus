package com.taobao.android.abilitykit;

import android.view.View;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IWidgetCallback.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IWidgetCallback {
    void onCreateView(@NotNull View view);

    void onEvent(@Nullable String str);

    void onFailed(@Nullable String str);
}
