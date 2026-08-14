package com.taobao.android.dinamicx.widget.refresh.header;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.widget.recycler.refresh.TBAbsRefreshHeader;
import com.taobao.android.dinamicx.widget.recycler.refresh.TBRefreshHeader;
import com.taobao.android.dinamicx.widget.refresh.layout.DXRefreshLayout;
import com.taobao.android.dinamicx.widget.refresh.layout.constant.DXRefreshState;
import com.taobao.android.dinamicx.widget.refresh.layout.listener.OnStateChangedListener;
import com.taobao.android.dinamicx.widget.refresh.utils.DXRefreshLayoutAdapter;

/* JADX INFO: loaded from: classes6.dex */
public class DXRefreshHeader extends DXAbsRefreshHeader {
    private final TBAbsRefreshHeader mTBRefreshHeader;

    public DXRefreshHeader(Context context) {
        this(context, null);
    }

    public DXRefreshHeader(Context context, TBAbsRefreshHeader tBAbsRefreshHeader) {
        tBAbsRefreshHeader = tBAbsRefreshHeader == null ? new TBRefreshHeader(context) : tBAbsRefreshHeader;
        this.mTBRefreshHeader = tBAbsRefreshHeader;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        tBAbsRefreshHeader.setLayoutParams(layoutParams);
    }

    @Override // com.taobao.android.dinamicx.widget.refresh.layout.api.DXRefreshComponent
    @NonNull
    public View getView() {
        return this.mTBRefreshHeader;
    }

    @Override // com.taobao.android.dinamicx.widget.refresh.header.DXAbsRefreshHeader, com.taobao.android.dinamicx.widget.refresh.layout.api.DXRefreshComponent
    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        this.mTBRefreshHeader.setProgress(f);
    }

    @Override // com.taobao.android.dinamicx.widget.refresh.layout.listener.OnStateChangedListener
    public void onStateChanged(@NonNull DXRefreshLayout dXRefreshLayout, @NonNull DXRefreshState dXRefreshState, @NonNull DXRefreshState dXRefreshState2) {
        this.mTBRefreshHeader.changeToState(dxRefreshHeaderStateToTBHeaderState(dXRefreshState2));
        OnStateChangedListener onStateChangedListener = this.mOnStateChangeListener;
        if (onStateChangedListener != null) {
            onStateChangedListener.onStateChanged(dXRefreshLayout, dXRefreshState, dXRefreshState2);
        }
    }

    private TBAbsRefreshHeader.RefreshState dxRefreshHeaderStateToTBHeaderState(DXRefreshState dXRefreshState) {
        return DXRefreshLayoutAdapter.dxRefreshHeaderStateToTBHeaderState(dXRefreshState, this.mTBRefreshHeader.getCurrentState());
    }
}
