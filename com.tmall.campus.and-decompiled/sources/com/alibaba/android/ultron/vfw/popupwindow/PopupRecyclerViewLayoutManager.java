package com.alibaba.android.ultron.vfw.popupwindow;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;

/* JADX INFO: loaded from: classes2.dex */
public class PopupRecyclerViewLayoutManager extends LinearLayoutManager {
    public boolean isScrollEnabled;

    public PopupRecyclerViewLayoutManager(Context context) {
        super(context);
        this.isScrollEnabled = true;
    }

    public void setScrollEnabled(boolean z) {
        this.isScrollEnabled = z;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return this.isScrollEnabled && super.canScrollVertically();
    }
}
