package com.smartdigimkt.p1315e0;

import com.smartdigimkt.p1414u0.C18986l;
import com.smartdigimkt.p1420v0.AbstractC19081a;

/* JADX INFO: renamed from: com.smartdigimkt.e0.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C17747c {

    /* JADX INFO: renamed from: a */
    public final C18986l f65654a;

    /* JADX INFO: renamed from: b */
    public final long f65655b;

    /* JADX INFO: renamed from: c */
    public final long f65656c;

    /* JADX INFO: renamed from: d */
    public final long f65657d;

    /* JADX INFO: renamed from: e */
    public final long f65658e;

    /* JADX INFO: renamed from: f */
    public final int f65659f;

    /* JADX INFO: renamed from: g */
    public final boolean f65660g;

    /* JADX INFO: renamed from: h */
    public int f65661h;

    /* JADX INFO: renamed from: i */
    public boolean f65662i;

    public C17747c() {
        C18986l c18986l = new C18986l();
        m76654a(2500, 0, "bufferForPlaybackMs", "0");
        m76654a(5000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m76654a(15000, 2500, "minBufferMs", "bufferForPlaybackMs");
        m76654a(15000, 5000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m76654a(50000, 15000, "maxBufferMs", "minBufferMs");
        this.f65654a = c18986l;
        this.f65655b = ((long) 15000) * 1000;
        this.f65656c = ((long) 50000) * 1000;
        this.f65657d = ((long) 2500) * 1000;
        this.f65658e = ((long) 5000) * 1000;
        this.f65659f = -1;
        this.f65660g = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m76655a(boolean z) {
        this.f65661h = 0;
        this.f65662i = false;
        if (z) {
            C18986l c18986l = this.f65654a;
            synchronized (c18986l) {
                c18986l.m77895a(0);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m76654a(int i, int i2, String str, String str2) {
        AbstractC19081a.m77997a(str + " cannot be less than " + str2, i >= i2);
    }
}
