package com.byazt.p379fx;

import com.byazt.p262an.C7020dt;
import com.byazt.p262an.C7023i;
import com.byazt.p430ib.C8239dt;
import com.byazt.p430ib.C8246jq;
import com.byazt.p430ib.C8250mg;
import com.byazt.p430ib.C8263ww;
import com.byazt.p612qq.AbstractC9650vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.fx.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 525, 15})
public final class C7913t {

    /* JADX INFO: renamed from: a */
    public final C8250mg f33921a;

    /* JADX INFO: renamed from: vf */
    public final C8263ww f33922vf;

    public C7913t(C8263ww c8263ww, C8250mg c8250mg) {
        this.f33922vf = c8263ww;
        this.f33921a = c8250mg;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (r3.m37485l().m37404dt() == false) goto L32;
     */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m35039vf(C8250mg c8250mg, C8263ww c8263ww) {
        int iM37488t = c8250mg.m37488t();
        if (iM37488t != 200 && iM37488t != 410 && iM37488t != 414 && iM37488t != 501 && iM37488t != 203 && iM37488t != 204) {
            if (iM37488t != 307) {
                if (iM37488t != 308 && iM37488t != 404 && iM37488t != 405) {
                    switch (iM37488t) {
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
            if (c8250mg.m37490vf("Expires") == null) {
                if (c8250mg.m37485l().m37409t() == -1) {
                    if (!c8250mg.m37485l().m37407i()) {
                    }
                }
            }
        }
        return (c8250mg.m37485l().m37403a() || c8263ww.m37659mj().m37403a()) ? false : true;
    }

    /* JADX INFO: renamed from: com.byazt.fx.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 525, 77})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public final C8263ww f33923a;

        /* JADX INFO: renamed from: dt */
        public Date f33924dt;

        /* JADX INFO: renamed from: fo */
        public long f33925fo;

        /* JADX INFO: renamed from: g */
        public long f33926g;

        /* JADX INFO: renamed from: i */
        public String f33927i;

        /* JADX INFO: renamed from: l */
        public int f33928l;

        /* JADX INFO: renamed from: mj */
        public String f33929mj;

        /* JADX INFO: renamed from: t */
        public final C8250mg f33930t;

        /* JADX INFO: renamed from: vf */
        public final long f33931vf;

        /* JADX INFO: renamed from: w */
        public Date f33932w;

        /* JADX INFO: renamed from: y */
        public Date f33933y;

        /* JADX INFO: renamed from: z */
        public String f33934z;

        public vf(long j, C8263ww c8263ww, C8250mg c8250mg) {
            this.f33928l = -1;
            this.f33931vf = j;
            this.f33923a = c8263ww;
            this.f33930t = c8250mg;
            if (c8250mg != null) {
                this.f33926g = c8250mg.m37484ju();
                this.f33925fo = c8250mg.m37482h();
                C8246jq c8246jqM37487mj = c8250mg.m37487mj();
                int iM37455vf = c8246jqM37487mj.m37455vf();
                for (int i = 0; i < iM37455vf; i++) {
                    String strM37456vf = c8246jqM37487mj.m37456vf(i);
                    String strM37452a = c8246jqM37487mj.m37452a(i);
                    if ("Date".equalsIgnoreCase(strM37456vf)) {
                        this.f33924dt = C7020dt.m26981vf(strM37452a);
                        this.f33927i = strM37452a;
                    } else if ("Expires".equalsIgnoreCase(strM37456vf)) {
                        this.f33933y = C7020dt.m26981vf(strM37452a);
                    } else if ("Last-Modified".equalsIgnoreCase(strM37456vf)) {
                        this.f33932w = C7020dt.m26981vf(strM37452a);
                        this.f33929mj = strM37452a;
                    } else if ("ETag".equalsIgnoreCase(strM37456vf)) {
                        this.f33934z = strM37452a;
                    } else if ("Age".equalsIgnoreCase(strM37456vf)) {
                        this.f33928l = C7023i.m26994a(strM37452a, -1);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public C7913t m35045vf() {
            C7913t c7913tM35040a = m35040a();
            return (c7913tM35040a.f33922vf == null || !this.f33923a.m37659mj().m37406g()) ? c7913tM35040a : new C7913t(null, null);
        }

        /* JADX INFO: renamed from: a */
        private C7913t m35040a() {
            String str;
            if (this.f33930t == null) {
                return new C7913t(this.f33923a, null);
            }
            if (this.f33923a.m37664y() && this.f33930t.m37492w() == null) {
                return new C7913t(this.f33923a, null);
            }
            if (!C7913t.m35039vf(this.f33930t, this.f33923a)) {
                return new C7913t(this.f33923a, null);
            }
            C8239dt c8239dtM37659mj = this.f33923a.m37659mj();
            if (c8239dtM37659mj.m37410vf() || m35044vf(this.f33923a)) {
                return new C7913t(this.f33923a, null);
            }
            C8239dt c8239dtM37485l = this.f33930t.m37485l();
            if (c8239dtM37485l.m37405fo()) {
                return new C7913t(null, this.f33930t);
            }
            long jM35041dt = m35041dt();
            long jM35043t = m35043t();
            if (c8239dtM37659mj.m37409t() != -1) {
                jM35043t = Math.min(jM35043t, TimeUnit.SECONDS.toMillis(c8239dtM37659mj.m37409t()));
            }
            long millis = 0;
            long millis2 = c8239dtM37659mj.m37412y() != -1 ? TimeUnit.SECONDS.toMillis(c8239dtM37659mj.m37412y()) : 0L;
            if (!c8239dtM37485l.m37411w() && c8239dtM37659mj.m37408mj() != -1) {
                millis = TimeUnit.SECONDS.toMillis(c8239dtM37659mj.m37408mj());
            }
            if (!c8239dtM37485l.m37410vf()) {
                long j = millis2 + jM35041dt;
                if (j < millis + jM35043t) {
                    C8250mg.vf vfVarM37481g = this.f33930t.m37481g();
                    if (j >= jM35043t) {
                        vfVarM37481g.m37509vf("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jM35041dt > 86400000 && m35042i()) {
                        vfVarM37481g.m37509vf("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new C7913t(null, vfVarM37481g.m37510vf());
                }
            }
            String str2 = this.f33934z;
            if (str2 != null) {
                str = "If-None-Match";
            } else {
                if (this.f33932w != null) {
                    str2 = this.f33929mj;
                } else if (this.f33924dt != null) {
                    str2 = this.f33927i;
                } else {
                    return new C7913t(this.f33923a, null);
                }
                str = "If-Modified-Since";
            }
            C8246jq.vf vfVarM37451a = this.f33923a.m37660t().m37451a();
            AbstractC9650vf.f43308vf.mo37561vf(vfVarM37451a, str, str2);
            return new C7913t(this.f33923a.m37663w().m37668vf(vfVarM37451a.m37464vf()).m37675vf(), this.f33930t);
        }

        /* JADX INFO: renamed from: t */
        private long m35043t() {
            if (this.f33930t.m37485l().m37409t() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.m37409t());
            }
            if (this.f33933y != null) {
                Date date = this.f33924dt;
                long time = this.f33933y.getTime() - (date != null ? date.getTime() : this.f33925fo);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f33932w != null && this.f33930t.m37489vf().m37661vf().query() == null) {
                Date date2 = this.f33924dt;
                long time2 = (date2 != null ? date2.getTime() : this.f33926g) - this.f33932w.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
            }
            return 0L;
        }

        /* JADX INFO: renamed from: dt */
        private long m35041dt() {
            Date date = this.f33924dt;
            long jMax = date != null ? Math.max(0L, this.f33925fo - date.getTime()) : 0L;
            int i = this.f33928l;
            if (i != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i));
            }
            long j = this.f33925fo;
            return jMax + (j - this.f33926g) + (this.f33931vf - j);
        }

        /* JADX INFO: renamed from: i */
        private boolean m35042i() {
            return this.f33930t.m37485l().m37409t() == -1 && this.f33933y == null;
        }

        /* JADX INFO: renamed from: vf */
        private static boolean m35044vf(C8263ww c8263ww) {
            return (c8263ww.m37662vf("If-Modified-Since") == null && c8263ww.m37662vf("If-None-Match") == null) ? false : true;
        }
    }
}
