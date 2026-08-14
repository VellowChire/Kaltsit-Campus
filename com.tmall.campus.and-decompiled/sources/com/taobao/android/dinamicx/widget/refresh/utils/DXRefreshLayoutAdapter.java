package com.taobao.android.dinamicx.widget.refresh.utils;

import com.taobao.android.dinamicx.widget.recycler.refresh.TBAbsRefreshHeader;
import com.taobao.android.dinamicx.widget.refresh.layout.constant.DXRefreshState;

/* JADX INFO: loaded from: classes6.dex */
public class DXRefreshLayoutAdapter {
    public static TBAbsRefreshHeader.RefreshState dxRefreshHeaderStateToTBHeaderState(DXRefreshState dXRefreshState, TBAbsRefreshHeader.RefreshState refreshState) {
        if (dXRefreshState == null) {
            return null;
        }
        if (dXRefreshState == DXRefreshState.None) {
            return TBAbsRefreshHeader.RefreshState.NONE;
        }
        if (dXRefreshState == DXRefreshState.PullDownToRefresh) {
            return TBAbsRefreshHeader.RefreshState.PULL_TO_REFRESH;
        }
        if (dXRefreshState == DXRefreshState.ReleaseToRefresh) {
            return TBAbsRefreshHeader.RefreshState.RELEASE_TO_REFRESH;
        }
        if (dXRefreshState == DXRefreshState.Refreshing) {
            return TBAbsRefreshHeader.RefreshState.REFRESHING;
        }
        if (dXRefreshState == DXRefreshState.RefreshFinish) {
            return TBAbsRefreshHeader.RefreshState.NONE;
        }
        return dXRefreshState == DXRefreshState.ReleaseToTwoLevel ? TBAbsRefreshHeader.RefreshState.PREPARE_TO_SECOND_FLOOR : refreshState;
    }
}
