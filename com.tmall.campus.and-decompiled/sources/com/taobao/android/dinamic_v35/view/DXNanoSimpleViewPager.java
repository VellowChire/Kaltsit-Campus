package com.taobao.android.dinamic_v35.view;

import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes6.dex */
public class DXNanoSimpleViewPager extends DXNanoHorizontalScrollView {
    public DXNanoSimpleViewPager(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.openPageSlider = true;
    }

    public DXNanoSimpleViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.openPageSlider = true;
    }

    public DXNanoSimpleViewPager(Context context) {
        super(context);
        this.openPageSlider = true;
    }
}
