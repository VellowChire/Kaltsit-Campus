package com.smartdigimkt.p1437y;

import com.smartdigimkt.p1308d0.C17631d;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.y.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C19208c implements InterfaceC18021b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17631d f70795a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f70796b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19209d f70797c;

    public C19208c(C19209d c19209d, C17631d c17631d, boolean z) {
        this.f70797c = c19209d;
        this.f70795a = c17631d;
        this.f70796b = z;
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76494a(int i) {
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76495a(int i, Object obj) {
        this.f70795a.getClass();
        synchronized (this.f70797c) {
            try {
                this.f70797c.f70801c.remove(this.f70795a.f65389a);
                if (this.f70796b) {
                    this.f70797c.m78171a(this.f70795a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76496a(int i, String str, AdError adError) {
        this.f70795a.getClass();
        synchronized (this.f70797c) {
            try {
                this.f70797c.f70801c.remove(this.f70795a.f65389a);
                if (!this.f70796b) {
                    this.f70797c.m78174b(this.f70795a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
