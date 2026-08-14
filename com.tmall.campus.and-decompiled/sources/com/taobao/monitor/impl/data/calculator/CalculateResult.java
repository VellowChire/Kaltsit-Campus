package com.taobao.monitor.impl.data.calculator;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public class CalculateResult {
    public Class calculator;
    public View changedPageRootView;
    public boolean editFocus;
    public float pageLoadPercent;

    public CalculateResult(Class cls, float f, boolean z, View view) {
        this.calculator = cls;
        this.pageLoadPercent = f;
        this.editFocus = z;
        this.changedPageRootView = view;
    }

    public float getPageLoadPercent() {
        return this.pageLoadPercent;
    }

    public boolean isEditFocus() {
        return this.editFocus;
    }

    public View getChangedPageRootView() {
        return this.changedPageRootView;
    }
}
