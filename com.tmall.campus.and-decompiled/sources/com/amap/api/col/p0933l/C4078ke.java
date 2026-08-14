package com.amap.api.col.p0933l;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.3l.ke */
/* JADX INFO: compiled from: RssiManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4078ke {
    /* JADX INFO: renamed from: a */
    public static long m5340a(int i, int i2) {
        return (((long) i2) & 4294967295L) | ((((long) i) & 4294967295L) << 32);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m5342a(List<AbstractC4082ki> list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    ArrayList arrayList = new ArrayList(list.size());
                    for (AbstractC4082ki abstractC4082ki : list) {
                        if (abstractC4082ki instanceof C4084kk) {
                            C4084kk c4084kk = (C4084kk) abstractC4082ki;
                            arrayList.add(new a(c4084kk.f7600j, c4084kk.f7601k, c4084kk.f7588c));
                        } else if (abstractC4082ki instanceof C4085kl) {
                            C4085kl c4085kl = (C4085kl) abstractC4082ki;
                            arrayList.add(new a(c4085kl.f7606j, c4085kl.f7607k, c4085kl.f7588c));
                        } else if (abstractC4082ki instanceof C4086km) {
                            C4086km c4086km = (C4086km) abstractC4082ki;
                            arrayList.add(new a(c4086km.f7611j, c4086km.f7612k, c4086km.f7588c));
                        } else if (abstractC4082ki instanceof C4083kj) {
                            C4083kj c4083kj = (C4083kj) abstractC4082ki;
                            arrayList.add(new a(c4083kj.f7596k, c4083kj.f7597l, c4083kj.f7588c));
                        }
                    }
                    C4077kd.m5332a().m5337a(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m5344b(List<C4089kp> list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    ArrayList arrayList = new ArrayList(list.size());
                    for (C4089kp c4089kp : list) {
                        arrayList.add(new b(c4089kp.f7627a, c4089kp.f7629c));
                    }
                    C4077kd.m5332a().m5339b(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized short m5341a(long j) {
        return C4077kd.m5332a().m5336a(j);
    }

    /* JADX INFO: renamed from: b */
    public static synchronized short m5343b(long j) {
        return C4077kd.m5332a().m5338b(j);
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.ke$a */
    /* JADX INFO: compiled from: RssiManager.java */
    public static class a implements InterfaceC4076kc {

        /* JADX INFO: renamed from: a */
        public int f7579a;

        /* JADX INFO: renamed from: b */
        public int f7580b;

        /* JADX INFO: renamed from: c */
        public int f7581c;

        public a(int i, int i2, int i3) {
            this.f7579a = i;
            this.f7580b = i2;
            this.f7581c = i3;
        }

        @Override // com.amap.api.col.p0933l.InterfaceC4076kc
        /* JADX INFO: renamed from: a */
        public final long mo5330a() {
            return C4078ke.m5340a(this.f7579a, this.f7580b);
        }

        @Override // com.amap.api.col.p0933l.InterfaceC4076kc
        /* JADX INFO: renamed from: b */
        public final int mo5331b() {
            return this.f7581c;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.ke$b */
    /* JADX INFO: compiled from: RssiManager.java */
    public static class b implements InterfaceC4076kc {

        /* JADX INFO: renamed from: a */
        public long f7582a;

        /* JADX INFO: renamed from: b */
        public int f7583b;

        public b(long j, int i) {
            this.f7582a = j;
            this.f7583b = i;
        }

        @Override // com.amap.api.col.p0933l.InterfaceC4076kc
        /* JADX INFO: renamed from: a */
        public final long mo5330a() {
            return this.f7582a;
        }

        @Override // com.amap.api.col.p0933l.InterfaceC4076kc
        /* JADX INFO: renamed from: b */
        public final int mo5331b() {
            return this.f7583b;
        }
    }
}
