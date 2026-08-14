package com.smartdigimkt.p1420v0;

import android.os.SystemClock;
import com.smartdigimkt.p1315e0.AbstractC17745b;
import com.smartdigimkt.p1315e0.C17744a0;

/* JADX INFO: renamed from: com.smartdigimkt.v0.n */
/* JADX INFO: loaded from: classes6.dex */
public final class C19094n implements InterfaceC19087g {

    /* JADX INFO: renamed from: b */
    public boolean f70356b;

    /* JADX INFO: renamed from: c */
    public long f70357c;

    /* JADX INFO: renamed from: d */
    public long f70358d;

    /* JADX INFO: renamed from: a */
    public final InterfaceC19082b f70355a = InterfaceC19082b.f70326a;

    /* JADX INFO: renamed from: e */
    public C17744a0 f70359e = C17744a0.f65647e;

    /* JADX INFO: renamed from: a */
    public final void m78029a(long j) {
        this.f70357c = j;
        if (this.f70356b) {
            ((C19095o) this.f70355a).getClass();
            this.f70358d = SystemClock.elapsedRealtime();
        }
    }

    @Override // com.smartdigimkt.p1420v0.InterfaceC19087g
    /* JADX INFO: renamed from: b */
    public final long mo76660b() {
        long j = this.f70357c;
        if (!this.f70356b) {
            return j;
        }
        ((C19095o) this.f70355a).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f70358d;
        C17744a0 c17744a0 = this.f70359e;
        return j + (c17744a0.f65648a == 1.0f ? AbstractC17745b.m76646a(jElapsedRealtime) : jElapsedRealtime * ((long) c17744a0.f65651d));
    }

    @Override // com.smartdigimkt.p1420v0.InterfaceC19087g
    /* JADX INFO: renamed from: a */
    public final C17744a0 mo76659a(C17744a0 c17744a0) {
        if (this.f70356b) {
            m78029a(mo76660b());
        }
        this.f70359e = c17744a0;
        return c17744a0;
    }

    @Override // com.smartdigimkt.p1420v0.InterfaceC19087g
    /* JADX INFO: renamed from: a */
    public final C17744a0 mo76658a() {
        return this.f70359e;
    }
}
