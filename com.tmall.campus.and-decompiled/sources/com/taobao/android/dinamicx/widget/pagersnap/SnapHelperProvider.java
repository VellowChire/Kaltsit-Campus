package com.taobao.android.dinamicx.widget.pagersnap;

import androidx.recyclerview.widget.PagerSnapHelper;

/* JADX INFO: loaded from: classes6.dex */
public class SnapHelperProvider {
    public CellPagerSnapHelper createCellPagerSnapHelper() {
        return new CellPagerSnapHelper();
    }

    public PagerSnapHelper createPagerSnapHelper() {
        return new PagerSnapHelper();
    }
}
