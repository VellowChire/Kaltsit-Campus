package com.octopus.p1218ad.internal.p1260c;

import com.octopus.p1218ad.model.OctLocation;

/* JADX INFO: renamed from: com.octopus.ad.internal.c.l */
/* JADX INFO: compiled from: LocationInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17244l {

    /* JADX INFO: renamed from: d */
    private static C17244l f63776d;

    /* JADX INFO: renamed from: b */
    public OctLocation f63778b;

    /* JADX INFO: renamed from: a */
    public boolean f63777a = true;

    /* JADX INFO: renamed from: c */
    private int f63779c = -1;

    /* JADX INFO: renamed from: a */
    public static C17244l m75132a() {
        C17244l c17244l;
        synchronized (C17244l.class) {
            try {
                if (f63776d == null) {
                    f63776d = new C17244l();
                }
                c17244l = f63776d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c17244l;
    }

    private C17244l() {
    }

    /* JADX INFO: renamed from: b */
    public int m75133b() {
        return this.f63779c;
    }
}
