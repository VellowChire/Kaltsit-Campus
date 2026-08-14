package com.byazt.p733vz;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1587, 2310})
public class UGenTestToolsPage extends BaseToolPage {

    /* JADX INFO: renamed from: vf */
    public boolean f47128vf;

    @Override // com.byazt.p733vz.BaseToolPage
    public String getPageTitle() {
        return "UGen调试";
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f47128vf = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f47128vf = true;
    }
}
