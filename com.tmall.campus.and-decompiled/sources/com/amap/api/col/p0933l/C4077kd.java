package com.amap.api.col.p0933l;

import android.os.SystemClock;
import android.util.LongSparseArray;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.3l.kd */
/* JADX INFO: compiled from: RssiInfoManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4077kd {

    /* JADX INFO: renamed from: g */
    public static volatile C4077kd f7568g;

    /* JADX INFO: renamed from: h */
    public static Object f7569h = new Object();

    /* JADX INFO: renamed from: e */
    public Object f7574e = new Object();

    /* JADX INFO: renamed from: f */
    public Object f7575f = new Object();

    /* JADX INFO: renamed from: a */
    public LongSparseArray<a> f7570a = new LongSparseArray<>();

    /* JADX INFO: renamed from: b */
    public LongSparseArray<a> f7571b = new LongSparseArray<>();

    /* JADX INFO: renamed from: c */
    public LongSparseArray<a> f7572c = new LongSparseArray<>();

    /* JADX INFO: renamed from: d */
    public LongSparseArray<a> f7573d = new LongSparseArray<>();

    /* JADX INFO: renamed from: a */
    public static C4077kd m5332a() {
        if (f7568g == null) {
            synchronized (f7569h) {
                try {
                    if (f7568g == null) {
                        f7568g = new C4077kd();
                    }
                } finally {
                }
            }
        }
        return f7568g;
    }

    /* JADX INFO: renamed from: a */
    public final void m5337a(List<InterfaceC4076kc> list) {
        if (list.isEmpty()) {
            return;
        }
        synchronized (this.f7574e) {
            m5334a(list, this.f7570a, this.f7571b);
            LongSparseArray<a> longSparseArray = this.f7570a;
            this.f7570a = this.f7571b;
            this.f7571b = longSparseArray;
            longSparseArray.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    public final short m5336a(long j) {
        return m5333a(this.f7570a, j);
    }

    /* JADX INFO: renamed from: b */
    public final void m5339b(List<InterfaceC4076kc> list) {
        if (list.isEmpty()) {
            return;
        }
        synchronized (this.f7575f) {
            m5334a(list, this.f7572c, this.f7573d);
            LongSparseArray<a> longSparseArray = this.f7572c;
            this.f7572c = this.f7573d;
            this.f7573d = longSparseArray;
            longSparseArray.clear();
        }
    }

    /* JADX INFO: renamed from: b */
    public final short m5338b(long j) {
        return m5333a(this.f7572c, j);
    }

    /* JADX INFO: renamed from: a */
    public static void m5334a(List<InterfaceC4076kc> list, LongSparseArray<a> longSparseArray, LongSparseArray<a> longSparseArray2) {
        long jM5335b = m5335b();
        byte b = 0;
        if (longSparseArray.size() == 0) {
            for (InterfaceC4076kc interfaceC4076kc : list) {
                a aVar = new a(b);
                aVar.f7576a = interfaceC4076kc.mo5331b();
                aVar.f7577b = jM5335b;
                aVar.f7578c = false;
                longSparseArray2.put(interfaceC4076kc.mo5330a(), aVar);
            }
            return;
        }
        for (InterfaceC4076kc interfaceC4076kc2 : list) {
            long jMo5330a = interfaceC4076kc2.mo5330a();
            a aVar2 = longSparseArray.get(jMo5330a);
            if (aVar2 == null) {
                aVar2 = new a(b);
                aVar2.f7576a = interfaceC4076kc2.mo5331b();
                aVar2.f7577b = jM5335b;
                aVar2.f7578c = true;
            } else if (aVar2.f7576a != interfaceC4076kc2.mo5331b()) {
                aVar2.f7576a = interfaceC4076kc2.mo5331b();
                aVar2.f7577b = jM5335b;
                aVar2.f7578c = true;
            }
            longSparseArray2.put(jMo5330a, aVar2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static short m5333a(LongSparseArray<a> longSparseArray, long j) {
        synchronized (longSparseArray) {
            try {
                a aVar = longSparseArray.get(j);
                if (aVar == null) {
                    return (short) 0;
                }
                short sMax = (short) Math.max(1L, Math.min(32767L, (m5335b() - aVar.f7577b) / 1000));
                if (!aVar.f7578c) {
                    sMax = (short) (-sMax);
                }
                return sMax;
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static long m5335b() {
        return SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.kd$a */
    /* JADX INFO: compiled from: RssiInfoManager.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f7576a;

        /* JADX INFO: renamed from: b */
        public long f7577b;

        /* JADX INFO: renamed from: c */
        public boolean f7578c;

        public a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }
}
