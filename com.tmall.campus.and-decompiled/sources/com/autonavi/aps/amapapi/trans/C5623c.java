package com.autonavi.aps.amapapi.trans;

import android.content.Context;
import com.amap.api.col.p0933l.AbstractC4020ia;
import com.amap.api.col.p0933l.C3945fg;
import com.amap.api.col.p0933l.C3947fi;
import com.amap.api.col.p0933l.C3950fl;
import com.amap.api.col.p0933l.C3955fq;
import com.amap.api.col.p0933l.C3957fs;
import com.amap.api.col.p0933l.C4012ht;
import com.amap.api.col.p0933l.C4021ib;
import com.amap.api.maps.model.amap3dmodeltile.AMap3DTileBuildType;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.autonavi.aps.amapapi.utils.C5635i;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.p1574uc.webview.export.media.CommandID;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import java.util.HashMap;
import java.util.Locale;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.trans.c */
/* JADX INFO: compiled from: LocNetManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5623c {

    /* JADX INFO: renamed from: b */
    private static C5623c f20751b;

    /* JADX INFO: renamed from: a */
    C4012ht f20752a;

    /* JADX INFO: renamed from: c */
    private Context f20753c;

    /* JADX INFO: renamed from: d */
    private int f20754d = C5628b.f20864i;

    /* JADX INFO: renamed from: e */
    private boolean f20755e = false;

    /* JADX INFO: renamed from: f */
    private int f20756f = 0;

    private C5623c(Context context) {
        this.f20752a = null;
        this.f20753c = null;
        try {
            C3950fl.m4452a().m4457a(context);
        } catch (Throwable unused) {
        }
        this.f20753c = context;
        this.f20752a = C4012ht.m4964a();
    }

    /* JADX INFO: renamed from: a */
    public static C5623c m17573a(Context context) {
        if (f20751b == null) {
            f20751b = new C5623c(context);
        }
        return f20751b;
    }

    /* JADX INFO: renamed from: a */
    public final void m17577a(long j, boolean z, int i) {
        try {
            this.f20755e = z;
            this.f20754d = Long.valueOf(j).intValue();
            this.f20756f = i;
        } catch (Throwable th) {
            C5628b.m17647a(th, "LocNetManager", CommandID.setOption);
        }
    }

    /* JADX INFO: renamed from: a */
    public final C5624d m17575a(Context context, byte[] bArr, String str, String str2, boolean z) {
        try {
            HashMap map = new HashMap(16);
            C5624d c5624d = new C5624d(context, C5628b.m17656c());
            try {
                map.put("Content-Type", "application/octet-stream");
                map.put("Accept-Encoding", "gzip");
                map.put("gzipped", "1");
                map.put("Connection", "Keep-Alive");
                map.put(RequestParamsUtils.USER_AGENT_KEY, "AMAP_Location_SDK_Android 6.2.0");
                map.put("KEY", C3945fg.m4293f(context));
                map.put("enginever", C5628b.f20856a);
                String strM4359a = C3947fi.m4359a();
                String strM4361a = C3947fi.m4361a(context, strM4359a, "key=" + C3945fg.m4293f(context));
                map.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, strM4359a);
                map.put("scode", strM4361a);
                if (Double.valueOf(C5628b.f20856a).doubleValue() >= 5.3d) {
                    map.put("aps_s_src", "openapi");
                }
                map.put("encr", "1");
                c5624d.m17582b(map);
                String str3 = "loc";
                if (!z) {
                    str3 = "locf";
                }
                c5624d.m17583b(true);
                c5624d.m17578a(String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s", "6.2.0", str3, 3));
                c5624d.m17580a(z);
                c5624d.m17581b(str);
                c5624d.m17585c(str2);
                c5624d.m17586c(C5635i.m17758a(bArr));
                c5624d.setProxy(C3955fq.m4500a(context));
                HashMap map2 = new HashMap(16);
                map2.put("output", "bin");
                map2.put("policy", AMap3DTileBuildType.AIRPORT_TERMINAL);
                int i = this.f20756f;
                if (i == 0) {
                    map2.remove("custom");
                } else if (i == 1) {
                    map2.put("custom", "language:cn");
                } else if (i == 2) {
                    map2.put("custom", "language:en");
                } else {
                    map2.remove("custom");
                }
                c5624d.m17579a(map2);
                c5624d.setConnectionTimeout(this.f20754d);
                c5624d.setSoTimeout(this.f20754d);
                if (!this.f20755e) {
                    return c5624d;
                }
                c5624d.setHttpProtocol(AbstractC4020ia.c.HTTPS);
                return c5624d;
            } catch (Throwable unused) {
                return c5624d;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C4021ib m17574a(C5624d c5624d) throws Throwable {
        if (this.f20755e) {
            c5624d.setHttpProtocol(AbstractC4020ia.c.HTTPS);
        }
        return C4012ht.m4966a(c5624d);
    }

    /* JADX INFO: renamed from: a */
    public final String m17576a(Context context, double d, double d2) {
        try {
            HashMap map = new HashMap(16);
            C5624d c5624d = new C5624d(context, C5628b.m17656c());
            map.clear();
            map.put("Content-Type", "application/x-www-form-urlencoded");
            map.put("Connection", "Keep-Alive");
            map.put(RequestParamsUtils.USER_AGENT_KEY, "AMAP_Location_SDK_Android 6.2.0");
            HashMap map2 = new HashMap(16);
            map2.put("custom", "26260A1F00020002");
            map2.put("key", C3945fg.m4293f(context));
            int i = this.f20756f;
            if (i == 0) {
                map2.remove("language");
            } else if (i == 1) {
                map2.put("language", "zh-CN");
            } else if (i == 2) {
                map2.put("language", "en");
            } else {
                map2.remove("language");
            }
            map2.put("curLocationType", C5635i.m17792m(this.f20753c) ? "coarseLoc" : "fineLoc");
            String strM4359a = C3947fi.m4359a();
            String strM4361a = C3947fi.m4361a(context, strM4359a, C3957fs.m4540b(map2));
            map2.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, strM4359a);
            map2.put("scode", strM4361a);
            c5624d.m17584b(("output=json&radius=1000&extensions=all&location=" + d2 + SymbolExpUtil.SYMBOL_COMMA + d).getBytes("UTF-8"));
            c5624d.m17583b(false);
            c5624d.m17580a(true);
            c5624d.m17578a(String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s", "6.2.0", "loc", 3));
            c5624d.m17579a(map2);
            c5624d.m17582b(map);
            c5624d.setProxy(C3955fq.m4500a(context));
            c5624d.setConnectionTimeout(C5628b.f20864i);
            c5624d.setSoTimeout(C5628b.f20864i);
            try {
                c5624d.m17585c("http://dualstack-arestapi.amap.com/v3/geocode/regeo");
                c5624d.m17581b("http://restsdk.amap.com/v3/geocode/regeo");
                if (this.f20755e) {
                    c5624d.setHttpProtocol(AbstractC4020ia.c.HTTPS);
                }
                return new String(C4012ht.m4966a(c5624d).f7381a, SymbolExpUtil.CHARSET_UTF8);
            } catch (Throwable th) {
                C5628b.m17647a(th, "LocNetManager", TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_METHOD_POST);
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }
}
