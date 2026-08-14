package com.meizu.cloud.pushsdk.p1186c.p1191e;

import com.meizu.cloud.pushsdk.p1186c.p1187a.C16584b;
import com.meizu.cloud.pushsdk.p1186c.p1187a.C16585c;
import com.meizu.cloud.pushsdk.p1186c.p1187a.EnumC16587e;
import com.meizu.cloud.pushsdk.p1186c.p1188b.C16588a;
import com.meizu.cloud.pushsdk.p1186c.p1189c.C16599k;
import com.meizu.cloud.pushsdk.p1186c.p1194h.C16623a;
import com.meizu.cloud.pushsdk.p1186c.p1194h.C16624b;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.e.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C16605c {
    /* JADX INFO: renamed from: a */
    public static <T> C16585c<T> m72699a(C16584b c16584b) {
        int iM72470g = c16584b.m72470g();
        return iM72470g != 0 ? iM72470g != 1 ? iM72470g != 2 ? new C16585c<>(new C16588a()) : m72702d(c16584b) : m72701c(c16584b) : m72700b(c16584b);
    }

    /* JADX INFO: renamed from: b */
    public static <T> C16585c<T> m72700b(C16584b c16584b) {
        try {
            try {
                C16599k c16599kM72692a = C16603a.m72692a(c16584b);
                if (c16599kM72692a == null) {
                    C16585c<T> c16585c = new C16585c<>(C16624b.m72776a(new C16588a()));
                    C16623a.m72772a(c16599kM72692a, c16584b);
                    return c16585c;
                }
                if (c16584b.m72469f() == EnumC16587e.OK_HTTP_RESPONSE) {
                    C16585c<T> c16585c2 = new C16585c<>(c16599kM72692a);
                    c16585c2.m72544a(c16599kM72692a);
                    C16623a.m72772a(c16599kM72692a, c16584b);
                    return c16585c2;
                }
                if (c16599kM72692a.m72666a() >= 400) {
                    C16585c<T> c16585c3 = new C16585c<>(C16624b.m72777a(new C16588a(c16599kM72692a), c16584b, c16599kM72692a.m72666a()));
                    c16585c3.m72544a(c16599kM72692a);
                    C16623a.m72772a(c16599kM72692a, c16584b);
                    return c16585c3;
                }
                C16585c<T> c16585cM72461a = c16584b.m72461a(c16599kM72692a);
                c16585cM72461a.m72544a(c16599kM72692a);
                C16623a.m72772a(c16599kM72692a, c16584b);
                return c16585cM72461a;
            } catch (C16588a e) {
                C16585c<T> c16585c4 = new C16585c<>(C16624b.m72776a(new C16588a(e)));
                C16623a.m72772a(null, c16584b);
                return c16585c4;
            } catch (Exception e2) {
                C16585c<T> c16585c5 = new C16585c<>(C16624b.m72778a(e2));
                C16623a.m72772a(null, c16584b);
                return c16585c5;
            }
        } catch (Throwable th) {
            C16623a.m72772a(null, c16584b);
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public static <T> C16585c<T> m72701c(C16584b c16584b) {
        try {
            C16599k c16599kM72694b = C16603a.m72694b(c16584b);
            if (c16599kM72694b == null) {
                return new C16585c<>(C16624b.m72776a(new C16588a()));
            }
            if (c16599kM72694b.m72666a() >= 400) {
                C16585c<T> c16585c = new C16585c<>(C16624b.m72777a(new C16588a(c16599kM72694b), c16584b, c16599kM72694b.m72666a()));
                c16585c.m72544a(c16599kM72694b);
                return c16585c;
            }
            C16585c<T> c16585c2 = new C16585c<>("success");
            c16585c2.m72544a(c16599kM72694b);
            return c16585c2;
        } catch (C16588a e) {
            return new C16585c<>(C16624b.m72776a(new C16588a(e)));
        } catch (Exception e2) {
            return new C16585c<>(C16624b.m72778a(e2));
        }
    }

    /* JADX INFO: renamed from: d */
    public static <T> C16585c<T> m72702d(C16584b c16584b) {
        try {
            try {
                C16599k c16599kM72695c = C16603a.m72695c(c16584b);
                if (c16599kM72695c == null) {
                    C16585c<T> c16585c = new C16585c<>(C16624b.m72776a(new C16588a()));
                    C16623a.m72772a(c16599kM72695c, c16584b);
                    return c16585c;
                }
                if (c16584b.m72469f() == EnumC16587e.OK_HTTP_RESPONSE) {
                    C16585c<T> c16585c2 = new C16585c<>(c16599kM72695c);
                    c16585c2.m72544a(c16599kM72695c);
                    C16623a.m72772a(c16599kM72695c, c16584b);
                    return c16585c2;
                }
                if (c16599kM72695c.m72666a() >= 400) {
                    C16585c<T> c16585c3 = new C16585c<>(C16624b.m72777a(new C16588a(c16599kM72695c), c16584b, c16599kM72695c.m72666a()));
                    c16585c3.m72544a(c16599kM72695c);
                    C16623a.m72772a(c16599kM72695c, c16584b);
                    return c16585c3;
                }
                C16585c<T> c16585cM72461a = c16584b.m72461a(c16599kM72695c);
                c16585cM72461a.m72544a(c16599kM72695c);
                C16623a.m72772a(c16599kM72695c, c16584b);
                return c16585cM72461a;
            } catch (C16588a e) {
                C16585c<T> c16585c4 = new C16585c<>(C16624b.m72776a(e));
                C16623a.m72772a(null, c16584b);
                return c16585c4;
            } catch (Exception e2) {
                C16585c<T> c16585c5 = new C16585c<>(C16624b.m72778a(e2));
                C16623a.m72772a(null, c16584b);
                return c16585c5;
            }
        } catch (Throwable th) {
            C16623a.m72772a(null, c16584b);
            throw th;
        }
    }
}
