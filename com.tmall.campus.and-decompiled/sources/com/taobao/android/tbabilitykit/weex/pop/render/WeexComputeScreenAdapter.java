package com.taobao.android.tbabilitykit.weex.pop.render;

import android.graphics.Rect;
import com.taobao.android.weex.config.IWeexComputeScreenAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WeexComputeScreenAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class WeexComputeScreenAdapter implements IWeexComputeScreenAdapter {

    @NotNull
    private Rect rect = new Rect();

    @NotNull
    public final Rect getRect() {
        return this.rect;
    }

    public final void setRect(@NotNull Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "<set-?>");
        this.rect = rect;
    }

    @Override // com.taobao.android.weex.config.IWeexComputeScreenAdapter
    @Nullable
    public Rect computeCurrentScreenMetrics() {
        return this.rect;
    }
}
