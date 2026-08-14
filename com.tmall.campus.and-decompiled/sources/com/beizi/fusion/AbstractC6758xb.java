package com.beizi.fusion;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.beizi.fusion.xb */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6758xb extends AbstractC6601tb {

    /* JADX INFO: renamed from: e */
    private ViewGroup f27573e;

    public AbstractC6758xb(Context context, AbstractC6138da abstractC6138da) {
        super(context, abstractC6138da);
    }

    /* JADX INFO: renamed from: b */
    private boolean m25703b(ViewGroup viewGroup) {
        return viewGroup.getVisibility() == 0;
    }

    @Override // com.beizi.fusion.AbstractC6601tb
    /* JADX INFO: renamed from: a */
    public final void mo24632a(Context context) {
        if (!this.f26490d.m21029f() || !m25702a(this.f27573e)) {
            this.f26490d.m20647b(EnumC6424n1.ERROR_AD_NOT_READY_TO_SHOW);
            return;
        }
        View viewM20639a = this.f26490d.m20639a(false);
        if (viewM20639a != null) {
            this.f27573e.addView(viewM20639a);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m25704c(ViewGroup viewGroup) {
        this.f27573e = viewGroup;
    }

    /* JADX INFO: renamed from: a */
    private boolean m25702a(ViewGroup viewGroup) {
        return viewGroup != null && m25703b(viewGroup);
    }
}
