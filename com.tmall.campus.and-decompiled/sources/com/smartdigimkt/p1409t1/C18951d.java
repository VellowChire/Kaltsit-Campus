package com.smartdigimkt.p1409t1;

import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: renamed from: com.smartdigimkt.t1.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18951d extends C18953f {

    /* JADX INFO: renamed from: q */
    public final C18955h f70006q;

    public C18951d(View view) {
        super(view);
        if (view == null) {
            return;
        }
        C18955h c18955h = new C18955h(view);
        this.f70006q = c18955h;
        c18955h.f70021e = 0.85f;
    }

    @Override // com.smartdigimkt.p1409t1.AbstractC18949b, com.smartdigimkt.p1402s1.InterfaceC18838a
    /* JADX INFO: renamed from: a */
    public final void mo77583a() {
        super.mo77583a();
        C18955h c18955h = this.f70006q;
        if (c18955h != null) {
            c18955h.mo77583a();
        }
    }

    @Override // com.smartdigimkt.p1409t1.AbstractC18949b, com.smartdigimkt.p1402s1.InterfaceC18838a
    public final void pause() {
        super.pause();
        C18955h c18955h = this.f70006q;
        if (c18955h != null) {
            c18955h.pause();
        }
    }

    @Override // com.smartdigimkt.p1409t1.AbstractC18949b, com.smartdigimkt.p1402s1.InterfaceC18838a
    public final synchronized void start() {
        super.start();
        C18955h c18955h = this.f70006q;
        if (c18955h != null) {
            c18955h.start();
        }
    }

    @Override // com.smartdigimkt.p1409t1.AbstractC18949b, com.smartdigimkt.p1402s1.InterfaceC18838a
    public final void stop() {
        super.stop();
        C18955h c18955h = this.f70006q;
        if (c18955h != null) {
            c18955h.stop();
        }
    }

    @Override // com.smartdigimkt.p1409t1.C18953f, com.smartdigimkt.p1409t1.AbstractC18949b, com.smartdigimkt.p1402s1.InterfaceC18838a
    /* JADX INFO: renamed from: a */
    public final void mo77585a(Canvas canvas) {
        super.mo77585a(canvas);
    }

    @Override // com.smartdigimkt.p1409t1.C18953f, com.smartdigimkt.p1409t1.AbstractC18949b, com.smartdigimkt.p1402s1.InterfaceC18838a
    /* JADX INFO: renamed from: a */
    public final void mo77584a(int i, int i2) {
        super.mo77584a(i, i2);
        C18955h c18955h = this.f70006q;
        if (c18955h != null) {
            c18955h.f70003c = i;
            c18955h.f70004d = i2;
        }
    }
}
