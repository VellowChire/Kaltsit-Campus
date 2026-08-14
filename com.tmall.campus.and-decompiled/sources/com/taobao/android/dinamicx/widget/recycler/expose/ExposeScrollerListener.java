package com.taobao.android.dinamicx.widget.recycler.expose;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class ExposeScrollerListener extends RecyclerView.OnScrollListener {
    private final ExposeChildAttachListener mAttachStatusListener;
    private long startScrollTime = 0;

    public ExposeScrollerListener(ExposeChildAttachListener exposeChildAttachListener) {
        this.mAttachStatusListener = exposeChildAttachListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
        ExposeChildAttachListener exposeChildAttachListener;
        super.onScrolled(recyclerView, i, i2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.startScrollTime <= 500 || (exposeChildAttachListener = this.mAttachStatusListener) == null) {
            return;
        }
        exposeChildAttachListener.addExposeStayTag();
        this.startScrollTime = jCurrentTimeMillis;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        ExposeChildAttachListener exposeChildAttachListener;
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0 || (exposeChildAttachListener = this.mAttachStatusListener) == null) {
            return;
        }
        exposeChildAttachListener.addExposeStayTag();
    }
}
