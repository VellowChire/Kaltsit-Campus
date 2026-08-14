package com.kuaishou.weapon.p887p0;

import android.os.Build;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.co */
/* JADX INFO: loaded from: classes5.dex */
public class C12965co {

    /* JADX INFO: renamed from: a */
    static C12965co f54410a;

    /* JADX INFO: renamed from: b */
    static C12965co f54411b;

    /* JADX INFO: renamed from: c */
    static C12965co f54412c;

    /* JADX INFO: renamed from: d */
    private long f54413d;

    /* JADX INFO: renamed from: e */
    private a f54414e;

    static {
        m58433c();
    }

    /* JADX INFO: renamed from: com.kuaishou.weapon.p0.co$a */
    public enum a {
        DWORD(4),
        QWORD(8);


        /* JADX INFO: renamed from: c */
        int f54418c;

        a(int i) {
            this.f54418c = i;
        }
    }

    /* JADX INFO: renamed from: a */
    public long m58434a() {
        return this.f54413d;
    }

    /* JADX INFO: renamed from: a */
    public void m58435a(long j) {
        this.f54413d = j;
    }

    /* JADX INFO: renamed from: b */
    public a m58437b() {
        return this.f54414e;
    }

    /* JADX INFO: renamed from: a */
    public void m58436a(a aVar) {
        this.f54414e = aVar;
    }

    /* JADX INFO: renamed from: c */
    private static void m58433c() {
        f54410a = new C12965co();
        f54411b = new C12965co();
        f54412c = new C12965co();
        C12965co c12965co = f54411b;
        a aVar = a.DWORD;
        c12965co.m58436a(aVar);
        int i = Build.VERSION.SDK_INT;
        if (C12966cp.m58438a()) {
            C12965co c12965co2 = f54410a;
            a aVar2 = a.QWORD;
            c12965co2.m58436a(aVar2);
            f54412c.m58436a(aVar2);
            switch (i) {
                case 26:
                case 27:
                    f54410a.m58435a(40L);
                    f54412c.m58435a(32L);
                    f54411b.m58435a(4L);
                    return;
                case 28:
                case 29:
                    f54410a.m58435a(32L);
                    f54412c.m58435a(24L);
                    f54411b.m58435a(4L);
                    return;
                default:
                    throw new RuntimeException("API LEVEL: " + i + " is not supported now : (");
            }
        }
        f54410a.m58436a(aVar);
        f54412c.m58436a(aVar);
        switch (i) {
            case 26:
            case 27:
                f54410a.m58435a(28L);
                f54412c.m58435a(24L);
                f54411b.m58435a(4L);
                return;
            case 28:
            case 29:
                f54410a.m58435a(24L);
                f54412c.m58435a(20L);
                f54411b.m58435a(4L);
                return;
            default:
                throw new RuntimeException("API LEVEL: " + i + " is not supported now : (");
        }
    }
}
