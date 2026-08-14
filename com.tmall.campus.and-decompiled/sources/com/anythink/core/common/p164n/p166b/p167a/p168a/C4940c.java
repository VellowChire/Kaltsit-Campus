package com.anythink.core.common.p164n.p166b.p167a.p168a;

import com.anythink.core.common.p164n.p166b.C5002ad;
import com.anythink.core.common.p164n.p166b.C5004af;
import com.anythink.core.common.p164n.p166b.C5012d;
import com.anythink.core.common.p164n.p166b.C5029u;
import com.anythink.core.common.p164n.p166b.p167a.AbstractC4937a;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4959d;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4960e;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.a.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4940c {

    /* JADX INFO: renamed from: a */
    public final C5002ad f15499a;

    /* JADX INFO: renamed from: b */
    public final C5004af f15500b;

    public C4940c(C5002ad c5002ad, C5004af c5004af) {
        this.f15499a = c5002ad;
        this.f15500b = c5004af;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (r3.m12575k().m12659d() == false) goto L32;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m11906a(C5004af c5004af, C5002ad c5002ad) {
        int iM12567c = c5004af.m12567c();
        if (iM12567c != 200 && iM12567c != 410 && iM12567c != 414 && iM12567c != 501 && iM12567c != 203 && iM12567c != 204) {
            if (iM12567c != 307) {
                if (iM12567c != 308 && iM12567c != 404 && iM12567c != 405) {
                    switch (iM12567c) {
                        case 300:
                        case 301:
                            break;
                        case 302:
                            break;
                        default:
                            return false;
                    }
                }
            }
            if (c5004af.m12565a("Expires") == null) {
                if (c5004af.m12575k().m12658c() == -1) {
                    if (!c5004af.m12575k().m12660e()) {
                    }
                }
            }
        }
        return (c5004af.m12575k().m12657b() || c5002ad.m12525f().m12657b()) ? false : true;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.a.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        final long f15501a;

        /* JADX INFO: renamed from: b */
        final C5002ad f15502b;

        /* JADX INFO: renamed from: c */
        final C5004af f15503c;

        /* JADX INFO: renamed from: d */
        private Date f15504d;

        /* JADX INFO: renamed from: e */
        private String f15505e;

        /* JADX INFO: renamed from: f */
        private Date f15506f;

        /* JADX INFO: renamed from: g */
        private String f15507g;

        /* JADX INFO: renamed from: h */
        private Date f15508h;

        /* JADX INFO: renamed from: i */
        private long f15509i;

        /* JADX INFO: renamed from: j */
        private long f15510j;

        /* JADX INFO: renamed from: k */
        private String f15511k;

        /* JADX INFO: renamed from: l */
        private int f15512l;

        public a(long j, C5002ad c5002ad, C5004af c5004af) {
            this.f15512l = -1;
            this.f15501a = j;
            this.f15502b = c5002ad;
            this.f15503c = c5004af;
            if (c5004af != null) {
                this.f15509i = c5004af.m12576l();
                this.f15510j = c5004af.m12577m();
                C5029u c5029uM12570f = c5004af.m12570f();
                int iM12818a = c5029uM12570f.m12818a();
                for (int i = 0; i < iM12818a; i++) {
                    String strM12819a = c5029uM12570f.m12819a(i);
                    String strM12822b = c5029uM12570f.m12822b(i);
                    if ("Date".equalsIgnoreCase(strM12819a)) {
                        this.f15504d = C4959d.m12116a(strM12822b);
                        this.f15505e = strM12822b;
                    } else if ("Expires".equalsIgnoreCase(strM12819a)) {
                        this.f15508h = C4959d.m12116a(strM12822b);
                    } else if ("Last-Modified".equalsIgnoreCase(strM12819a)) {
                        this.f15506f = C4959d.m12116a(strM12822b);
                        this.f15507g = strM12822b;
                    } else if ("ETag".equalsIgnoreCase(strM12819a)) {
                        this.f15511k = strM12822b;
                    } else if ("Age".equalsIgnoreCase(strM12819a)) {
                        this.f15512l = C4960e.m12131b(strM12822b, -1);
                    }
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:42:0x00c3  */
        /* JADX INFO: renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private C4940c m11908b() {
            long time;
            long time2;
            long time3;
            if (this.f15503c == null) {
                return new C4940c(this.f15502b, null);
            }
            if (this.f15502b.m12526g() && this.f15503c.m12569e() == null) {
                return new C4940c(this.f15502b, null);
            }
            if (!C4940c.m11906a(this.f15503c, this.f15502b)) {
                return new C4940c(this.f15502b, null);
            }
            C5012d c5012dM12525f = this.f15502b.m12525f();
            if (!c5012dM12525f.m12656a()) {
                C5002ad c5002ad = this.f15502b;
                String str = "If-Modified-Since";
                if (c5002ad.m12519a("If-Modified-Since") == null && c5002ad.m12519a("If-None-Match") == null) {
                    C5012d c5012dM12575k = this.f15503c.m12575k();
                    Date date = this.f15504d;
                    long millis = 0;
                    long jMax = date != null ? Math.max(0L, this.f15510j - date.getTime()) : 0L;
                    int i = this.f15512l;
                    if (i != -1) {
                        jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i));
                    }
                    long j = this.f15510j;
                    long j2 = jMax + (j - this.f15509i) + (this.f15501a - j);
                    if (this.f15503c.m12575k().m12658c() != -1) {
                        time2 = TimeUnit.SECONDS.toMillis(r2.m12658c());
                    } else if (this.f15508h != null) {
                        Date date2 = this.f15504d;
                        if (date2 != null) {
                            time3 = date2.getTime();
                        } else {
                            time3 = this.f15510j;
                        }
                        time2 = this.f15508h.getTime() - time3;
                        if (time2 <= 0) {
                            time2 = 0;
                        }
                    } else if (this.f15506f != null && this.f15503c.m12564a().m12518a().m12882k() == null) {
                        Date date3 = this.f15504d;
                        if (date3 != null) {
                            time = date3.getTime();
                        } else {
                            time = this.f15509i;
                        }
                        long time4 = time - this.f15506f.getTime();
                        if (time4 > 0) {
                            time2 = time4 / 10;
                        }
                    }
                    if (c5012dM12525f.m12658c() != -1) {
                        time2 = Math.min(time2, TimeUnit.SECONDS.toMillis(c5012dM12525f.m12658c()));
                    }
                    long millis2 = c5012dM12525f.m12663h() != -1 ? TimeUnit.SECONDS.toMillis(c5012dM12525f.m12663h()) : 0L;
                    if (!c5012dM12575k.m12661f() && c5012dM12525f.m12662g() != -1) {
                        millis = TimeUnit.SECONDS.toMillis(c5012dM12525f.m12662g());
                    }
                    if (!c5012dM12575k.m12656a()) {
                        long j3 = millis2 + j2;
                        if (j3 < millis + time2) {
                            C5004af.a aVarM12572h = this.f15503c.m12572h();
                            if (j3 >= time2) {
                                aVarM12572h.m12595b("Warning", "110 HttpURLConnection \"Response is stale\"");
                            }
                            if (j2 > 86400000 && this.f15503c.m12575k().m12658c() == -1 && this.f15508h == null) {
                                aVarM12572h.m12595b("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                            }
                            return new C4940c(null, aVarM12572h.m12592a());
                        }
                    }
                    String str2 = this.f15511k;
                    if (str2 != null) {
                        str = "If-None-Match";
                    } else if (this.f15506f != null) {
                        str2 = this.f15507g;
                    } else if (this.f15504d != null) {
                        str2 = this.f15505e;
                    } else {
                        return new C4940c(this.f15502b, null);
                    }
                    C5029u.a aVarM12821b = this.f15502b.m12522c().m12821b();
                    AbstractC4937a.f15492a.mo11894a(aVarM12821b, str, str2);
                    return new C4940c(this.f15502b.m12524e().m12539a(aVarM12821b.m12832a()).m12545b(), this.f15503c);
                }
            }
            return new C4940c(this.f15502b, null);
        }

        /* JADX INFO: renamed from: c */
        private long m11909c() {
            long time;
            long time2;
            if (this.f15503c.m12575k().m12658c() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.m12658c());
            }
            if (this.f15508h != null) {
                Date date = this.f15504d;
                if (date != null) {
                    time2 = date.getTime();
                } else {
                    time2 = this.f15510j;
                }
                long time3 = this.f15508h.getTime() - time2;
                if (time3 > 0) {
                    return time3;
                }
                return 0L;
            }
            if (this.f15506f != null && this.f15503c.m12564a().m12518a().m12882k() == null) {
                Date date2 = this.f15504d;
                if (date2 != null) {
                    time = date2.getTime();
                } else {
                    time = this.f15509i;
                }
                long time4 = time - this.f15506f.getTime();
                if (time4 > 0) {
                    return time4 / 10;
                }
            }
            return 0L;
        }

        /* JADX INFO: renamed from: d */
        private long m11910d() {
            Date date = this.f15504d;
            long jMax = date != null ? Math.max(0L, this.f15510j - date.getTime()) : 0L;
            int i = this.f15512l;
            if (i != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i));
            }
            long j = this.f15510j;
            return jMax + (j - this.f15509i) + (this.f15501a - j);
        }

        /* JADX INFO: renamed from: e */
        private boolean m11911e() {
            return this.f15503c.m12575k().m12658c() == -1 && this.f15508h == null;
        }

        /* JADX INFO: renamed from: a */
        private static boolean m11907a(C5002ad c5002ad) {
            return (c5002ad.m12519a("If-Modified-Since") == null && c5002ad.m12519a("If-None-Match") == null) ? false : true;
        }

        /* JADX WARN: Removed duplicated region for block: B:40:0x00c5  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x0178  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x01bf  */
        /* JADX WARN: Type inference failed for: r3v11 */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v17, types: [com.anythink.core.common.n.b.ad, com.anythink.core.common.n.b.af] */
        /* JADX WARN: Type inference failed for: r3v18 */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v8 */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final C4940c m11912a() {
            ?? r3;
            C4940c c4940c;
            long time;
            long time2;
            long time3;
            if (this.f15503c == null) {
                c4940c = new C4940c(this.f15502b, null);
            } else if ((this.f15502b.m12526g() && this.f15503c.m12569e() == null) || !C4940c.m11906a(this.f15503c, this.f15502b)) {
                c4940c = new C4940c(this.f15502b, null);
            } else {
                C5012d c5012dM12525f = this.f15502b.m12525f();
                if (!c5012dM12525f.m12656a()) {
                    C5002ad c5002ad = this.f15502b;
                    String str = "If-Modified-Since";
                    if (c5002ad.m12519a("If-Modified-Since") != null || c5002ad.m12519a("If-None-Match") != null) {
                        r3 = 0;
                        c4940c = new C4940c(this.f15502b, null);
                    } else {
                        C5012d c5012dM12575k = this.f15503c.m12575k();
                        Date date = this.f15504d;
                        long millis = 0;
                        long jMax = date != null ? Math.max(0L, this.f15510j - date.getTime()) : 0L;
                        int i = this.f15512l;
                        if (i != -1) {
                            jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i));
                        }
                        long j = this.f15510j;
                        long j2 = jMax + (j - this.f15509i) + (this.f15501a - j);
                        if (this.f15503c.m12575k().m12658c() != -1) {
                            time2 = TimeUnit.SECONDS.toMillis(r2.m12658c());
                        } else if (this.f15508h != null) {
                            Date date2 = this.f15504d;
                            if (date2 != null) {
                                time3 = date2.getTime();
                            } else {
                                time3 = this.f15510j;
                            }
                            time2 = this.f15508h.getTime() - time3;
                            if (time2 <= 0) {
                                time2 = 0;
                            }
                        } else if (this.f15506f != null && this.f15503c.m12564a().m12518a().m12882k() == null) {
                            Date date3 = this.f15504d;
                            if (date3 != null) {
                                time = date3.getTime();
                            } else {
                                time = this.f15509i;
                            }
                            long time4 = time - this.f15506f.getTime();
                            if (time4 > 0) {
                                time2 = time4 / 10;
                            }
                        }
                        if (c5012dM12525f.m12658c() != -1) {
                            time2 = Math.min(time2, TimeUnit.SECONDS.toMillis(c5012dM12525f.m12658c()));
                        }
                        long millis2 = c5012dM12525f.m12663h() != -1 ? TimeUnit.SECONDS.toMillis(c5012dM12525f.m12663h()) : 0L;
                        if (!c5012dM12575k.m12661f() && c5012dM12525f.m12662g() != -1) {
                            millis = TimeUnit.SECONDS.toMillis(c5012dM12525f.m12662g());
                        }
                        if (!c5012dM12575k.m12656a()) {
                            long j3 = millis2 + j2;
                            if (j3 < millis + time2) {
                                C5004af.a aVarM12572h = this.f15503c.m12572h();
                                if (j3 >= time2) {
                                    aVarM12572h.m12595b("Warning", "110 HttpURLConnection \"Response is stale\"");
                                }
                                if (j2 > 86400000 && this.f15503c.m12575k().m12658c() == -1 && this.f15508h == null) {
                                    aVarM12572h.m12595b("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                                }
                                r3 = 0;
                                c4940c = new C4940c(null, aVarM12572h.m12592a());
                            } else {
                                String str2 = this.f15511k;
                                if (str2 != null) {
                                    str = "If-None-Match";
                                } else if (this.f15506f != null) {
                                    str2 = this.f15507g;
                                } else if (this.f15504d != null) {
                                    str2 = this.f15505e;
                                } else {
                                    r3 = 0;
                                    c4940c = new C4940c(this.f15502b, null);
                                }
                                C5029u.a aVarM12821b = this.f15502b.m12522c().m12821b();
                                AbstractC4937a.f15492a.mo11894a(aVarM12821b, str, str2);
                                c4940c = new C4940c(this.f15502b.m12524e().m12539a(aVarM12821b.m12832a()).m12545b(), this.f15503c);
                                r3 = 0;
                            }
                        }
                    }
                }
                return (c4940c.f15499a == null || !this.f15502b.m12525f().m12664i()) ? c4940c : new C4940c(r3, r3);
            }
            r3 = 0;
            if (c4940c.f15499a == null) {
                return c4940c;
            }
        }
    }
}
