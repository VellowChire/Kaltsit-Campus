package com.taobao.android.dinamicx.widget.recycler.stacklayoutmanager;

import com.taobao.android.dinamicx.widget.recycler.stacklayoutmanager.StackLayoutManager;

/* JADX INFO: loaded from: classes6.dex */
public class StackLayoutConfig {
    public boolean isInfinite;
    float mMinAlpha;
    float mMinScale;
    StackLayoutManager.ScrollOrientation orientation = StackLayoutManager.ScrollOrientation.LEFT;
    int visibleCount = 4;
    float space = 50.0f;
    boolean isPageMode = true;

    public StackLayoutConfig setOrientation(StackLayoutManager.ScrollOrientation scrollOrientation) {
        this.orientation = scrollOrientation;
        return this;
    }

    public StackLayoutConfig setVisibleCount(int i) {
        this.visibleCount = i;
        return this;
    }

    public StackLayoutConfig setSpace(float f) {
        this.space = f;
        return this;
    }

    public StackLayoutConfig setPageMode(boolean z) {
        this.isPageMode = z;
        return this;
    }

    public StackLayoutConfig setInfinite(boolean z) {
        this.isInfinite = z;
        return this;
    }

    public StackLayoutConfig setMinScale(float f) {
        this.mMinScale = f;
        return this;
    }

    public StackLayoutConfig setMinAlpha(float f) {
        this.mMinAlpha = f;
        return this;
    }
}
