package com.smartdigimkt.p1396r1;

import com.smartdigimkt.p1309d1.DialogC17649i;
import com.smartdigimkt.p1372n2.AbstractC18332n;
import com.smartdigimkt.p1407t.C18934n;
import com.smartdigimkt.sdk.basead.p1406ui.FullScreenATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.m2 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18671m2 implements InterfaceC18657k4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FullScreenATView f68647a;

    public C18671m2(FullScreenATView fullScreenATView) {
        this.f68647a = fullScreenATView;
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18657k4
    /* JADX INFO: renamed from: a */
    public final void mo77567a(int i, int i2) {
        this.f68647a.mo77723a(i, i2);
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18657k4
    /* JADX INFO: renamed from: a */
    public final boolean mo77568a() {
        DialogC17649i dialogC17649i;
        FullScreenATView fullScreenATView = this.f68647a;
        if (!AbstractC18332n.m77345a(fullScreenATView.f69058v, fullScreenATView.f69038b)) {
            return false;
        }
        C18934n c18934n = fullScreenATView.f69113i0;
        if ((c18934n != null && (dialogC17649i = c18934n.f69955a) != null && dialogC17649i.isShowing()) || !fullScreenATView.f69101T || fullScreenATView.f69124t0) {
            return false;
        }
        this.f68647a.mo77723a(4, 5);
        return true;
    }
}
