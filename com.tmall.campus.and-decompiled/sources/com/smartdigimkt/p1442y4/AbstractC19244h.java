package com.smartdigimkt.p1442y4;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.webkit.WebSettings;
import com.anythink.core.bridge.C4489a;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p157m.C4902f;
import com.kuaishou.weapon.p887p0.C12995g;
import com.smartdigimkt.p1311d3.C17710a;
import com.smartdigimkt.p1311d3.C17722m;
import com.smartdigimkt.p1311d3.RunnableC17717h;
import com.smartdigimkt.p1318e3.C17795b;
import com.smartdigimkt.p1318e3.C17796c;
import com.smartdigimkt.p1337h3.C18019d;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1399r4.AbstractC18805b;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1437y.AbstractC19212g;
import com.smartdigimkt.p1440y2.AbstractC19223a;
import com.smartdigimkt.p1440y2.AbstractC19230h;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1446z2.AbstractC19302b;
import com.smartdigimkt.sdk.core.bridge.entity.AppInfoEntity;
import com.smartdigimkt.sdk.core.bridge.entity.DeviceInfoEntity;
import com.taobao.android.weex_framework.util.AtomString;
import com.tencent.p1478mm.opensdk.openapi.IWXAPI;
import com.tencent.p1478mm.opensdk.openapi.WXAPIFactory;
import java.io.File;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.security.MessageDigest;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.smartdigimkt.y4.h */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19244h {

    /* JADX INFO: renamed from: A */
    public static volatile int f70924A;

    /* JADX INFO: renamed from: B */
    public static volatile int f70925B;

    /* JADX INFO: renamed from: C */
    public static volatile int f70926C;

    /* JADX INFO: renamed from: D */
    public static volatile int f70927D;

    /* JADX INFO: renamed from: E */
    public static volatile int f70928E;

    /* JADX INFO: renamed from: F */
    public static volatile int f70929F;

    /* JADX INFO: renamed from: G */
    public static volatile String f70930G;

    /* JADX INFO: renamed from: H */
    public static volatile String f70931H;

    /* JADX INFO: renamed from: I */
    public static volatile String f70932I;

    /* JADX INFO: renamed from: J */
    public static volatile String f70933J;

    /* JADX INFO: renamed from: K */
    public static volatile String f70934K;

    /* JADX INFO: renamed from: L */
    public static volatile String f70935L;

    /* JADX INFO: renamed from: M */
    public static volatile String f70936M;

    /* JADX INFO: renamed from: N */
    public static String f70937N;

    /* JADX INFO: renamed from: O */
    public static String f70938O;

    /* JADX INFO: renamed from: P */
    public static String f70939P;

    /* JADX INFO: renamed from: Q */
    public static String f70940Q;

    /* JADX INFO: renamed from: R */
    public static String f70941R;

    /* JADX INFO: renamed from: S */
    public static String f70942S;

    /* JADX INFO: renamed from: T */
    public static String f70943T;

    /* JADX INFO: renamed from: U */
    public static String f70944U;

    /* JADX INFO: renamed from: V */
    public static String f70945V;

    /* JADX INFO: renamed from: W */
    public static String f70946W;

    /* JADX INFO: renamed from: X */
    public static String f70947X;

    /* JADX INFO: renamed from: Y */
    public static String f70948Y;

    /* JADX INFO: renamed from: Z */
    public static String f70949Z;

    /* JADX INFO: renamed from: a */
    public static volatile String f70950a;

    /* JADX INFO: renamed from: a0 */
    public static volatile PackageInfo f70951a0;

    /* JADX INFO: renamed from: b */
    public static String f70952b;

    /* JADX INFO: renamed from: b0 */
    public static BatteryManager f70953b0;

    /* JADX INFO: renamed from: c */
    public static String f70954c;

    /* JADX INFO: renamed from: c0 */
    public static C18019d f70955c0;

    /* JADX INFO: renamed from: d */
    public static String f70956d;

    /* JADX INFO: renamed from: d0 */
    public static DeviceInfoEntity f70957d0;

    /* JADX INFO: renamed from: e */
    public static volatile String f70958e;

    /* JADX INFO: renamed from: e0 */
    public static AppInfoEntity f70959e0;

    /* JADX INFO: renamed from: f */
    public static int f70960f;

    /* JADX INFO: renamed from: f0 */
    public static final Object f70961f0;

    /* JADX INFO: renamed from: g */
    public static volatile boolean f70962g;

    /* JADX INFO: renamed from: g0 */
    public static final Object f70963g0;

    /* JADX INFO: renamed from: h */
    public static String f70964h;

    /* JADX INFO: renamed from: h0 */
    public static final Object f70965h0;

    /* JADX INFO: renamed from: i */
    public static volatile PackageInfo f70966i;

    /* JADX INFO: renamed from: i0 */
    public static final Object f70967i0;

    /* JADX INFO: renamed from: j */
    public static volatile String f70968j;

    /* JADX INFO: renamed from: j0 */
    public static final Object f70969j0;

    /* JADX INFO: renamed from: k */
    public static volatile String f70970k;

    /* JADX INFO: renamed from: k0 */
    public static final Object f70971k0;

    /* JADX INFO: renamed from: l */
    public static volatile boolean f70972l;

    /* JADX INFO: renamed from: l0 */
    public static final Object f70973l0;

    /* JADX INFO: renamed from: m */
    public static String f70974m;

    /* JADX INFO: renamed from: m0 */
    public static final Object f70975m0;

    /* JADX INFO: renamed from: n */
    public static String f70976n;

    /* JADX INFO: renamed from: n0 */
    public static final Object f70977n0;

    /* JADX INFO: renamed from: o */
    public static String f70978o;

    /* JADX INFO: renamed from: o0 */
    public static final Object f70979o0;

    /* JADX INFO: renamed from: p */
    public static String f70980p;

    /* JADX INFO: renamed from: p0 */
    public static final Object f70981p0;

    /* JADX INFO: renamed from: q */
    public static int f70982q;

    /* JADX INFO: renamed from: q0 */
    public static final Object f70983q0;

    /* JADX INFO: renamed from: r */
    public static String f70984r;

    /* JADX INFO: renamed from: r0 */
    public static final Object f70985r0;

    /* JADX INFO: renamed from: s */
    public static String f70986s;

    /* JADX INFO: renamed from: s0 */
    public static final Object f70987s0;

    /* JADX INFO: renamed from: t */
    public static String f70988t;

    /* JADX INFO: renamed from: t0 */
    public static final Object f70989t0;

    /* JADX INFO: renamed from: u */
    public static String f70990u;

    /* JADX INFO: renamed from: u0 */
    public static final Object f70991u0;

    /* JADX INFO: renamed from: v */
    public static String f70992v;

    /* JADX INFO: renamed from: w */
    public static volatile String f70993w;

    /* JADX INFO: renamed from: x */
    public static volatile String f70994x;

    /* JADX INFO: renamed from: y */
    public static volatile int f70995y;

    /* JADX INFO: renamed from: z */
    public static volatile double f70996z;

    static {
        new JSONObject();
        f70956d = "";
        f70970k = null;
        f70972l = false;
        f70974m = "";
        f70976n = "";
        f70978o = "";
        f70980p = "";
        f70982q = 0;
        f70984r = "";
        f70986s = "";
        f70988t = null;
        f70990u = "";
        f70992v = "";
        f70993w = null;
        f70994x = null;
        f70995y = -1;
        f70996z = 0.0d;
        f70924A = -1;
        f70925B = -999;
        f70926C = -1;
        f70927D = -1;
        f70928E = -1;
        f70929F = -1;
        f70961f0 = new Object();
        f70963g0 = new Object();
        f70965h0 = new Object();
        f70967i0 = new Object();
        f70969j0 = new Object();
        f70971k0 = new Object();
        f70973l0 = new Object();
        f70975m0 = new Object();
        f70977n0 = new Object();
        f70979o0 = new Object();
        f70981p0 = new Object();
        f70983q0 = new Object();
        f70985r0 = new Object();
        f70987s0 = new Object();
        f70989t0 = new Object();
        f70991u0 = new Object();
    }

    /* JADX INFO: renamed from: A */
    public static String m78253A() {
        String str = C19229g.m78213f().f70874i;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        if (c19181aM78058a != null) {
            return c19181aM78058a.f70646Q;
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public static void m78254B() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C17710a(AbstractC19223a.f70835a, "hw_ver"));
        arrayList.add(new C17710a(AbstractC19223a.f70836b, "hw_hms_ver"));
        arrayList.add(new C17710a(AbstractC19223a.f70842h, "mi_global_ver"));
        C17722m c17722mM76626b = C17722m.m76626b();
        c17722mM76626b.getClass();
        if (!C19229g.m78213f().m78221a(C4902f.f15184bG) && arrayList.size() > 0) {
            C19202e.m78157a().m78163a(new RunnableC17717h(c17722mM76626b, arrayList), Math.max(0L, AbstractC19230h.f70899h), 2);
        }
    }

    /* JADX INFO: renamed from: C */
    public static boolean m78255C() {
        AppInfoEntity appInfoEntity = f70959e0;
        return appInfoEntity != null && appInfoEntity.getMediationPlatform() == 1;
    }

    /* JADX INFO: renamed from: D */
    public static String m78256D() {
        if (!TextUtils.isEmpty(f70970k)) {
            return f70970k;
        }
        synchronized (f70965h0) {
            try {
                if (!TextUtils.isEmpty(f70970k)) {
                    return f70970k;
                }
                DeviceInfoEntity deviceInfoEntity = f70957d0;
                if (deviceInfoEntity != null) {
                    String userAgent = deviceInfoEntity.getUserAgent();
                    if (!TextUtils.isEmpty(userAgent)) {
                        f70970k = userAgent;
                        if (!TextUtils.isEmpty(f70970k)) {
                            AbstractC19261y.m78365a(C19229g.m78213f().m78225d(), "sdm_adx_rp_sdk", AbstractC18805b.f68814a, f70970k);
                        }
                    }
                }
                if (f70970k == null) {
                    f70970k = AbstractC19261y.m78366b(C19229g.m78213f().m78225d(), "sdm_adx_rp_sdk", AbstractC18805b.f68814a);
                }
                return f70970k;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public static boolean m78257E() {
        if (C17796c.m76781a(C19229g.m78213f().m78225d()).m76782a()) {
            return ((C19111d.m78055c().m78058a().f70644O == 1) ^ true) || C19229g.m78213f().m78221a("device_minor_data_deny");
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static void m78262a(AbstractMap abstractMap) {
        if (abstractMap != null) {
            try {
                if (abstractMap.isEmpty()) {
                    return;
                }
                Object obj = abstractMap.get(C4489a.a.f10526a);
                Object obj2 = abstractMap.get(C4489a.a.f10527b);
                m78261a(obj instanceof Bundle ? (DeviceInfoEntity) AbstractC19302b.m78403a((Bundle) obj, DeviceInfoEntity.class) : null, obj2 instanceof Bundle ? (AppInfoEntity) AbstractC19302b.m78403a((Bundle) obj2, AppInfoEntity.class) : null);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m78263b() {
        if (!C17796c.m76781a(C19229g.m78213f().m78225d()).m76782a()) {
            return -1;
        }
        if (f70960f <= 0 && !f70962g) {
            synchronized (f70973l0) {
                try {
                    if (!f70962g) {
                        int i = 1;
                        f70962g = true;
                        if (Settings.Secure.getInt(C19229g.m78213f().m78225d().getContentResolver(), "limit_ad_tracking") != 0) {
                            i = 2;
                        }
                        f70960f = i;
                    }
                } catch (Throwable unused) {
                    f70960f = -1;
                } finally {
                }
            }
        }
        return f70960f;
    }

    /* JADX INFO: renamed from: c */
    public static String m78266c() {
        if (m78257E()) {
            return "";
        }
        if (f70949Z == null) {
            try {
                f70949Z = Build.BOARD;
            } catch (Throwable unused) {
                f70949Z = "";
            }
        }
        String str = f70949Z;
        if (str == null) {
            f70949Z = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f70949Z;
    }

    /* JADX INFO: renamed from: d */
    public static String m78269d() {
        if (m78257E()) {
            return "";
        }
        if (f70941R == null) {
            try {
                f70941R = Build.BOOTLOADER;
            } catch (Throwable unused) {
                f70941R = "";
            }
        }
        String str = f70941R;
        if (str == null) {
            f70941R = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f70941R;
    }

    /* JADX INFO: renamed from: e */
    public static String m78271e() {
        if (m78257E()) {
            return "";
        }
        if (f70944U == null) {
            try {
                f70944U = Build.VERSION.CODENAME;
            } catch (Throwable unused) {
                f70944U = "";
            }
        }
        String str = f70944U;
        if (str == null) {
            f70944U = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f70944U;
    }

    /* JADX INFO: renamed from: f */
    public static String m78273f() {
        if (m78257E()) {
            return "";
        }
        if (f70947X == null) {
            try {
                f70947X = Build.DISPLAY;
            } catch (Throwable unused) {
                f70947X = "";
            }
        }
        String str = f70947X;
        if (str == null) {
            f70947X = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f70947X;
    }

    /* JADX INFO: renamed from: g */
    public static void m78275g(Context context) {
        if (context != null && !C19229g.m78213f().m78221a("ua") && C17796c.m76781a(C19229g.m78213f().m78225d()).m76782a() && TextUtils.isEmpty(m78256D())) {
            synchronized (f70965h0) {
                try {
                    if (f70972l) {
                        return;
                    }
                    f70972l = true;
                    try {
                        f70970k = WebSettings.getDefaultUserAgent(context);
                        AbstractC19261y.m78365a(context, "sdm_adx_rp_sdk", AbstractC18805b.f68814a, f70970k);
                    } catch (Throwable unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m78277h() {
        if (m78257E()) {
            return "";
        }
        if (f70943T == null) {
            try {
                f70943T = Build.HOST;
            } catch (Throwable unused) {
                f70943T = "";
            }
        }
        String str = f70943T;
        if (str == null) {
            f70943T = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f70943T;
    }

    /* JADX INFO: renamed from: i */
    public static int m78278i(Context context) {
        if (context == null) {
            context = C19229g.m78213f().m78225d();
        }
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    /* JADX INFO: renamed from: j */
    public static int m78280j(Context context) {
        if (context == null) {
            context = C19229g.m78213f().m78225d();
        }
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* JADX INFO: renamed from: k */
    public static String m78283k(Context context) {
        if (f70934K == null) {
            synchronized (f70987s0) {
                try {
                    if (f70934K == null) {
                        String strM78350a = AbstractC19252p.m78350a(context, "ro.product.cpu.abi");
                        f70934K = (strM78350a == null || TextUtils.isEmpty(strM78350a) || !strM78350a.contains("x86")) ? "2" : "1";
                    }
                } finally {
                }
            }
        }
        return f70934K;
    }

    /* JADX INFO: renamed from: l */
    public static String m78285l(Context context) {
        if (f70935L == null) {
            synchronized (f70989t0) {
                try {
                    if (f70935L == null) {
                        f70935L = "1".equals(AbstractC19252p.m78350a(context, "ro.kernel.qemu")) ? "1" : "2";
                    }
                } finally {
                }
            }
        }
        return f70935L;
    }

    /* JADX INFO: renamed from: m */
    public static String m78287m(Context context) {
        if (context == null || C19229g.m78213f().m78221a("gaid")) {
            return "";
        }
        String strM78294q = m78294q();
        if (!TextUtils.isEmpty(strM78294q)) {
            return strM78294q;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return "";
        }
        synchronized (f70969j0) {
            try {
                if (!TextUtils.isEmpty(f70950a)) {
                    return f70950a;
                }
                DeviceInfoEntity deviceInfoEntity = f70957d0;
                if (deviceInfoEntity != null) {
                    String gaid = deviceInfoEntity.getGaid();
                    if (!TextUtils.isEmpty(gaid) && !Pattern.matches("^[0-]+$", gaid)) {
                        f70950a = gaid;
                        f70950a = gaid;
                        AbstractC19261y.m78365a(C19229g.m78213f().m78225d(), "sdm_adx_rp_sdk", "sdm_adx_rp_gaid", f70950a);
                    }
                }
                if (!TextUtils.isEmpty(f70950a)) {
                    return f70950a;
                }
                CallableC19243g callableC19243g = new CallableC19243g(context);
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
                try {
                    String str = (String) threadPoolExecutor.submit(callableC19243g).get(2L, TimeUnit.SECONDS);
                    if (!TextUtils.isEmpty(str) && !Pattern.matches("^[0-]+$", str)) {
                        f70950a = str;
                        AbstractC19261y.m78365a(C19229g.m78213f().m78225d(), "sdm_adx_rp_sdk", "sdm_adx_rp_gaid", f70950a);
                    }
                    try {
                        threadPoolExecutor.shutdown();
                    } catch (Throwable unused) {
                    }
                    return str;
                } catch (Throwable unused2) {
                    threadPoolExecutor.shutdown();
                }
            } catch (Throwable unused3) {
            }
            return "";
        }
    }

    /* JADX INFO: renamed from: n */
    public static String m78289n(Context context) {
        if (C19229g.m78213f().m78221a("language")) {
            return "";
        }
        if (context == null) {
            context = C19229g.m78213f().m78225d();
        }
        try {
            if (!C17796c.m76781a(C19229g.m78213f().m78225d()).m76782a()) {
                return "";
            }
            if (!TextUtils.isEmpty(f70984r)) {
                return f70984r;
            }
            String language = context.getResources().getConfiguration().locale.getLanguage();
            f70984r = language;
            return language;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: o */
    public static String m78291o(Context context) {
        if (C19229g.m78213f().m78221a("network_type")) {
            return "";
        }
        try {
            if (!C17796c.m76781a(C19229g.m78213f().m78225d()).m76782a()) {
                return "";
            }
            if (context == null) {
                return BiddingConst.ADN_ID.OTHER;
            }
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager == null) {
                    return BiddingConst.ADN_ID.OTHER;
                }
                char[] cArr = AbstractC19247k.f70998a;
                try {
                    if (context.getPackageManager().checkPermission(C12995g.f54641b, context.getPackageName()) == 0) {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo == null) {
                            return BiddingConst.ADN_ID.OTHER;
                        }
                        int i = 1;
                        if (activeNetworkInfo.getType() == 1) {
                            return "-2";
                        }
                        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                        if (telephonyManager == null) {
                            return "-3";
                        }
                        int networkType = telephonyManager.getNetworkType();
                        StringBuilder sb = new StringBuilder();
                        if (networkType != 20) {
                            switch (networkType) {
                                case 1:
                                case 2:
                                case 4:
                                case 7:
                                case 11:
                                    break;
                                case 3:
                                case 5:
                                case 6:
                                case 8:
                                case 9:
                                case 10:
                                case 12:
                                case 14:
                                case 15:
                                    i = 3;
                                    break;
                                case 13:
                                    i = 13;
                                    break;
                                default:
                                    i = -1;
                                    break;
                            }
                        } else {
                            i = 16;
                        }
                        sb.append(i);
                        sb.append("");
                        return sb.toString();
                    }
                } catch (Throwable unused) {
                }
                return "-3";
            } catch (Throwable unused2) {
                return BiddingConst.ADN_ID.OTHER;
            }
        } catch (Exception unused3) {
            return "";
        }
    }

    /* JADX INFO: renamed from: p */
    public static String m78293p(Context context) {
        if (C19229g.m78213f().m78221a("package_name")) {
            return "";
        }
        if (context == null) {
            context = C19229g.m78213f().m78225d();
        }
        try {
            if (!TextUtils.isEmpty(f70978o)) {
                return f70978o;
            }
            String str = m78272f(context).packageName;
            f70978o = str;
            return str;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: q */
    public static String m78294q() {
        try {
            if (!C17796c.m76781a(C19229g.m78213f().m78225d()).m76782a()) {
                return "";
            }
            if (f70950a == null) {
                synchronized (f70969j0) {
                    try {
                        if (f70950a == null) {
                            f70950a = AbstractC19261y.m78366b(C19229g.m78213f().m78225d(), "sdm_adx_rp_sdk", "sdm_adx_rp_gaid");
                        }
                    } finally {
                    }
                }
            }
            return f70950a;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: r */
    public static String m78297r(Context context) {
        if (C19229g.m78213f().m78221a("screen")) {
            return "";
        }
        if (context == null) {
            context = C19229g.m78213f().m78225d();
        }
        try {
            if (!C17796c.m76781a(C19229g.m78213f().m78225d()).m76782a()) {
                return "";
            }
            return m78280j(context) + AtomString.ATOM__star_ + m78278i(context);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: s */
    public static String m78299s(Context context) {
        if (C19229g.m78213f().m78221a("it_src")) {
            return "";
        }
        if (context == null) {
            context = C19229g.m78213f().m78225d();
        }
        try {
            if (!TextUtils.isEmpty(f70952b)) {
                return f70952b;
            }
            String installerPackageName = context.getPackageManager().getInstallerPackageName(m78293p(context));
            f70952b = installerPackageName;
            return installerPackageName;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m78301t() {
        if (C19229g.m78213f().m78221a("model")) {
            return "";
        }
        try {
            return !C17796c.m76781a(C19229g.m78213f().m78225d()).m76782a() ? "" : Build.MODEL;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: u */
    public static String m78303u(Context context) {
        if (C19229g.m78213f().m78221a("app_vc")) {
            return "";
        }
        if (context == null) {
            context = C19229g.m78213f().m78225d();
        }
        if (f70982q != 0) {
            return AbstractC19212g.m78189a(new StringBuilder(), f70982q, "");
        }
        try {
            f70982q = m78272f(context).versionCode;
            return f70982q + "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: v */
    public static String m78304v() {
        if (C19229g.m78213f().m78221a("brand")) {
            return "";
        }
        try {
            return !C17796c.m76781a(C19229g.m78213f().m78225d()).m76782a() ? "" : Build.BRAND;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m78307w(Context context) {
        synchronized (f70967i0) {
            try {
                if (TextUtils.isEmpty(C19229g.m78213f().m78229i())) {
                    DeviceInfoEntity deviceInfoEntity = f70957d0;
                    if (deviceInfoEntity != null) {
                        String upId = deviceInfoEntity.getUpId();
                        if (!TextUtils.isEmpty(upId)) {
                            C19229g c19229gM78213f = C19229g.m78213f();
                            AbstractC19261y.m78365a(c19229gM78213f.f70868c, "sdm_adx_rp_sdk", C4570t.a.f11851w, upId);
                            c19229gM78213f.f70888w = upId;
                            return;
                        }
                    }
                    C17795b c17795bM78226e = C19229g.m78213f().m78226e();
                    String uniqueId = c17795bM78226e != null ? c17795bM78226e.getUniqueId(context) : "";
                    if (TextUtils.isEmpty(uniqueId)) {
                        uniqueId = m78287m(context);
                    }
                    if (TextUtils.isEmpty(uniqueId) || Pattern.matches("^[0-]+$", uniqueId)) {
                        uniqueId = m78259a();
                    }
                    if (TextUtils.isEmpty(uniqueId)) {
                        uniqueId = m78260a(context);
                    }
                    if (TextUtils.isEmpty(uniqueId)) {
                        uniqueId = UUID.randomUUID().toString();
                    }
                    C19229g c19229gM78213f2 = C19229g.m78213f();
                    String strM78314b = AbstractC19245i.m78314b(uniqueId);
                    AbstractC19261y.m78365a(c19229gM78213f2.f70868c, "sdm_adx_rp_sdk", C4570t.a.f11851w, strM78314b);
                    c19229gM78213f2.f70888w = strM78314b;
                    C19229g.m78213f().m78229i();
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    C18240c c18240c = new C18240c(null, null);
                    c18240c.f67763a = "3000004";
                    c18240c.f67765c = "";
                    c18240c.f67774l = "3";
                    c18240c.f67775m = "";
                    c18240c.f67776n = strValueOf;
                    AbstractC19029h.m77931a(c18240c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public static String m78309x() {
        if (!TextUtils.isEmpty(f70956d)) {
            return f70956d;
        }
        String str = C19229g.m78213f().f70875j;
        if (!TextUtils.isEmpty(str)) {
            f70956d = str;
            return str;
        }
        String str2 = C19229g.m78213f().f70875j;
        if (TextUtils.isEmpty(str2)) {
            try {
                Class.forName("com.unity3d.player.UnityPlayer");
                str2 = "2";
            } catch (Throwable unused) {
                str2 = "1";
            }
            try {
                Class.forName("org.cocos2dx.lib.Cocos2dxActivity");
                Class.forName("org.cocos2dx.lib.Cocos2dxJavascriptJavaBridge");
                str2 = "4";
            } catch (Throwable unused2) {
            }
            try {
                Class.forName("com.facebook.react.ReactActivity");
                str2 = "5";
            } catch (Throwable unused3) {
            }
            try {
                Class.forName("io.flutter.embedding.android.FlutterActivity");
                str2 = "6";
            } catch (Throwable unused4) {
            }
        }
        f70956d = str2;
        return str2;
    }

    /* JADX INFO: renamed from: y */
    public static int m78310y(Context context) {
        if (C19229g.m78213f().m78221a("orient")) {
            return 0;
        }
        if (context == null) {
            context = C19229g.m78213f().m78225d();
        }
        return context.getResources().getConfiguration().orientation == 2 ? 2 : 1;
    }

    /* JADX INFO: renamed from: z */
    public static C18019d m78312z() {
        int i;
        int i2;
        if (f70955c0 == null) {
            synchronized (f70991u0) {
                try {
                    if (f70955c0 == null) {
                        f70955c0 = new C18019d();
                    }
                } finally {
                }
            }
        }
        try {
            C18019d c18019d = f70955c0;
            Context contextM78225d = C19229g.m78213f().m78225d();
            if (f70926C == -1) {
                f70926C = AbstractC19247k.m78336b(contextM78225d, "com.tencent.mm") ? 1 : 0;
            }
            c18019d.f66617a = f70926C;
            C18019d c18019d2 = f70955c0;
            if (f70927D == -1) {
                try {
                    f70927D = 1;
                } catch (Throwable unused) {
                    f70927D = 0;
                }
            }
            c18019d2.f66618b = f70927D;
            C18019d c18019d3 = f70955c0;
            if (f70928E != -1) {
                i = f70928E;
            } else {
                f70928E = 0;
                try {
                    f70928E = ((Integer) com.tencent.p1478mm.opensdk.constants.Build.class.getField("SDK_INT").get(null)).intValue();
                } catch (Throwable unused2) {
                }
                i = f70928E;
            }
            c18019d3.f66619c = i;
            C18019d c18019d4 = f70955c0;
            String strM78253A = m78253A();
            if (f70929F != -1) {
                i2 = f70929F;
            } else {
                f70929F = 0;
                try {
                    f70929F = ((Integer) IWXAPI.class.getMethod("getWXAppSupportAPI", null).invoke(m78258a(strM78253A), null)).intValue();
                } catch (Throwable unused3) {
                }
                i2 = f70929F;
            }
            c18019d4.f66620d = i2;
        } catch (Throwable unused4) {
        }
        return f70955c0;
    }

    /* JADX INFO: renamed from: i */
    public static String m78279i() {
        if (m78257E()) {
            return "";
        }
        if (f70945V == null) {
            try {
                f70945V = Build.VERSION.INCREMENTAL;
            } catch (Throwable unused) {
                f70945V = "";
            }
        }
        String str = f70945V;
        if (str == null) {
            f70945V = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f70945V;
    }

    /* JADX INFO: renamed from: j */
    public static String m78281j() {
        if (m78257E()) {
            return "";
        }
        if (f70940Q == null) {
            try {
                f70940Q = Build.RADIO;
            } catch (Throwable unused) {
                f70940Q = "";
            }
        }
        String str = f70940Q;
        if (str == null) {
            f70940Q = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f70940Q;
    }

    /* JADX INFO: renamed from: l */
    public static String m78284l() {
        if (m78257E()) {
            return "";
        }
        if (TextUtils.isEmpty(f70938O)) {
            try {
                f70938O = Build.TAGS;
            } catch (Throwable unused) {
            }
        }
        String str = f70938O;
        if (str == null) {
            f70938O = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f70938O;
    }

    /* JADX INFO: renamed from: y */
    public static String m78311y() {
        if (C19229g.m78213f().m78221a("timezone")) {
            return "";
        }
        try {
            if (!C17796c.m76781a(C19229g.m78213f().m78225d()).m76782a()) {
                return "";
            }
            try {
                if (TextUtils.isEmpty(f70986s)) {
                    String displayName = TimeZone.getDefault().getDisplayName(false, 0, Locale.ENGLISH);
                    f70986s = displayName;
                    return displayName;
                }
            } catch (Throwable unused) {
            }
            return f70986s;
        } catch (Exception unused2) {
            return "";
        }
    }

    /* JADX INFO: renamed from: v */
    public static String m78305v(Context context) {
        if (C19229g.m78213f().m78221a("app_vn")) {
            return "";
        }
        if (context == null) {
            context = C19229g.m78213f().m78225d();
        }
        try {
            if (TextUtils.isEmpty(f70980p)) {
                String str = m78272f(context).versionName;
                f70980p = str;
                return str;
            }
            return f70980p;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m78261a(DeviceInfoEntity deviceInfoEntity, AppInfoEntity appInfoEntity) {
        DeviceInfoEntity deviceInfoEntity2 = f70957d0;
        AppInfoEntity appInfoEntity2 = f70959e0;
        if (deviceInfoEntity2 == null) {
            f70957d0 = deviceInfoEntity;
        } else if (deviceInfoEntity != null) {
            String userAgent = deviceInfoEntity.getUserAgent();
            if (!TextUtils.isEmpty(userAgent)) {
                deviceInfoEntity2.setUserAgent(userAgent);
            }
            String oaid = deviceInfoEntity.getOaid();
            if (!TextUtils.isEmpty(oaid)) {
                deviceInfoEntity2.setOaid(oaid);
            }
            String ssid = deviceInfoEntity.getSsid();
            if (!TextUtils.isEmpty(ssid)) {
                deviceInfoEntity2.setSsid(ssid);
            }
            String imei = deviceInfoEntity.getImei();
            if (!TextUtils.isEmpty(imei)) {
                deviceInfoEntity2.setImei(imei);
            }
            String imsi = deviceInfoEntity.getImsi();
            if (!TextUtils.isEmpty(imsi)) {
                deviceInfoEntity2.setImsi(imsi);
            }
            String mac = deviceInfoEntity.getMac();
            if (!TextUtils.isEmpty(mac)) {
                deviceInfoEntity2.setMac(mac);
            }
        }
        if (appInfoEntity2 == null) {
            f70959e0 = appInfoEntity;
        } else if (appInfoEntity != null) {
            appInfoEntity2.setMediationPlatform(appInfoEntity.getMediationPlatform());
            appInfoEntity2.setMediationVersion(appInfoEntity.getMediationVersion());
            appInfoEntity2.setMediationAppId(appInfoEntity.getMediationAppId());
            appInfoEntity2.setMediationAppKey(appInfoEntity.getMediationAppKey());
        }
    }

    /* JADX INFO: renamed from: k */
    public static String m78282k() {
        if (m78257E()) {
            return "";
        }
        if (f70946W == null) {
            try {
                f70946W = Build.SERIAL;
            } catch (Throwable unused) {
                f70946W = "";
            }
        }
        String str = f70946W;
        if (str == null) {
            f70946W = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f70946W;
    }

    /* JADX INFO: renamed from: t */
    public static int m78300t(Context context) {
        if (C19229g.m78213f().m78221a("u_a")) {
            return -1;
        }
        if (f70925B != -1) {
            return f70925B;
        }
        if (Settings.Global.getInt(context.getContentResolver(), "adb_enabled", 0) == 1) {
            f70924A = 2;
        } else {
            f70924A = 1;
        }
        return f70924A;
    }

    /* JADX INFO: renamed from: c */
    public static String m78267c(Context context) {
        Signature[] signatureArr;
        Signature signature;
        if (C19229g.m78213f().m78221a(C4902f.f15209bf)) {
            return "";
        }
        if (!TextUtils.isEmpty(f70930G)) {
            return f70930G;
        }
        try {
            PackageInfo packageInfoM78268d = m78268d(context);
            if (packageInfoM78268d != null && (signatureArr = packageInfoM78268d.signatures) != null && signatureArr.length > 0 && (signature = signatureArr[0]) != null) {
                byte[] bArrDigest = MessageDigest.getInstance(AbstractC19240d.m78247a("U0hBMQ==")).digest(signature.toByteArray());
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3).toUpperCase());
                    sb.append(SymbolExpUtil.SYMBOL_COLON);
                }
                f70930G = sb.substring(0, sb.length() - 1);
                return f70930G;
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    /* JADX INFO: renamed from: d */
    public static PackageInfo m78268d(Context context) {
        PackageInfo packageInfo;
        if (f70951a0 == null) {
            synchronized (f70981p0) {
                try {
                    if (f70951a0 == null) {
                        try {
                            f70951a0 = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
                        } catch (Throwable unused) {
                            if (f70951a0 == null) {
                                packageInfo = new PackageInfo();
                                f70951a0 = packageInfo;
                            }
                        }
                        if (f70951a0 == null) {
                            packageInfo = new PackageInfo();
                            f70951a0 = packageInfo;
                        }
                    }
                } finally {
                }
            }
        }
        return f70951a0;
    }

    /* JADX INFO: renamed from: e */
    public static double m78270e(Context context) {
        if (m78265b("battery")) {
            return 0.0d;
        }
        if (f70996z != 0.0d) {
            return f70996z;
        }
        if (f70953b0 == null) {
            f70953b0 = (BatteryManager) context.getSystemService("batterymanager");
        }
        BatteryManager batteryManager = f70953b0;
        if (batteryManager != null) {
            f70996z = ((double) batteryManager.getIntProperty(4)) / 100.0d;
            return f70996z;
        }
        return f70996z;
    }

    /* JADX INFO: renamed from: f */
    public static PackageInfo m78272f(Context context) {
        PackageInfo packageInfo;
        if (f70966i == null) {
            synchronized (f70975m0) {
                try {
                    if (f70966i == null) {
                        try {
                            f70966i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                        } catch (Throwable unused) {
                            if (f70966i == null) {
                                packageInfo = new PackageInfo();
                                f70966i = packageInfo;
                            }
                        }
                        if (f70966i == null) {
                            packageInfo = new PackageInfo();
                            f70966i = packageInfo;
                        }
                    }
                } finally {
                }
            }
        }
        return f70966i;
    }

    /* JADX INFO: renamed from: h */
    public static int m78276h(Context context) {
        if (C19229g.m78213f().m78221a("d_s")) {
            return -1;
        }
        if (f70995y != -1) {
            return f70995y;
        }
        if (Settings.Secure.getInt(context.getContentResolver(), "development_settings_enabled", 0) != 0) {
            f70995y = 2;
        } else {
            f70995y = 1;
        }
        return f70995y;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00cc  */
    /* JADX INFO: renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m78296r() {
        try {
        } catch (Throwable unused) {
            if (f70993w == null) {
            }
        }
        if (C19229g.m78213f().m78221a("ip_v4")) {
            if (f70993w == null) {
                f70993w = "";
            }
            return "";
        }
        if (f70993w != null) {
            String str = f70993w;
            if (f70993w == null) {
                f70993w = "";
            }
            return str;
        }
        if (!AbstractC19230h.f70896e && !C19229g.m78213f().f70877l) {
            String str2 = f70993w;
            if (f70993w == null) {
                f70993w = "";
            }
            return str2;
        }
        synchronized (f70977n0) {
            if (f70993w != null) {
                String str3 = f70993w;
                if (f70993w == null) {
                    f70993w = "";
                }
                return str3;
            }
            DeviceInfoEntity deviceInfoEntity = f70957d0;
            if (deviceInfoEntity != null) {
                f70993w = deviceInfoEntity.getIpV4();
            }
            if (!TextUtils.isEmpty(f70993w)) {
                String str4 = f70993w;
                if (f70993w == null) {
                    f70993w = "";
                }
                return str4;
            }
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                for (InetAddress inetAddress : Collections.list(((NetworkInterface) it.next()).getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress() && (inetAddress instanceof Inet4Address)) {
                        String hostAddress = inetAddress.getHostAddress();
                        if (!TextUtils.isEmpty(hostAddress)) {
                            f70993w = hostAddress;
                        }
                    }
                }
            }
            if (f70993w == null) {
                f70993w = "";
            }
            if (f70993w == null) {
                f70993w = "";
            }
        }
        return f70993w;
    }

    /* JADX INFO: renamed from: n */
    public static String m78288n() {
        if (m78257E()) {
            return "";
        }
        if (f70939P == null) {
            try {
                f70939P = Build.USER;
            } catch (Throwable unused) {
                f70939P = "";
            }
        }
        String str = f70939P;
        if (str == null) {
            f70939P = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f70939P;
    }

    /* JADX INFO: renamed from: p */
    public static String m78292p() {
        if (C19229g.m78213f().m78221a("ua") || !C17796c.m76781a(C19229g.m78213f().m78225d()).m76782a()) {
            return "";
        }
        synchronized (f70965h0) {
            try {
                String strM78256D = m78256D();
                if (!TextUtils.isEmpty(strM78256D)) {
                    return strM78256D;
                }
                String str = Build.VERSION.RELEASE;
                String strM78301t = m78301t();
                String str2 = Build.ID;
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strM78301t) && !TextUtils.isEmpty(str2)) {
                    return "Mozilla/5.0 (Linux; Android " + str + "; " + strM78301t + " Build/" + str2 + ") AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19";
                }
                return "";
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00cc  */
    /* JADX INFO: renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m78298s() {
        try {
        } catch (Throwable unused) {
            if (f70994x == null) {
            }
        }
        if (C19229g.m78213f().m78221a("ip_v6")) {
            if (f70994x == null) {
                f70994x = "";
            }
            return "";
        }
        if (f70994x != null) {
            String str = f70994x;
            if (f70994x == null) {
                f70994x = "";
            }
            return str;
        }
        if (!AbstractC19230h.f70896e && !C19229g.m78213f().f70877l) {
            String str2 = f70994x;
            if (f70994x == null) {
                f70994x = "";
            }
            return str2;
        }
        synchronized (f70979o0) {
            if (f70994x != null) {
                String str3 = f70994x;
                if (f70994x == null) {
                    f70994x = "";
                }
                return str3;
            }
            DeviceInfoEntity deviceInfoEntity = f70957d0;
            if (deviceInfoEntity != null) {
                f70994x = deviceInfoEntity.getIpV6();
            }
            if (!TextUtils.isEmpty(f70994x)) {
                String str4 = f70994x;
                if (f70994x == null) {
                    f70994x = "";
                }
                return str4;
            }
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                for (InetAddress inetAddress : Collections.list(((NetworkInterface) it.next()).getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress() && (inetAddress instanceof Inet6Address)) {
                        String hostAddress = inetAddress.getHostAddress();
                        if (!TextUtils.isEmpty(hostAddress)) {
                            f70994x = hostAddress;
                        }
                    }
                }
            }
            if (f70994x == null) {
                f70994x = "";
            }
            if (f70994x == null) {
                f70994x = "";
            }
        }
        return f70994x;
    }

    /* JADX INFO: renamed from: q */
    public static String m78295q(Context context) {
        if (TextUtils.isEmpty(f70954c)) {
            WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            f70954c = String.valueOf(displayMetrics.density);
        }
        return f70954c;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m78265b(String str) {
        return C19229g.m78213f().m78221a(str) || !C17796c.m76781a(C19229g.m78213f().m78225d()).m76782a();
    }

    /* JADX INFO: renamed from: b */
    public static String m78264b(Context context) {
        Signature[] signatureArr;
        Signature signature;
        if (C19229g.m78213f().m78221a(C4902f.f15210bg)) {
            return "";
        }
        if (!TextUtils.isEmpty(f70931H)) {
            return f70931H;
        }
        try {
            PackageInfo packageInfoM78268d = m78268d(context);
            if (packageInfoM78268d != null && (signatureArr = packageInfoM78268d.signatures) != null && signatureArr.length > 0 && (signature = signatureArr[0]) != null) {
                byte[] bArrDigest = MessageDigest.getInstance(AbstractC19240d.m78247a("TUQ1")).digest(signature.toByteArray());
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3).toUpperCase());
                    sb.append(SymbolExpUtil.SYMBOL_COLON);
                }
                f70931H = sb.substring(0, sb.length() - 1);
                return f70931H;
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    /* JADX INFO: renamed from: g */
    public static String m78274g() {
        if (m78257E()) {
            return "";
        }
        if (f70942S == null) {
            try {
                f70942S = Build.HARDWARE;
            } catch (Throwable unused) {
                f70942S = "";
            }
        }
        String str = f70942S;
        if (str == null) {
            f70942S = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f70942S;
    }

    /* JADX INFO: renamed from: x */
    public static int m78308x(Context context) {
        try {
        } catch (Throwable unused) {
            f70925B = -1;
        }
        if (!m78265b("s_c")) {
            if (!(!(C19111d.m78055c().m78058a().f70644O == 1))) {
                if (f70925B != -999) {
                    return f70925B;
                }
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    if (telephonyManager.getSimState() == 5) {
                        f70925B = 2;
                    } else if (telephonyManager.getSimState() == 1) {
                        f70925B = 1;
                    } else {
                        f70925B = -1;
                    }
                } else {
                    f70925B = -1;
                }
                return f70925B;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: o */
    public static String m78290o() {
        if (m78265b("cpu")) {
            return "";
        }
        if (f70932I == null) {
            synchronized (f70983q0) {
                try {
                    if (f70932I == null) {
                        f70932I = AbstractC19252p.m78348a();
                    }
                } finally {
                }
            }
        }
        return f70932I;
    }

    /* JADX INFO: renamed from: a */
    public static String m78260a(Context context) {
        if (C19229g.m78213f().m78221a("android_id") || !C17796c.m76781a(C19229g.m78213f().m78225d()).m76782a()) {
            return "";
        }
        if (f70968j != null) {
            return f70968j;
        }
        C17795b c17795bM78226e = C19229g.m78213f().m78226e();
        if (c17795bM78226e != null) {
            if (context == null) {
                context = C19229g.m78213f().m78225d();
            }
            synchronized (f70963g0) {
                try {
                    if (f70968j != null) {
                        return f70968j;
                    }
                    f70968j = AbstractC19261y.m78366b(context, "sdm_adx_rp_sdk", "sdm_adx_rp_aid");
                    if (TextUtils.isEmpty(f70968j)) {
                        DeviceInfoEntity deviceInfoEntity = f70957d0;
                        if (deviceInfoEntity != null) {
                            String androidId = deviceInfoEntity.getAndroidId();
                            if (!TextUtils.isEmpty(androidId)) {
                                f70968j = androidId;
                            }
                        }
                        if (TextUtils.isEmpty(f70968j)) {
                            f70968j = c17795bM78226e.getAid(context);
                        }
                        if (!TextUtils.isEmpty(f70968j)) {
                            AbstractC19261y.m78365a(context, "sdm_adx_rp_sdk", "sdm_adx_rp_aid", f70968j);
                        }
                    }
                    if (f70968j == null) {
                        f70968j = "";
                    }
                } finally {
                }
            }
        }
        return f70968j;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003f  */
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m78306w() {
        String str;
        boolean z;
        String str2;
        if (m78265b("isroot")) {
            return "";
        }
        if (f70933J == null) {
            synchronized (f70985r0) {
                try {
                    if (f70933J == null) {
                        try {
                            String[] strArr = AbstractC19252p.f71021a;
                            z = false;
                            int i = 0;
                            while (true) {
                                if (i >= 18) {
                                    break;
                                }
                                if (new File(strArr[i]).exists()) {
                                    z = true;
                                    break;
                                }
                                i++;
                            }
                            str2 = Build.TAGS;
                        } catch (Throwable unused) {
                            str = "";
                        }
                        if (str2 != null) {
                            if (!str2.contains("test-keys")) {
                                str = z ? "1" : "2";
                                f70933J = str;
                            }
                        }
                    }
                } finally {
                }
            }
        }
        return f70933J;
    }

    /* JADX INFO: renamed from: m */
    public static String m78286m() {
        if (m78257E()) {
            return "";
        }
        if (f70937N == null) {
            try {
                f70937N = Build.TYPE;
            } catch (Throwable unused) {
            }
        }
        String str = f70937N;
        if (str == null) {
            f70937N = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f70937N;
    }

    /* JADX INFO: renamed from: a */
    public static Object m78258a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return WXAPIFactory.class.getMethod("createWXAPI", Context.class, String.class).invoke(null, C19229g.m78213f().m78225d(), str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m78259a() {
        if (C19229g.m78213f().m78221a("amazon_id") || !C17796c.m76781a(C19229g.m78213f().m78225d()).m76782a()) {
            return "";
        }
        if (f70958e == null) {
            synchronized (f70971k0) {
                try {
                    if (f70958e == null) {
                        f70958e = AbstractC19261y.m78366b(C19229g.m78213f().m78225d(), "sdm_adx_rp_sdk", "sdm_adx_rp_amazon_id");
                        if (TextUtils.isEmpty(f70958e)) {
                            try {
                                f70958e = Settings.Secure.getString(C19229g.m78213f().m78225d().getContentResolver(), "advertising_id");
                                if (!TextUtils.isEmpty(f70958e)) {
                                    AbstractC19261y.m78365a(C19229g.m78213f().m78225d(), "sdm_adx_rp_sdk", "sdm_adx_rp_amazon_id", f70958e);
                                } else {
                                    f70958e = "";
                                }
                            } catch (Throwable unused) {
                                if (f70958e == null) {
                                }
                            }
                            if (f70958e == null) {
                                f70958e = "";
                            }
                        }
                    }
                } finally {
                }
            }
        }
        return f70958e;
    }

    /* JADX INFO: renamed from: u */
    public static String m78302u() {
        if (C19229g.m78213f().m78221a("os_vc")) {
            return "";
        }
        try {
            if (!C17796c.m76781a(C19229g.m78213f().m78225d()).m76782a()) {
                return "";
            }
            if (TextUtils.isEmpty(f70976n)) {
                f70976n = Build.VERSION.SDK_INT + "";
            }
            return f70976n;
        } catch (Exception unused) {
            return "";
        }
    }
}
