package com.taobao.android.stdpop.api;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PanelParams.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class SinglePanelOptions {
    private boolean panEnable;

    @Nullable
    private String tag;

    @Nullable
    private String title;
    private float maxHeight = 0.75f;

    @NotNull
    private PopMargins margins = new PopMargins(0.0f, 0.0f, 0.0f, 0.0f);

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    public final float getMaxHeight() {
        return this.maxHeight;
    }

    public final void setMaxHeight(float f) {
        this.maxHeight = f;
    }

    public final boolean getPanEnable() {
        return this.panEnable;
    }

    public final void setPanEnable(boolean z) {
        this.panEnable = z;
    }

    @NotNull
    public final PopMargins getMargins() {
        return this.margins;
    }

    public final void setMargins(@NotNull PopMargins popMargins) {
        Intrinsics.checkNotNullParameter(popMargins, "<set-?>");
        this.margins = popMargins;
    }

    @Nullable
    public final String getTag() {
        return this.tag;
    }

    public final void setTag(@Nullable String str) {
        this.tag = str;
    }
}
