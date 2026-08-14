package com.smartdigimkt.p1368m4;

import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.sdk.api.AdError;
import java.util.Iterator;

/* JADX INFO: renamed from: com.smartdigimkt.m4.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C18251i implements InterfaceC18021b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18256n f67809a;

    public C18251i(C18256n c18256n) {
        this.f67809a = c18256n;
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76494a(int i) {
        synchronized (this.f67809a.f67814k) {
            if (this.f67809a.f67813j != null) {
                try {
                    Iterator it = this.f67809a.f67813j.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC18021b) it.next()).mo76494a(i);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76495a(int i, Object obj) {
        synchronized (this.f67809a.f67814k) {
            if (this.f67809a.f67813j != null) {
                try {
                    Iterator it = this.f67809a.f67813j.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC18021b) it.next()).mo76495a(i, obj);
                    }
                    this.f67809a.f67813j.clear();
                } catch (Throwable unused) {
                }
            }
        }
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76496a(int i, String str, AdError adError) {
        synchronized (this.f67809a.f67814k) {
            if (this.f67809a.f67813j != null) {
                try {
                    Iterator it = this.f67809a.f67813j.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC18021b) it.next()).mo76496a(i, str, adError);
                    }
                    this.f67809a.f67813j.clear();
                } catch (Throwable unused) {
                }
            }
        }
    }
}
