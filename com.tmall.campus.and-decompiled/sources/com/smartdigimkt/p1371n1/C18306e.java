package com.smartdigimkt.p1371n1;

import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1359l1.AbstractC18165b;
import com.smartdigimkt.p1359l1.AbstractC18167d;
import com.smartdigimkt.p1359l1.C18168e;
import com.smartdigimkt.p1359l1.C18183t;
import com.smartdigimkt.p1359l1.InterfaceC18170g;

/* JADX INFO: renamed from: com.smartdigimkt.n1.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C18306e extends AbstractC18167d {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f67890d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C18307f f67891e;

    public C18306e(C18307f c18307f, String str) {
        this.f67891e = c18307f;
        this.f67890d = str;
    }

    @Override // com.smartdigimkt.p1359l1.AbstractC18167d
    /* JADX INFO: renamed from: a */
    public final void mo77011a(C17633f c17633f) {
        c17633f.m76608a();
        InterfaceC18170g interfaceC18170g = this.f67891e.f67893g;
        if (interfaceC18170g != null) {
            interfaceC18170g.onShowFailed(c17633f);
        }
    }

    @Override // com.smartdigimkt.p1359l1.AbstractC18167d
    /* JADX INFO: renamed from: b */
    public final void mo77014b() {
    }

    @Override // com.smartdigimkt.p1359l1.AbstractC18167d
    /* JADX INFO: renamed from: b */
    public final void mo77015b(C18183t c18183t) {
        InterfaceC18170g interfaceC18170g = this.f67891e.f67893g;
        if (interfaceC18170g != null) {
            interfaceC18170g.onAdShow(c18183t);
        }
    }

    @Override // com.smartdigimkt.p1359l1.AbstractC18167d
    /* JADX INFO: renamed from: c */
    public final void mo77016c() {
        InterfaceC18170g interfaceC18170g = this.f67891e.f67893g;
        if (interfaceC18170g != null) {
            interfaceC18170g.onVideoAdPlayEnd();
        }
    }

    @Override // com.smartdigimkt.p1359l1.AbstractC18167d
    /* JADX INFO: renamed from: d */
    public final void mo77017d() {
        InterfaceC18170g interfaceC18170g = this.f67891e.f67893g;
        if (interfaceC18170g != null) {
            interfaceC18170g.onVideoAdPlayStart();
        }
    }

    @Override // com.smartdigimkt.p1359l1.AbstractC18167d
    /* JADX INFO: renamed from: a */
    public final void mo77010a() {
        InterfaceC18170g interfaceC18170g = this.f67891e.f67893g;
        if (interfaceC18170g != null) {
            interfaceC18170g.onAdClosed();
        }
        C18168e c18168e = AbstractC18165b.f67549a;
        c18168e.f67555a.remove(this.f67890d);
    }

    @Override // com.smartdigimkt.p1359l1.AbstractC18167d
    /* JADX INFO: renamed from: a */
    public final void mo77012a(C18183t c18183t) {
        InterfaceC18170g interfaceC18170g = this.f67891e.f67893g;
        if (interfaceC18170g != null) {
            interfaceC18170g.onAdClick(c18183t);
        }
    }

    @Override // com.smartdigimkt.p1359l1.AbstractC18167d
    /* JADX INFO: renamed from: a */
    public final void mo77013a(boolean z) {
        InterfaceC18170g interfaceC18170g = this.f67891e.f67893g;
        if (interfaceC18170g != null) {
            interfaceC18170g.onDeeplinkCallback(z);
        }
    }
}
