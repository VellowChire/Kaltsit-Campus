package com.anythink.core.p102a;

import android.text.TextUtils;
import android.util.Pair;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.common.p119f.C4576a;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4664f;
import com.anythink.core.common.p121h.C4669k;
import com.anythink.core.common.p121h.C4670l;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.anythink.core.a.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4443e {

    /* JADX INFO: renamed from: a */
    private static final String f10346a = "AdSourceFltRuleHandler";

    /* JADX INFO: renamed from: b */
    private final C4576a f10347b;

    /* JADX INFO: renamed from: c */
    private final Map<String, Long> f10348c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e */
    private final Map<String, Pair<Integer, Long>> f10350e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d */
    private final Set<String> f10349d = new CopyOnWriteArraySet();

    public C4443e(C4576a c4576a) {
        this.f10347b = c4576a;
    }

    /* JADX INFO: renamed from: a */
    public final void m7380a(C4652bx c4652bx) {
        try {
            C4670l c4670lM9709bH = c4652bx.m9709bH();
            int iM10053a = c4670lM9709bH.m10053a();
            if (iM10053a != 3) {
                return;
            }
            String strM9576G = c4652bx.m9576G();
            if (TextUtils.isEmpty(strM9576G)) {
                return;
            }
            C4664f c4664fM7374a = m7374a("3", strM9576G, iM10053a);
            int i = 1;
            boolean z = c4664fM7374a != null;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z) {
                long jM10008i = c4664fM7374a.m10008i();
                if (jCurrentTimeMillis < c4670lM9709bH.m10056d() + jM10008i) {
                    i = 1 + c4664fM7374a.f13234a;
                    jCurrentTimeMillis = jM10008i;
                }
            } else {
                c4664fM7374a = new C4664f("3");
                c4664fM7374a.m9998a(strM9576G);
                c4664fM7374a.m9996a(iM10053a);
            }
            c4664fM7374a.m9997a(jCurrentTimeMillis);
            c4664fM7374a.f13234a = i;
            this.f10350e.put(strM9576G, new Pair<>(Integer.valueOf(i), Long.valueOf(jCurrentTimeMillis)));
            this.f10347b.m8482a(c4664fM7374a, z);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final C4669k m7381b(C4652bx c4652bx) {
        C4669k c4669k;
        try {
            String strM9576G = c4652bx.m9576G();
            int iM10053a = c4652bx.m9709bH().m10053a();
            if (TextUtils.isEmpty(strM9576G)) {
                return null;
            }
            Long l = this.f10348c.get(strM9576G);
            if (l == null) {
                C4664f c4664fM7374a = m7374a("4", strM9576G, iM10053a);
                if (c4664fM7374a == null || c4664fM7374a.m10013n() <= System.currentTimeMillis()) {
                    return null;
                }
            } else if (l.longValue() <= System.currentTimeMillis()) {
                return null;
            }
            if (iM10053a == 1) {
                c4669k = new C4669k(32, ErrorCode.getErrorCode("2036", "", ""));
            } else if (iM10053a == 2) {
                c4669k = new C4669k(33, ErrorCode.getErrorCode(ErrorCode.noFillSError, "", ""));
            } else {
                if (iM10053a != 3) {
                    return null;
                }
                c4669k = new C4669k(34, ErrorCode.getErrorCode(ErrorCode.noFillSrError, "", ""));
            }
            return c4669k;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m7382c(C4652bx c4652bx) {
        try {
            C4670l c4670lM9709bH = c4652bx.m9709bH();
            if (c4670lM9709bH == null) {
                return;
            }
            int iM10053a = c4670lM9709bH.m10053a();
            String strM9576G = c4652bx.m9576G();
            if (iM10053a == 1 && !TextUtils.isEmpty(strM9576G)) {
                List<Pair<String, String>> listM7379b = m7379b("4", strM9576G, iM10053a);
                if (this.f10349d.contains(strM9576G)) {
                    return;
                }
                this.f10349d.add(strM9576G);
                this.f10348c.remove(strM9576G);
                this.f10347b.m8484a(listM7379b);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7383d(C4652bx c4652bx) {
        C4664f c4664fM7374a;
        long jM10058f;
        long j;
        try {
            C4670l c4670lM9709bH = c4652bx.m9709bH();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iM10053a = c4670lM9709bH.m10053a();
            String strM9576G = c4652bx.m9576G();
            if (TextUtils.isEmpty(strM9576G)) {
                return;
            }
            C4664f c4664f = new C4664f("4");
            C4664f c4664f2 = null;
            if (iM10053a == 3) {
                boolean zContainsKey = this.f10350e.containsKey(strM9576G);
                Pair<Integer, Long> pair = this.f10350e.get(strM9576G);
                if (zContainsKey && pair != null) {
                    int iIntValue = ((Integer) pair.first).intValue();
                    long jLongValue = ((Long) pair.second).longValue();
                    c4664f2 = new C4664f("3");
                    c4664f2.f13234a = iIntValue;
                    c4664f2.m9997a(jLongValue);
                    c4664f2.m9996a(3);
                    c4664fM7374a = m7374a("4", strM9576G, iM10053a);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new Pair(m7377a(C4576a.a.f11996h, "="), strM9576G));
                    arrayList.add(new Pair(m7377a(C4576a.a.f12003o, "="), String.valueOf(iM10053a)));
                    c4664fM7374a = null;
                    for (C4664f c4664f3 : this.f10347b.m8480a(arrayList, 2)) {
                        if ("4".equals(c4664f3.m9995a())) {
                            c4664fM7374a = c4664f3;
                        } else if ("3".equals(c4664f3.m9995a())) {
                            c4664f2 = c4664f3;
                        }
                    }
                }
            } else {
                c4664fM7374a = m7374a("4", strM9576G, iM10053a);
            }
            boolean z = c4664fM7374a != null;
            if (!z) {
                c4664f.m9998a(strM9576G);
                c4664f.m9996a(iM10053a);
                c4664f.m9997a(jCurrentTimeMillis);
                c4664f.m10000b(1);
                c4664f.m10001b(0L);
            } else {
                c4664fM7374a.m10004e();
                int iM10012m = c4664fM7374a.m10012m() + 1;
                long jM10008i = c4664fM7374a.m10008i();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                int iM10053a2 = c4670lM9709bH.m10053a();
                if (iM10053a2 == 1) {
                    if (iM10012m >= c4670lM9709bH.m10054b()) {
                        jM10058f = c4670lM9709bH.m10058f();
                        j = jCurrentTimeMillis2 + jM10058f;
                    }
                    j = 0;
                } else if (iM10053a2 != 2) {
                    if (iM10053a2 == 3) {
                        if (jCurrentTimeMillis2 >= jM10008i + c4670lM9709bH.m10056d()) {
                            c4664fM7374a.m9997a(jCurrentTimeMillis2);
                            iM10012m = 1;
                        } else {
                            int i = c4664f2 != null ? c4664f2.f13234a : 0;
                            if (i > 0 && i >= c4670lM9709bH.m10059g() && (iM10012m * 100) / i >= c4670lM9709bH.m10057e()) {
                                jM10058f = c4670lM9709bH.m10058f();
                                j = jCurrentTimeMillis2 + jM10058f;
                            }
                        }
                    }
                    j = 0;
                } else if (jCurrentTimeMillis2 >= jM10008i + c4670lM9709bH.m10056d()) {
                    c4664fM7374a.m9997a(jCurrentTimeMillis2);
                    iM10012m = 1;
                    j = 0;
                } else {
                    if (iM10012m >= c4670lM9709bH.m10055c()) {
                        jM10058f = c4670lM9709bH.m10058f();
                        j = jCurrentTimeMillis2 + jM10058f;
                    }
                    j = 0;
                }
                c4664fM7374a.m10001b(j);
                c4664fM7374a.m10000b(iM10012m);
                c4664f = c4664fM7374a;
            }
            if (iM10053a == 1) {
                this.f10349d.remove(strM9576G);
            }
            if (iM10053a == 3 && c4664f2 != null) {
                c4664f.m9997a(c4664f2.m10008i());
            }
            this.f10348c.put(strM9576G, Long.valueOf(c4664f.m10013n()));
            this.f10347b.m8482a(c4664f, z);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static C4664f m7373a(C4670l c4670l, C4664f c4664f, C4664f c4664f2) {
        long jM10058f;
        c4664f2.m10004e();
        int i = 1;
        int iM10012m = c4664f2.m10012m() + 1;
        long jM10008i = c4664f2.m10008i();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iM10053a = c4670l.m10053a();
        long j = 0;
        if (iM10053a == 1) {
            if (iM10012m >= c4670l.m10054b()) {
                jM10058f = c4670l.m10058f();
                j = jCurrentTimeMillis + jM10058f;
            }
            i = iM10012m;
        } else if (iM10053a != 2) {
            if (iM10053a != 3) {
                i = iM10012m;
            } else if (jCurrentTimeMillis >= jM10008i + c4670l.m10056d()) {
                c4664f2.m9997a(jCurrentTimeMillis);
            } else {
                int i2 = c4664f != null ? c4664f.f13234a : 0;
                if (i2 > 0 && i2 >= c4670l.m10059g() && (iM10012m * 100) / i2 >= c4670l.m10057e()) {
                    jM10058f = c4670l.m10058f();
                    j = jCurrentTimeMillis + jM10058f;
                }
                i = iM10012m;
            }
        } else if (jCurrentTimeMillis >= jM10008i + c4670l.m10056d()) {
            c4664f2.m9997a(jCurrentTimeMillis);
        } else {
            if (iM10012m >= c4670l.m10055c()) {
                jM10058f = c4670l.m10058f();
                j = jCurrentTimeMillis + jM10058f;
            }
            i = iM10012m;
        }
        c4664f2.m10001b(j);
        c4664f2.m10000b(i);
        return c4664f2;
    }

    /* JADX INFO: renamed from: a */
    private static C4669k m7375a(int i) {
        if (i == 1) {
            return new C4669k(32, ErrorCode.getErrorCode("2036", "", ""));
        }
        if (i == 2) {
            return new C4669k(33, ErrorCode.getErrorCode(ErrorCode.noFillSError, "", ""));
        }
        if (i != 3) {
            return null;
        }
        return new C4669k(34, ErrorCode.getErrorCode(ErrorCode.noFillSrError, "", ""));
    }

    /* JADX INFO: renamed from: a */
    private static String m7376a(String str) {
        return m7377a(str, "=");
    }

    /* JADX INFO: renamed from: a */
    private static String m7377a(String str, String str2) {
        return String.format("%s %s ?", str, str2);
    }

    /* JADX INFO: renamed from: a */
    private C4664f m7374a(String str, String str2, int i) {
        List<C4664f> listM8480a = this.f10347b.m8480a(m7379b(str, str2, i), 1);
        if (listM8480a.isEmpty()) {
            return null;
        }
        return listM8480a.get(0);
    }

    /* JADX INFO: renamed from: a */
    private List<C4664f> m7378a(String str, int i) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair(m7377a(C4576a.a.f11996h, "="), str));
        arrayList.add(new Pair(m7377a(C4576a.a.f12003o, "="), String.valueOf(i)));
        return this.f10347b.m8480a(arrayList, 2);
    }

    /* JADX INFO: renamed from: b */
    private static List<Pair<String, String>> m7379b(String str, String str2, int i) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair(m7377a(C4576a.a.f11990b, "="), str));
        arrayList.add(new Pair(m7377a(C4576a.a.f11996h, "="), str2));
        arrayList.add(new Pair(m7377a(C4576a.a.f12003o, "="), String.valueOf(i)));
        return arrayList;
    }
}
