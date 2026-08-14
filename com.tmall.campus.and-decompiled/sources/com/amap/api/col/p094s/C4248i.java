package com.amap.api.col.p094s;

import com.amap.api.col.p094s.C4173cc;
import com.amap.api.services.core.ServiceSettings;

/* JADX INFO: renamed from: com.amap.api.col.s.i */
/* JADX INFO: compiled from: ConfigableConst.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4248i {

    /* JADX INFO: renamed from: a */
    public static final String[] f8977a = {"com.amap.api.services", "com.amap.api.search.admic"};

    /* JADX INFO: renamed from: a */
    public static String m6604a() {
        if (ServiceSettings.getInstance().getProtocol() == 1) {
            return "http://restsdk.amap.com/v3";
        }
        return "https://restsdk.amap.com/v3";
    }

    /* JADX INFO: renamed from: b */
    public static String m6605b() {
        if (ServiceSettings.getInstance().getProtocol() == 1) {
            return "http://restsdk.amap.com/v4";
        }
        return "https://restsdk.amap.com/v4";
    }

    /* JADX INFO: renamed from: c */
    public static String m6606c() {
        if (ServiceSettings.getInstance().getProtocol() == 1) {
            return "http://restsdk.amap.com/v5";
        }
        return "https://restsdk.amap.com/v5";
    }

    /* JADX INFO: renamed from: d */
    public static String m6607d() {
        if (ServiceSettings.getInstance().getProtocol() == 1) {
            return "http://yuntuapi.amap.com";
        }
        return "https://yuntuapi.amap.com";
    }

    /* JADX INFO: renamed from: e */
    public static String m6608e() {
        if (ServiceSettings.getInstance().getProtocol() == 1) {
            return "http://restsdk.amap.com/rest/me/cpoint";
        }
        return "https://restsdk.amap.com/rest/me/cpoint";
    }

    /* JADX INFO: renamed from: a */
    public static C4173cc m6603a(boolean z) {
        try {
            return new C4173cc.a("sea", "9.5.0", "AMAP SDK Android Search 9.5.0").m6145a(f8977a).m6144a(z).m6143a("9.5.0").m6146a();
        } catch (C4160bq e) {
            C4249j.m6618a(e, "ConfigableConst", "getSDKInfo");
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m6609f() {
        if (ServiceSettings.getInstance().getProtocol() == 1) {
            return "http://m5.amap.com/ws/mapapi/shortaddress/transform";
        }
        return "https://m5.amap.com/ws/mapapi/shortaddress/transform";
    }
}
