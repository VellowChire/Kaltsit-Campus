package com.taobao.android.dinamicx.widget.refresh.layout.simple;

import android.graphics.PointF;
import android.view.View;
import com.taobao.android.dinamicx.widget.refresh.layout.listener.DXScrollBoundaryDecider;
import com.taobao.android.dinamicx.widget.refresh.layout.util.DXRefreshLayoutUtil;

/* JADX INFO: loaded from: classes6.dex */
public class DXSimpleBoundaryDecider implements DXScrollBoundaryDecider {
    public DXScrollBoundaryDecider boundary;
    public PointF mActionEvent;
    public boolean mEnableLoadMoreWhenContentNotFull = true;

    @Override // com.taobao.android.dinamicx.widget.refresh.layout.listener.DXScrollBoundaryDecider
    public boolean canRefresh(View view) {
        DXScrollBoundaryDecider dXScrollBoundaryDecider = this.boundary;
        if (dXScrollBoundaryDecider != null) {
            return dXScrollBoundaryDecider.canRefresh(view);
        }
        return DXRefreshLayoutUtil.canRefresh(view, this.mActionEvent);
    }

    @Override // com.taobao.android.dinamicx.widget.refresh.layout.listener.DXScrollBoundaryDecider
    public boolean canLoadMore(View view) {
        DXScrollBoundaryDecider dXScrollBoundaryDecider = this.boundary;
        if (dXScrollBoundaryDecider != null) {
            return dXScrollBoundaryDecider.canLoadMore(view);
        }
        return DXRefreshLayoutUtil.canLoadMore(view, this.mActionEvent, this.mEnableLoadMoreWhenContentNotFull);
    }
}
