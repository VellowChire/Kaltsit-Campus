package com.smartdigimkt.p1292a5;

import com.smartdigimkt.p1299b5.C17562a;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.a5.z */
/* JADX INFO: loaded from: classes6.dex */
public final class C17516z implements InterfaceC18021b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17562a f65069a;

    public C17516z(C17562a c17562a) {
        this.f65069a = c17562a;
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76494a(int i) {
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76495a(int i, Object obj) {
        C17492b0.m76486a(this.f65069a);
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76496a(int i, String str, AdError adError) {
        this.f65069a.f65177i = adError.getCode();
        this.f65069a.f65178j = adError.getMessage();
        C17492b0.m76486a(this.f65069a);
    }
}
