package com.smartdigimkt.p1396r1;

import com.smartdigimkt.p1309d1.DialogC17649i;
import com.smartdigimkt.p1372n2.AbstractC18332n;
import com.smartdigimkt.p1407t.C18934n;
import com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.h0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18629h0 implements InterfaceC18657k4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseScreenATView f68591a;

    public C18629h0(BaseScreenATView baseScreenATView) {
        this.f68591a = baseScreenATView;
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18657k4
    /* JADX INFO: renamed from: a */
    public final void mo77567a(int i, int i2) {
        this.f68591a.mo77723a(i, i2);
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18657k4
    /* JADX INFO: renamed from: a */
    public final boolean mo77568a() {
        DialogC17649i dialogC17649i;
        BaseScreenATView baseScreenATView = this.f68591a;
        if (!AbstractC18332n.m77345a(baseScreenATView.f69058v, baseScreenATView.f69038b)) {
            return false;
        }
        C18934n c18934n = baseScreenATView.f69113i0;
        if ((c18934n != null && (dialogC17649i = c18934n.f69955a) != null && dialogC17649i.isShowing()) || !baseScreenATView.f69101T || baseScreenATView.f69124t0) {
            return false;
        }
        this.f68591a.mo77723a(4, 5);
        return true;
    }
}
