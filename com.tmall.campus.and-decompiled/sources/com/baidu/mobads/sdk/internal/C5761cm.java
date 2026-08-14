package com.baidu.mobads.sdk.internal;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;
import com.baidu.mobads.sdk.api.IXAdContainerFactory;
import com.mxchip.nordicscanner.ScanResult;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.cm */
/* JADX INFO: loaded from: classes2.dex */
public class C5761cm {

    /* JADX INFO: renamed from: b */
    public static final String f21435b = "404";

    /* JADX INFO: renamed from: c */
    public static final int f21436c = 843;

    /* JADX INFO: renamed from: d */
    protected final C5743bv f21444d = C5743bv.m18291a();

    /* JADX INFO: renamed from: h */
    private Context f21445h;

    /* JADX INFO: renamed from: a */
    public static final String f21434a = C5823z.f21883b;

    /* JADX INFO: renamed from: g */
    private static C5761cm f21439g = new C5761cm();

    /* JADX INFO: renamed from: e */
    public static volatile String f21437e = "";

    /* JADX INFO: renamed from: f */
    public static volatile String f21438f = "";

    /* JADX INFO: renamed from: i */
    private static AtomicBoolean f21440i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j */
    private static String f21441j = "";

    /* JADX INFO: renamed from: k */
    private static AtomicBoolean f21442k = new AtomicBoolean(false);

    /* JADX INFO: renamed from: l */
    private static String f21443l = "";

    /* JADX INFO: renamed from: a */
    public static C5761cm m18386a() {
        return f21439g;
    }

    private C5761cm() {
    }

    /* JADX INFO: renamed from: a */
    public void m18392a(Context context) {
        if (this.f21445h == null) {
            this.f21445h = context;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18393a(String str, String str2, String str3) {
        try {
            HashMap<String, String> map = new HashMap<>();
            map.put("ad", str3);
            map.put("stacktrace", str2);
            m18390a(str, f21435b, map);
        } catch (Exception e) {
            this.f21444d.m18296a(e);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m18390a(String str, String str2, HashMap<String, String> map) {
        Uri.Builder builder = new Uri.Builder();
        try {
            Uri.Builder builderAppendQueryParameter = builder.appendQueryParameter("type", str2).appendQueryParameter("subtype", String.valueOf(f21436c)).appendQueryParameter("p_ver", "9.450").appendQueryParameter("appsid", m18389a("appsid", new Object[0])).appendQueryParameter("v", "android_" + m18391d() + "_" + C5762cn.f21451f);
            Context context = this.f21445h;
            builderAppendQueryParameter.appendQueryParameter("pack", context != null ? context.getPackageName() : "").appendQueryParameter("sn", m18389a("encodedSn", this.f21445h)).appendQueryParameter("cuid", m18389a("encodedCUID", this.f21445h)).appendQueryParameter("os", "android").appendQueryParameter("osv", C5735bn.m18234a(this.f21445h).m18248c()).appendQueryParameter("romn", m18394b()).appendQueryParameter("romv", m18395c()).appendQueryParameter("bdr", "" + C5735bn.m18234a(this.f21445h).m18245a()).appendQueryParameter("brd", "" + m18387a(C5735bn.m18234a(this.f21445h).m18250e()));
            if (str != null && str.length() > 128) {
                int iIndexOf = str.indexOf(10);
                if (iIndexOf <= 0) {
                    iIndexOf = ScanResult.TX_POWER_NOT_PRESENT;
                }
                str = str.substring(0, iIndexOf);
            }
            builder.appendQueryParameter("reason", str);
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    builder.appendQueryParameter(entry.getKey(), entry.getValue());
                }
            }
        } catch (Throwable th) {
            this.f21444d.m18296a(th);
        }
        C5707an c5707an = new C5707an(f21434a, "POST");
        c5707an.m17984a(builder);
        c5707an.m17989b();
    }

    /* JADX INFO: renamed from: a */
    private String m18389a(String str, Object... objArr) {
        IXAdContainerFactory iXAdContainerFactoryM17904c;
        C5694aa c5694aaM17892a = C5694aa.m17892a();
        if (c5694aaM17892a != null && (iXAdContainerFactoryM17904c = c5694aaM17892a.m17904c()) != null) {
            Object remoteParam = iXAdContainerFactoryM17904c.getRemoteParam(str, objArr);
            if (remoteParam instanceof String) {
                return (String) remoteParam;
            }
            return "";
        }
        return "";
    }

    /* JADX INFO: renamed from: d */
    private String m18391d() {
        String str = C5762cn.f21450e;
        if (!"0.0".equals(str)) {
            return str;
        }
        try {
            double dM18346b = C5750cb.m18346b(C5750cb.m18336a(this.f21445h));
            return dM18346b > 0.0d ? String.valueOf(dM18346b) : str;
        } catch (Throwable th) {
            this.f21444d.m18296a(th);
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m18387a(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* JADX INFO: renamed from: b */
    public String m18394b() {
        try {
            if (f21440i.compareAndSet(false, true)) {
                Class<?> cls = Class.forName("com.huawei.system.BuildEx");
                String str = (String) cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0]);
                if (!TextUtils.isEmpty(str)) {
                    f21441j = str;
                }
            }
            return f21441j;
        } catch (Throwable th) {
            this.f21444d.m18296a(th);
            return f21441j;
        }
    }

    /* JADX INFO: renamed from: c */
    public String m18395c() {
        try {
            if (f21442k.get()) {
                return f21443l;
            }
            if (!f21440i.get()) {
                m18394b();
            }
            if (f21441j.equalsIgnoreCase("")) {
                f21442k.set(true);
                return "";
            }
            if (f21442k.compareAndSet(false, true)) {
                String strM18388a = m18388a(C3657a.f4933b, "");
                if (!TextUtils.isEmpty(strM18388a)) {
                    f21443l = strM18388a;
                }
            }
            return f21443l;
        } catch (Throwable th) {
            this.f21444d.m18296a(th);
            return f21443l;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m18388a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str3 = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
            return TextUtils.isEmpty(str3) ? str2 : str3;
        } catch (Throwable th) {
            this.f21444d.m18296a(th);
            return str2;
        }
    }
}
