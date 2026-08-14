package com.taobao.android.dinamicx.widget.refresh.layout.listener;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public interface DXScrollBoundaryDecider {
    boolean canLoadMore(View view);

    boolean canRefresh(View view);
}
