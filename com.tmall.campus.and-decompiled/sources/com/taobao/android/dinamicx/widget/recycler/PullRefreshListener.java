package com.taobao.android.dinamicx.widget.recycler;

import androidx.collection.LongSparseArray;
import com.taobao.android.dinamicx.expression.DXExprNode;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.model.DXReadWriteLongSparseArray;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.dinamicx.widget.recycler.event.DXRecyclerLayoutOnPullDistanceEvent;
import com.taobao.android.dinamicx.widget.recycler.refresh.TBAbsRefreshHeader;
import com.taobao.android.dinamicx.widget.recycler.refresh.TBSwipeRefreshLayout;
import com.taobao.android.dxv4common.model.node.IDXEventProperty;

/* JADX INFO: loaded from: classes6.dex */
public class PullRefreshListener implements TBSwipeRefreshLayout.OnPullRefreshListener {
    public static final long DXRECYCLERLAYOUT_ONPULLTOREFRESH = 3436304507723682587L;
    private TBSwipeRefreshLayout.OnPullRefreshListener extraPullRefreshListener;
    private boolean hasPullDistanceEventHandler;
    protected DXEvent onRefreshEvent = new DXEvent(DXRECYCLERLAYOUT_ONPULLTOREFRESH);
    private DXRecyclerLayout recyclerLayoutWidgetNode;

    public PullRefreshListener(DXRecyclerLayout dXRecyclerLayout) {
        this.recyclerLayoutWidgetNode = dXRecyclerLayout;
        resetFlag();
    }

    public void addExtraListener(TBSwipeRefreshLayout.OnPullRefreshListener onPullRefreshListener) {
        this.extraPullRefreshListener = onPullRefreshListener;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.refresh.TBSwipeRefreshLayout.OnPullRefreshListener
    public void onRefresh() {
        DXRecyclerLayout dXRecyclerLayout = this.recyclerLayoutWidgetNode;
        if (dXRecyclerLayout != null) {
            dXRecyclerLayout.postEvent(this.onRefreshEvent);
        }
        TBSwipeRefreshLayout.OnPullRefreshListener onPullRefreshListener = this.extraPullRefreshListener;
        if (onPullRefreshListener != null) {
            onPullRefreshListener.onRefresh();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.refresh.TBSwipeRefreshLayout.OnPullRefreshListener
    public void onPullDistance(int i) {
        if (this.recyclerLayoutWidgetNode != null && this.hasPullDistanceEventHandler) {
            this.recyclerLayoutWidgetNode.postEvent(new DXRecyclerLayoutOnPullDistanceEvent(i));
        }
        TBSwipeRefreshLayout.OnPullRefreshListener onPullRefreshListener = this.extraPullRefreshListener;
        if (onPullRefreshListener != null) {
            onPullRefreshListener.onPullDistance(i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.refresh.TBSwipeRefreshLayout.OnPullRefreshListener
    public void onRefreshStateChanged(TBAbsRefreshHeader.RefreshState refreshState, TBAbsRefreshHeader.RefreshState refreshState2) {
        TBSwipeRefreshLayout.OnPullRefreshListener onPullRefreshListener = this.extraPullRefreshListener;
        if (onPullRefreshListener != null) {
            onPullRefreshListener.onRefreshStateChanged(refreshState, refreshState2);
        }
    }

    public void setRecyclerLayout(DXRecyclerLayout dXRecyclerLayout) {
        this.recyclerLayoutWidgetNode = dXRecyclerLayout;
    }

    public void resetFlag() {
        DXRecyclerLayout dXRecyclerLayout = this.recyclerLayoutWidgetNode;
        boolean z = false;
        if (dXRecyclerLayout == null) {
            this.hasPullDistanceEventHandler = false;
            return;
        }
        if (dXRecyclerLayout.isV4Node()) {
            DXReadWriteLongSparseArray<IDXEventProperty> eventPropertyMap = this.recyclerLayoutWidgetNode.getDxv4Properties().getEventPropertyMap();
            if (eventPropertyMap != null && eventPropertyMap.get(DXRecyclerLayoutOnPullDistanceEvent.DXRECYCLERLAYOUT_ONPULLDISTANCE_ANDROID) != null) {
                z = true;
            }
            this.hasPullDistanceEventHandler = z;
            return;
        }
        LongSparseArray<DXExprNode> eventHandlersExprNode = this.recyclerLayoutWidgetNode.getEventHandlersExprNode();
        if (eventHandlersExprNode != null && eventHandlersExprNode.get(DXRecyclerLayoutOnPullDistanceEvent.DXRECYCLERLAYOUT_ONPULLDISTANCE_ANDROID) != null) {
            z = true;
        }
        this.hasPullDistanceEventHandler = z;
    }
}
