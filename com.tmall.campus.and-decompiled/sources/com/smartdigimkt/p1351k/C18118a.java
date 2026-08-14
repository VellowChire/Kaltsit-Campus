package com.smartdigimkt.p1351k;

import com.smartdigimkt.dlopt.common.service.ApkDownloadService;
import com.smartdigimkt.p1321f.C17839u;
import com.smartdigimkt.p1327g.C17892r;
import com.smartdigimkt.p1327g.InterfaceC17871a;

/* JADX INFO: renamed from: com.smartdigimkt.k.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18118a implements InterfaceC17871a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17839u f67155a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ApkDownloadService f67156b;

    public C18118a(ApkDownloadService apkDownloadService, C17839u c17839u) {
        this.f67156b = apkDownloadService;
        this.f67155a = c17839u;
    }

    @Override // com.smartdigimkt.p1327g.InterfaceC17871a
    /* JADX INFO: renamed from: a */
    public final void mo76799a(C17892r c17892r, long j, long j2) {
        C17839u c17839u = this.f67155a;
        InterfaceC17871a interfaceC17871a = (InterfaceC17871a) c17839u.f65988e.get(c17892r.f66152o);
        if (interfaceC17871a != null) {
            interfaceC17871a.mo76799a(c17892r, j, j2);
        }
    }

    @Override // com.smartdigimkt.p1327g.InterfaceC17871a
    /* JADX INFO: renamed from: b */
    public final void mo76802b(C17892r c17892r, long j, long j2) {
        C17839u c17839u = this.f67155a;
        InterfaceC17871a interfaceC17871a = (InterfaceC17871a) c17839u.f65988e.get(c17892r.f66152o);
        if (interfaceC17871a != null) {
            interfaceC17871a.mo76802b(c17892r, j, j2);
        }
    }

    @Override // com.smartdigimkt.p1327g.InterfaceC17871a
    /* JADX INFO: renamed from: a */
    public final void mo76798a(C17892r c17892r, long j) {
        this.f67156b.f65620a.remove(c17892r.f66152o);
        C17839u c17839u = this.f67155a;
        InterfaceC17871a interfaceC17871a = (InterfaceC17871a) c17839u.f65988e.get(c17892r.f66152o);
        if (interfaceC17871a != null) {
            interfaceC17871a.mo76798a(c17892r, j);
        }
    }

    @Override // com.smartdigimkt.p1327g.InterfaceC17871a
    /* JADX INFO: renamed from: a */
    public final void mo76801a(C17892r c17892r, String str) {
        this.f67156b.f65620a.remove(c17892r.f66152o);
        C17839u c17839u = this.f67155a;
        InterfaceC17871a interfaceC17871a = (InterfaceC17871a) c17839u.f65988e.get(c17892r.f66152o);
        if (interfaceC17871a != null) {
            interfaceC17871a.mo76801a(c17892r, str);
        }
    }

    @Override // com.smartdigimkt.p1327g.InterfaceC17871a
    /* JADX INFO: renamed from: a */
    public final void mo76800a(C17892r c17892r, long j, long j2, int i) {
        this.f67156b.f65620a.remove(c17892r.f66152o);
        C17839u c17839u = this.f67155a;
        InterfaceC17871a interfaceC17871a = (InterfaceC17871a) c17839u.f65988e.get(c17892r.f66152o);
        if (interfaceC17871a != null) {
            interfaceC17871a.mo76800a(c17892r, j, j2, i);
        }
    }
}
