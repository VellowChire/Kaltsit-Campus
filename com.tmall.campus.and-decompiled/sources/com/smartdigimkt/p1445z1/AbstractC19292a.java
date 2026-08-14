package com.smartdigimkt.p1445z1;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import com.smartdigimkt.sdk.basead.p1406ui.ScanningAnimButton;

/* JADX INFO: renamed from: com.smartdigimkt.z1.a */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19292a implements InterfaceC19299h {

    /* JADX INFO: renamed from: a */
    public ScanningAnimButton f71113a;

    /* JADX INFO: renamed from: b */
    public ScanningAnimButton f71114b;

    /* JADX INFO: renamed from: a */
    public final void m78398a(Drawable drawable) {
        ScanningAnimButton scanningAnimButton = this.f71113a;
        if (scanningAnimButton == null || drawable == null) {
            return;
        }
        try {
            scanningAnimButton.setBackground(drawable);
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.p1445z1.InterfaceC19299h
    /* JADX INFO: renamed from: c */
    public void mo78399c(ViewGroup viewGroup) {
    }
}
