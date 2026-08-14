package com.smartdigimkt.p1425w;

import com.smartdigimkt.p1419v.InterfaceC19077w;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.api.IOfferClickHandler;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.smartdigimkt.w.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C19131e implements InterfaceC19077w {

    /* JADX INFO: renamed from: a */
    public InterfaceC19077w f70463a;

    /* JADX INFO: renamed from: b */
    public boolean f70464b;

    /* JADX INFO: renamed from: c */
    public boolean f70465c;

    /* JADX INFO: renamed from: d */
    public boolean f70466d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f70467e;

    /* JADX INFO: renamed from: f */
    public boolean f70468f;

    public C19131e() {
        this.f70464b = false;
        this.f70465c = false;
        this.f70466d = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f70467e = atomicBoolean;
        this.f70468f = false;
        atomicBoolean.set(false);
        this.f70468f = false;
        this.f70464b = false;
        this.f70465c = false;
        this.f70466d = false;
    }

    @Override // com.smartdigimkt.p1419v.InterfaceC19077w
    /* JADX INFO: renamed from: a */
    public final void mo77035a() {
        if (this.f70468f || this.f70464b) {
            return;
        }
        this.f70464b = true;
        InterfaceC19077w interfaceC19077w = this.f70463a;
        if (interfaceC19077w != null) {
            interfaceC19077w.mo77035a();
        }
    }

    @Override // com.smartdigimkt.p1419v.InterfaceC19077w
    /* JADX INFO: renamed from: b */
    public final void mo77038b() {
        if (this.f70468f || this.f70465c) {
            return;
        }
        this.f70465c = true;
        C19202e.m78157a().m78162a(new RunnableC19129c(this));
    }

    @Override // com.smartdigimkt.p1419v.InterfaceC19077w
    /* JADX INFO: renamed from: c */
    public final void mo77039c() {
        this.f70467e.set(false);
        if (this.f70468f || this.f70466d) {
            return;
        }
        this.f70466d = true;
        C19202e.m78157a().m78162a(new RunnableC19130d(this));
    }

    @Override // com.smartdigimkt.p1419v.InterfaceC19077w
    /* JADX INFO: renamed from: a */
    public final void mo77036a(boolean z) {
        InterfaceC19077w interfaceC19077w;
        if (this.f70468f || (interfaceC19077w = this.f70463a) == null) {
            return;
        }
        interfaceC19077w.mo77036a(z);
    }

    @Override // com.smartdigimkt.p1419v.InterfaceC19077w
    /* JADX INFO: renamed from: a */
    public final boolean mo77037a(String str, IOfferClickHandler iOfferClickHandler) {
        InterfaceC19077w interfaceC19077w = this.f70463a;
        if (interfaceC19077w != null) {
            return interfaceC19077w.mo77037a(str, iOfferClickHandler);
        }
        return false;
    }
}
