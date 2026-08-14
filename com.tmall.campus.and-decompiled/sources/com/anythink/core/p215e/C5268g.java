package com.anythink.core.p215e;

import com.anythink.core.common.p122i.InterfaceC4687b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.e.g */
/* JADX INFO: loaded from: classes2.dex */
public class C5268g {

    /* JADX INFO: renamed from: a */
    private static final String f18443a = "g";

    /* JADX INFO: renamed from: b */
    private long f18444b = System.currentTimeMillis();

    /* JADX INFO: renamed from: c */
    private long f18445c = 86400000;

    /* JADX INFO: renamed from: d */
    private List<InterfaceC4687b> f18446d = new ArrayList();

    /* JADX INFO: renamed from: e */
    private int f18447e = 1;

    /* JADX INFO: renamed from: f */
    private long f18448f = 28800000;

    /* JADX INFO: renamed from: a */
    private List<InterfaceC4687b> m15401a() {
        return this.f18446d;
    }

    private C5268g() {
    }

    /* JADX INFO: renamed from: b */
    private boolean m15403b() {
        return System.currentTimeMillis() >= this.f18444b + this.f18445c;
    }

    /* JADX INFO: renamed from: c */
    private long m15404c() {
        return this.f18444b;
    }

    /* JADX INFO: renamed from: a */
    private void m15402a(long j) {
        this.f18444b = j;
    }

    /* JADX INFO: renamed from: d */
    private int m15405d() {
        return this.f18447e;
    }

    /* JADX INFO: renamed from: e */
    private long m15406e() {
        return this.f18448f;
    }
}
