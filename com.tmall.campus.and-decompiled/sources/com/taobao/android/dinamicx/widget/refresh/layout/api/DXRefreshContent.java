package com.taobao.android.dinamicx.widget.refresh.layout.api;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.widget.refresh.layout.DXRefreshLayout;
import com.taobao.android.dinamicx.widget.refresh.layout.listener.DXScrollBoundaryDecider;

/* JADX INFO: loaded from: classes6.dex */
public interface DXRefreshContent {
    boolean canLoadMore();

    boolean canRefresh();

    @NonNull
    View getScrollableView();

    @NonNull
    View getView();

    void moveSpinner(int i, int i2, int i3);

    void onActionDown(MotionEvent motionEvent);

    void scrollContentAfterLayout(int i);

    ValueAnimator.AnimatorUpdateListener scrollContentWhenFinished(int i);

    void setEnableLoadMoreWhenContentNotFull(boolean z);

    void setScrollBoundaryDecider(DXScrollBoundaryDecider dXScrollBoundaryDecider);

    void setUpComponent(DXRefreshLayout.RefreshKernel refreshKernel, View view, View view2);
}
