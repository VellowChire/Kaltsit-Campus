package com.smartdigimkt.p1300c;

import android.os.SystemClock;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1368m4.AbstractC18244b;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1442y4.AbstractC19235a0;
import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.c.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C17573k extends AbstractC18244b {

    /* JADX INFO: renamed from: j */
    public long f65205j;

    /* JADX INFO: renamed from: k */
    public final C17574l f65206k;

    public C17573k(C17574l c17574l) {
        super(c17574l);
        this.f65206k = c17574l;
    }

    @Override // com.smartdigimkt.p1368m4.AbstractC18244b
    /* JADX INFO: renamed from: a */
    public final void mo76528a(int i, InterfaceC18021b interfaceC18021b) {
        this.f65205j = System.currentTimeMillis();
        SystemClock.elapsedRealtime();
        super.mo76528a(0, interfaceC18021b);
    }

    @Override // com.smartdigimkt.p1368m4.AbstractC18244b
    /* JADX INFO: renamed from: a */
    public final void mo76529a(AdError adError) {
    }

    @Override // com.smartdigimkt.p1368m4.AbstractC18244b
    /* JADX INFO: renamed from: b */
    public final void mo76530b(AdError adError) {
        String code = adError.getCode();
        String message = adError.getMessage();
        this.f65206k.getClass();
        AbstractC19029h.m77937a("hf", code, message, AbstractC19235a0.m78242a("kwwsv=22gvs0dsl0fq1phwulfvolqnv1frp2dsl2frqyhuvlrq2sj"), "", "", "");
    }

    @Override // com.smartdigimkt.p1368m4.AbstractC18244b
    /* JADX INFO: renamed from: a */
    public final Object mo76527a(Object obj) {
        AbstractC19029h.m77913a(this.f65205j, System.currentTimeMillis(), "hf", (String) null);
        return obj;
    }
}
