package com.smartdigimkt.p1408t0;

import com.smartdigimkt.p1315e0.C17754f0;
import com.smartdigimkt.p1420v0.AbstractC19100t;

/* JADX INFO: renamed from: com.smartdigimkt.t0.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C18947m {

    /* JADX INFO: renamed from: a */
    public final int f69996a;

    /* JADX INFO: renamed from: b */
    public final C17754f0[] f69997b;

    /* JADX INFO: renamed from: c */
    public final C18945k f69998c;

    /* JADX INFO: renamed from: d */
    public final Object f69999d;

    public C18947m(C17754f0[] c17754f0Arr, C18942h[] c18942hArr, C18943i c18943i) {
        this.f69997b = c17754f0Arr;
        this.f69998c = new C18945k(c18942hArr);
        this.f69999d = c18943i;
        this.f69996a = c17754f0Arr.length;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77876a(int i) {
        return this.f69997b[i] != null;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77877a(C18947m c18947m, int i) {
        return c18947m != null && AbstractC19100t.m78043a(this.f69997b[i], c18947m.f69997b[i]) && AbstractC19100t.m78043a(this.f69998c.f69994b[i], c18947m.f69998c.f69994b[i]);
    }
}
