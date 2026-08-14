package com.amap.api.col.p094s;

import android.text.TextUtils;
import com.amap.api.col.p094s.C4212do;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import java.net.Proxy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.amap.api.col.s.du */
/* JADX INFO: compiled from: Request.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4218du {

    /* JADX INFO: renamed from: d */
    public String f8846d;

    /* JADX INFO: renamed from: e */
    public boolean f8847e;

    /* JADX INFO: renamed from: f */
    public boolean f8848f;

    /* JADX INFO: renamed from: l */
    public int f8851l = 20000;

    /* JADX INFO: renamed from: m */
    public int f8852m = 20000;

    /* JADX INFO: renamed from: n */
    public Proxy f8853n = null;

    /* JADX INFO: renamed from: a */
    public boolean f8843a = false;

    /* JADX INFO: renamed from: b */
    public int f8844b = 20000;

    /* JADX INFO: renamed from: c */
    public boolean f8845c = true;

    /* JADX INFO: renamed from: g */
    public a f8849g = a.NORMAL;

    /* JADX INFO: renamed from: h */
    public b f8850h = b.FIRST_NONDEGRADE;

    /* JADX INFO: renamed from: e */
    public abstract Map<String, String> mo5789e();

    /* JADX INFO: renamed from: f */
    public abstract Map<String, String> mo5706f();

    /* JADX INFO: renamed from: g */
    public byte[] mo5810g() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public abstract String mo5711h();

    /* JADX INFO: renamed from: s */
    public final C4212do.a m6510s() {
        return null;
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.du$a */
    /* JADX INFO: compiled from: Request.java */
    public enum a {
        NORMAL(0),
        INTERRUPT_IO(1),
        NEVER(2),
        FIX(3),
        SINGLE(4);


        /* JADX INFO: renamed from: f */
        private int f8860f;

        a(int i) {
            this.f8860f = i;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.du$b */
    /* JADX INFO: compiled from: Request.java */
    public enum b {
        FIRST_NONDEGRADE(0),
        NEVER_GRADE(1),
        DEGRADE_BYERROR(2),
        DEGRADE_ONLY(3),
        FIX_NONDEGRADE(4),
        FIX_DEGRADE_BYERROR(5),
        FIX_DEGRADE_ONLY(6);


        /* JADX INFO: renamed from: h */
        private int f8869h;

        b(int i) {
            this.f8869h = i;
        }

        /* JADX INFO: renamed from: a */
        public final int m6517a() {
            return this.f8869h;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m6518b() {
            int i = this.f8869h;
            return i == FIRST_NONDEGRADE.f8869h || i == NEVER_GRADE.f8869h || i == FIX_NONDEGRADE.f8869h;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m6519c() {
            int i = this.f8869h;
            return i == DEGRADE_BYERROR.f8869h || i == DEGRADE_ONLY.f8869h || i == FIX_DEGRADE_BYERROR.f8869h || i == FIX_DEGRADE_ONLY.f8869h;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m6520d() {
            int i = this.f8869h;
            return i == DEGRADE_BYERROR.f8869h || i == FIX_DEGRADE_BYERROR.f8869h;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m6521e() {
            return this.f8869h == NEVER_GRADE.f8869h;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.du$c */
    /* JADX INFO: compiled from: Request.java */
    public enum c {
        HTTP(0),
        HTTPS(1);


        /* JADX INFO: renamed from: c */
        private int f8873c;

        c(int i) {
            this.f8873c = i;
        }
    }

    /* JADX INFO: renamed from: k */
    public final String m6502k() {
        return m6494a(mo5711h());
    }

    /* JADX INFO: renamed from: a */
    public final String m6494a(String str) {
        byte[] bArrMo5810g = mo5810g();
        if (bArrMo5810g == null || bArrMo5810g.length == 0) {
            return str;
        }
        Map<String, String> mapMo5789e = mo5789e();
        HashMap<String, String> map = C4212do.f8762e;
        if (map != null) {
            if (mapMo5789e != null) {
                mapMo5789e.putAll(map);
            } else {
                mapMo5789e = map;
            }
        }
        if (mapMo5789e == null) {
            return str;
        }
        String strM6451a = C4215dr.m6451a(mapMo5789e);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append("?");
        stringBuffer.append(strM6451a);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: l */
    public final String m6503l() {
        return m6494a(mo5979a());
    }

    /* JADX INFO: renamed from: i */
    public String mo5982i() {
        return "";
    }

    /* JADX INFO: renamed from: a */
    public String mo5979a() {
        return mo5711h();
    }

    /* JADX INFO: renamed from: a */
    public final void m6495a(int i) {
        this.f8851l = i;
    }

    /* JADX INFO: renamed from: b */
    public final void m6499b(int i) {
        this.f8852m = i;
    }

    /* JADX INFO: renamed from: m */
    public final int m6504m() {
        return this.f8851l;
    }

    /* JADX INFO: renamed from: n */
    public final Proxy m6505n() {
        return this.f8853n;
    }

    /* JADX INFO: renamed from: c */
    public String mo5704c() {
        return "";
    }

    /* JADX INFO: renamed from: a */
    public final void m6496a(a aVar) {
        this.f8849g = aVar;
    }

    /* JADX INFO: renamed from: o */
    public final a m6506o() {
        return this.f8849g;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m6507p() {
        return this.f8843a;
    }

    /* JADX INFO: renamed from: q */
    public final void m6508q() {
        this.f8843a = true;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m6509r() {
        return this.f8848f;
    }

    /* JADX INFO: renamed from: a */
    public final void m6498a(c cVar) {
        this.f8848f = cVar == c.HTTPS;
    }

    /* JADX INFO: renamed from: t */
    public final b m6511t() {
        return this.f8850h;
    }

    /* JADX INFO: renamed from: a */
    public final void m6497a(b bVar) {
        this.f8850h = bVar;
    }

    /* JADX INFO: renamed from: u */
    public final int m6512u() {
        return this.f8844b;
    }

    /* JADX INFO: renamed from: c */
    public final void m6500c(int i) {
        this.f8844b = i;
    }

    /* JADX INFO: renamed from: b_ */
    public boolean mo6311b_() {
        return this.f8845c;
    }

    /* JADX INFO: renamed from: v */
    public final void m6513v() {
        this.f8845c = false;
    }

    /* JADX INFO: renamed from: w */
    public final String m6514w() {
        return this.f8846d;
    }

    /* JADX INFO: renamed from: d */
    public final void m6501d(String str) {
        this.f8846d = str;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m6515x() {
        return this.f8847e;
    }

    /* JADX INFO: renamed from: y */
    public final String m6516y() {
        String strMo5704c;
        try {
            strMo5704c = mo5704c();
        } catch (Throwable th) {
            th = th;
            strMo5704c = "";
        }
        try {
            if (TextUtils.isEmpty(strMo5704c)) {
                if (this.f8843a) {
                    strMo5704c = m6493b(((AbstractC4213dp) this).m6428j());
                } else {
                    strMo5704c = m6492a(mo5706f());
                }
            }
        } catch (Throwable th2) {
            th = th2;
            C4194cx.m6297a(th, "ht", "pnfr");
        }
        return strMo5704c;
    }

    /* JADX INFO: renamed from: a */
    private static String m6492a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        try {
            if (map.containsKey("platinfo")) {
                return m6493b(map.get("platinfo"));
            }
            return null;
        } catch (Throwable th) {
            C4194cx.m6297a(th, "ht", "pnfh");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m6493b(String str) {
        String str2;
        String strTrim = "";
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split("&");
                if (strArrSplit.length > 1) {
                    int length = strArrSplit.length;
                    int i = 0;
                    String str3 = "";
                    while (true) {
                        if (i >= length) {
                            str2 = "";
                            break;
                        }
                        str2 = strArrSplit[i];
                        if (str2.contains("sdkversion")) {
                            str3 = str2;
                        }
                        if (str2.contains(InnoMain.INNO_KEY_PRODUCT)) {
                            break;
                        }
                        i++;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        String[] strArrSplit2 = str2.split("=");
                        if (strArrSplit2.length > 1) {
                            strTrim = strArrSplit2[1].trim();
                            if (!TextUtils.isEmpty(str3) && TextUtils.isEmpty(C4183cm.m6234a(strTrim))) {
                                String[] strArrSplit3 = str3.split("=");
                                if (strArrSplit3.length > 1) {
                                    C4183cm.m6235a(strTrim, strArrSplit3[1].trim());
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            C4194cx.m6297a(th, "ht", "pnfp");
        }
        return strTrim;
    }
}
