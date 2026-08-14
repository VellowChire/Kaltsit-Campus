package com.amap.api.col.p0933l;

import android.os.SystemClock;
import com.amap.api.col.p0933l.C4055ji;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.3l.jj */
/* JADX INFO: compiled from: FpsCollector.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4056jj {

    /* JADX INFO: renamed from: g */
    public static volatile C4056jj f7513g;

    /* JADX INFO: renamed from: h */
    public static Object f7514h = new Object();

    /* JADX INFO: renamed from: c */
    public long f7517c;

    /* JADX INFO: renamed from: d */
    public C4088ko f7518d;

    /* JADX INFO: renamed from: f */
    public C4088ko f7520f = new C4088ko();

    /* JADX INFO: renamed from: a */
    public C4055ji f7515a = new C4055ji();

    /* JADX INFO: renamed from: b */
    public C4057jk f7516b = new C4057jk();

    /* JADX INFO: renamed from: e */
    public C4052jf f7519e = new C4052jf();

    /* JADX INFO: renamed from: com.amap.api.col.3l.jj$a */
    /* JADX INFO: compiled from: FpsCollector.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public C4088ko f7521a;

        /* JADX INFO: renamed from: b */
        public List<C4089kp> f7522b;

        /* JADX INFO: renamed from: c */
        public long f7523c;

        /* JADX INFO: renamed from: d */
        public long f7524d;

        /* JADX INFO: renamed from: e */
        public boolean f7525e;

        /* JADX INFO: renamed from: f */
        public long f7526f;

        /* JADX INFO: renamed from: g */
        public byte f7527g;

        /* JADX INFO: renamed from: h */
        public String f7528h;

        /* JADX INFO: renamed from: i */
        public List<AbstractC4082ki> f7529i;

        /* JADX INFO: renamed from: j */
        public boolean f7530j;
    }

    /* JADX INFO: renamed from: a */
    public static C4056jj m5181a() {
        if (f7513g == null) {
            synchronized (f7514h) {
                try {
                    if (f7513g == null) {
                        f7513g = new C4056jj();
                    }
                } finally {
                }
            }
        }
        return f7513g;
    }

    /* JADX INFO: renamed from: a */
    public final C4058jl m5182a(a aVar) {
        C4058jl c4058jl = null;
        if (aVar == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C4088ko c4088ko = this.f7518d;
        if (c4088ko == null || aVar.f7521a.m5374a(c4088ko) >= 10.0d) {
            C4055ji.a aVarM5174a = this.f7515a.m5174a(aVar.f7521a, aVar.f7530j, aVar.f7527g, aVar.f7528h, aVar.f7529i);
            List<C4089kp> listM5186a = this.f7516b.m5186a(aVar.f7521a, aVar.f7522b, aVar.f7525e, aVar.f7524d, jCurrentTimeMillis);
            if (aVarM5174a != null || listM5186a != null) {
                C4080kg.m5365a(this.f7520f, aVar.f7521a, aVar.f7526f, jCurrentTimeMillis);
                c4058jl = new C4058jl(0, this.f7519e.m5168a(this.f7520f, aVarM5174a, aVar.f7523c, listM5186a));
            }
            this.f7518d = aVar.f7521a;
            this.f7517c = jElapsedRealtime;
        }
        return c4058jl;
    }
}
