package com.anythink.core.common.p120g;

import com.anythink.core.api.ATSDK;
import com.anythink.core.common.p117d.C4559i;

/* JADX INFO: renamed from: com.anythink.core.common.g.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4596a {

    /* JADX INFO: renamed from: a */
    protected static final String f12267a = "cn-api.anythinktech.com";

    /* JADX INFO: renamed from: b */
    protected static final String f12268b = "cn-api-sec.anythinktech.com";

    /* JADX INFO: renamed from: c */
    public static final String f12269c = "https://se.anythinktech.com/v2/open/ns";

    /* JADX INFO: renamed from: d */
    public static final String f12270d = "https://se.anythinktech.com/v2/open/api_hb";

    /* JADX INFO: renamed from: e */
    public static final String f12271e = "https://cn-api.anythinktech.com/v2/open/app";

    /* JADX INFO: renamed from: f */
    public static final String f12272f = "https://cn-api-sec.anythinktech.com/v2/open/app";

    /* JADX INFO: renamed from: g */
    public static final String f12273g = "https://cn-api.anythinktech.com/v2/open/placement";

    /* JADX INFO: renamed from: h */
    public static final String f12274h = "https://cn-api-sec.anythinktech.com/v2/open/placement";

    /* JADX INFO: renamed from: i */
    public static final String f12275i = "https://ssapi.anythinktech.com/sdk/realtime_waterfall";

    /* JADX INFO: renamed from: j */
    public static final String f12276j = "https://cn-api.anythinktech.com/v2/open/pl_wf";

    /* JADX INFO: renamed from: k */
    public static final String f12277k = "https://cn-da.anythinktech.com/v1/open/da";

    /* JADX INFO: renamed from: l */
    public static final String f12278l = "https://cn-tk.anythinktech.com/v2/open/anr";

    /* JADX INFO: renamed from: m */
    public static final String f12279m = "https://cn-tk.anythinktech.com/v1/open/tk";

    /* JADX INFO: renamed from: n */
    public static final String f12280n;

    /* JADX INFO: renamed from: o */
    public static final String f12281o;

    /* JADX INFO: renamed from: p */
    public static final String f12282p;

    /* JADX INFO: renamed from: q */
    public static final String f12283q;

    /* JADX INFO: renamed from: r */
    public static final String f12284r;

    /* JADX INFO: renamed from: s */
    public static final String f12285s = "";

    /* JADX INFO: renamed from: t */
    public static final String f12286t;

    /* JADX INFO: renamed from: u */
    public static final String f12287u;

    /* JADX INFO: renamed from: v */
    public static final String f12288v;

    /* JADX INFO: renamed from: w */
    public static final String f12289w;

    /* JADX INFO: renamed from: x */
    public static final String f12290x = "https:///gdpr/PrivacyPolicySetting.html";

    static {
        String strM8766e;
        StringBuilder sb = new StringBuilder("https://");
        if (ATSDK.isCnSDK()) {
            strM8766e = "cn-api.anythinktech.com";
        } else {
            C4598c.m8739a();
            strM8766e = C4598c.m8766e();
        }
        sb.append(strM8766e);
        sb.append("/v2/open/eu");
        f12280n = sb.toString();
        f12281o = "https://adx.anythinktech.com/bid";
        f12282p = "https://adx.anythinktech.com/request";
        f12283q = "https://adxcn-tk.anythinktech.com/v1";
        f12284r = "https://adx.anythinktech.com/openapi/req";
        f12286t = "https://cn-tk.anythinktech.com/ss/rrd";
        f12287u = "https://cn-api.anythinktech.com/v2/open/area";
        f12288v = "https://cn-api.anythinktech.com/v2/open/m_adapter";
        f12289w = "https://cn-api.anythinktech.com/v2/open/dna";
    }

    /* JADX INFO: renamed from: a */
    public static String m8731a() {
        return "cn-api.anythinktech.com";
    }

    /* JADX INFO: renamed from: c */
    private static String m8733c() {
        return "cn-api-sec.anythinktech.com";
    }

    /* JADX INFO: renamed from: b */
    public static String m8732b() {
        return C4559i.g.a.f11415c;
    }

    /* JADX INFO: renamed from: d */
    private static String m8734d() {
        return C4559i.g.a.f11416d;
    }

    /* JADX INFO: renamed from: e */
    private static String m8735e() {
        return C4559i.g.a.f11417e;
    }

    /* JADX INFO: renamed from: f */
    private static String m8736f() {
        if (ATSDK.isCnSDK()) {
            return "cn-api.anythinktech.com";
        }
        C4598c.m8739a();
        return C4598c.m8766e();
    }

    /* JADX INFO: renamed from: g */
    private static String m8737g() {
        return C4559i.g.a.f11418f;
    }
}
