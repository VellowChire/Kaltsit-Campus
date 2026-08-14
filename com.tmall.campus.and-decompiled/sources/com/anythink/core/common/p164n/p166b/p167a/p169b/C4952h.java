package com.anythink.core.common.p164n.p166b.p167a.p169b;

import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import java.io.IOException;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.b.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C4952h extends RuntimeException {

    /* JADX INFO: renamed from: a */
    private IOException f15635a;

    /* JADX INFO: renamed from: b */
    private IOException f15636b;

    public C4952h(IOException iOException) {
        super(iOException);
        this.f15635a = iOException;
        this.f15636b = iOException;
    }

    /* JADX INFO: renamed from: a */
    public final IOException m12033a() {
        return this.f15635a;
    }

    /* JADX INFO: renamed from: b */
    public final IOException m12035b() {
        return this.f15636b;
    }

    /* JADX INFO: renamed from: a */
    public final void m12034a(IOException iOException) {
        C4955c.m12085a(this.f15635a, iOException);
        this.f15636b = iOException;
    }
}
