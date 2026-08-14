package com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.p1550c.p1551f;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.x.c.f.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23340a {

    /* JADX INFO: renamed from: d */
    private int f73057d;

    /* JADX INFO: renamed from: e */
    private int f73058e;

    /* JADX INFO: renamed from: a */
    private b f73054a = new b(310);

    /* JADX INFO: renamed from: b */
    private c[] f73055b = new c[310];

    /* JADX INFO: renamed from: c */
    private d[] f73056c = new d[310];

    /* JADX INFO: renamed from: f */
    private double[] f73059f = new double[310];

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.x.c.f.a$b */
    public class b {

        /* JADX INFO: renamed from: a */
        a[] f73060a;

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.x.c.f.a$b$a */
        public class a {

            /* JADX INFO: renamed from: a */
            int f73062a;

            /* JADX INFO: renamed from: b */
            int f73063b;

            /* JADX INFO: renamed from: c */
            int f73064c;

            /* JADX INFO: renamed from: d */
            double f73065d;

            public a() {
            }

            /* JADX INFO: renamed from: a */
            public double m80289a() {
                return C23340a.this.f73059f[this.f73063b + 1] - C23340a.this.f73059f[this.f73062a];
            }

            /* JADX INFO: renamed from: a */
            public void m80290a(int i, int i2) {
                this.f73062a = i;
                this.f73063b = i2;
                this.f73065d = 0.0d;
                this.f73064c = 0;
            }

            /* JADX INFO: renamed from: b */
            public int m80291b() {
                return (this.f73062a + this.f73063b) >> 1;
            }
        }

        public b(int i) {
            int i2 = i * 3;
            this.f73060a = new a[i2];
            for (int i3 = 1; i3 < i2; i3++) {
                this.f73060a[i3] = new a();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m80286a(int i) {
            double dM80289a;
            a[] aVarArr = this.f73060a;
            a aVar = aVarArr[i];
            if (aVar.f73064c > 0) {
                dM80289a = aVar.m80289a();
            } else if (aVar.f73062a == aVar.f73063b) {
                dM80289a = 0.0d;
            } else {
                int i2 = i << 1;
                dM80289a = aVarArr[i2].f73065d + aVarArr[i2 | 1].f73065d;
            }
            aVar.f73065d = dM80289a;
        }

        /* JADX INFO: renamed from: a */
        public void m80287a(int i, int i2, int i3) {
            this.f73060a[i3].m80290a(i, i2);
            if (i == i2) {
                return;
            }
            int iM80291b = this.f73060a[i3].m80291b();
            int i4 = i3 << 1;
            m80287a(i, iM80291b, i4);
            m80287a(iM80291b + 1, i2, i4 | 1);
        }

        /* JADX INFO: renamed from: a */
        public void m80288a(int i, int i2, int i3, int i4) {
            a aVar = this.f73060a[i3];
            if (aVar.f73062a >= i && aVar.f73063b <= i2) {
                aVar.f73064c += i4;
                m80286a(i3);
                return;
            }
            int iM80291b = aVar.m80291b();
            if (i <= iM80291b) {
                m80288a(i, i2, i3 << 1, i4);
            }
            if (i2 > iM80291b) {
                m80288a(i, i2, (i3 << 1) | 1, i4);
            }
            m80286a(i3);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.x.c.f.a$c */
    public class c implements Comparable<c> {

        /* JADX INFO: renamed from: a */
        int f73067a;

        /* JADX INFO: renamed from: b */
        int f73068b;

        /* JADX INFO: renamed from: c */
        int f73069c;

        /* JADX INFO: renamed from: d */
        double f73070d;

        private c() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            double d = this.f73070d;
            double d2 = cVar.f73070d;
            if (d < d2) {
                return -1;
            }
            return (d != d2 || this.f73069c <= cVar.f73069c) ? 1 : -1;
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.x.c.f.a$d */
    public class d implements Comparable<d> {

        /* JADX INFO: renamed from: a */
        int f73072a;

        /* JADX INFO: renamed from: b */
        double f73073b;

        private d() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return this.f73073b < dVar.f73073b ? -1 : 1;
        }
    }

    public C23340a() {
        for (int i = 0; i <= 300; i += 2) {
            this.f73055b[i] = new c();
            int i2 = i + 1;
            this.f73055b[i2] = new c();
            this.f73056c[i] = new d();
            this.f73056c[i2] = new d();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m80282a() {
        Arrays.sort(this.f73056c, 1, (this.f73057d * 2) + 1);
        this.f73058e = 1;
        for (int i = 1; i <= this.f73057d * 2; i++) {
            if (i > 1) {
                d[] dVarArr = this.f73056c;
                if (dVarArr[i].f73073b != dVarArr[i - 1].f73073b) {
                    this.f73058e++;
                }
            }
            double[] dArr = this.f73059f;
            int i2 = this.f73058e;
            d dVar = this.f73056c[i];
            dArr[i2] = dVar.f73073b;
            int i3 = dVar.f73072a;
            c[] cVarArr = this.f73055b;
            if (i3 > 0) {
                c cVar = cVarArr[i3];
                cVarArr[i3 + 1].f73067a = i2;
                cVar.f73067a = i2;
            } else {
                int i4 = -i3;
                c cVar2 = cVarArr[i4];
                cVarArr[i4 + 1].f73068b = i2;
                cVar2.f73068b = i2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m80284b(List<C23341b> list) {
        int i = 1;
        for (C23341b c23341b : list) {
            c[] cVarArr = this.f73055b;
            c cVar = cVarArr[i];
            cVar.f73070d = c23341b.f73075a;
            cVar.f73069c = 1;
            d[] dVarArr = this.f73056c;
            d dVar = dVarArr[i];
            dVar.f73072a = i;
            dVar.f73073b = c23341b.f73076b;
            int i2 = i + 1;
            c cVar2 = cVarArr[i2];
            cVar2.f73070d = c23341b.f73077c;
            cVar2.f73069c = -1;
            d dVar2 = dVarArr[i2];
            dVar2.f73072a = -i;
            dVar2.f73073b = c23341b.f73078d;
            i += 2;
        }
    }

    /* JADX INFO: renamed from: a */
    public double m80285a(List<C23341b> list) {
        double d2 = 0.0d;
        try {
            System.currentTimeMillis();
            this.f73057d = list.size();
            m80284b(list);
            m80282a();
            Arrays.sort(this.f73055b, 1, (this.f73057d * 2) + 1);
            this.f73054a.m80287a(1, this.f73058e - 1, 1);
            b bVar = this.f73054a;
            c cVar = this.f73055b[1];
            bVar.m80288a(cVar.f73067a, cVar.f73068b - 1, 1, 1);
            for (int i = 2; i <= this.f73057d * 2; i++) {
                b bVar2 = this.f73054a;
                double d3 = bVar2.f73060a[1].f73065d;
                c[] cVarArr = this.f73055b;
                c cVar2 = cVarArr[i];
                d2 += d3 * (cVar2.f73070d - cVarArr[i - 1].f73070d);
                bVar2.m80288a(cVar2.f73067a, cVar2.f73068b - 1, 1, cVar2.f73069c);
            }
            System.currentTimeMillis();
            new DecimalFormat("0.00");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return d2;
    }
}
