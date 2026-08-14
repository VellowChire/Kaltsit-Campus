package com.anythink.core.common.p202v;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.common.p116c.C4545b;
import com.anythink.core.common.p116c.C4549f;
import com.anythink.core.common.p117d.C4555e;
import com.anythink.core.common.p117d.C4568r;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p117d.C4571u;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.kuaishou.weapon.p887p0.C12995g;
import com.taobao.android.weex_framework.util.AtomString;
import com.tencent.p1478mm.opensdk.openapi.IWXAPI;
import com.tencent.p1478mm.opensdk.openapi.WXAPIFactory;
import java.lang.reflect.Method;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.security.MessageDigest;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.anythink.core.common.v.l */
/* JADX INFO: loaded from: classes2.dex */
public class C5198l {

    /* JADX INFO: renamed from: K */
    private static volatile String f17693K = null;

    /* JADX INFO: renamed from: L */
    private static volatile String f17694L = null;

    /* JADX INFO: renamed from: M */
    private static volatile String f17695M = null;

    /* JADX INFO: renamed from: N */
    private static volatile String f17696N = null;

    /* JADX INFO: renamed from: O */
    private static volatile String f17697O = null;

    /* JADX INFO: renamed from: P */
    private static volatile String f17698P = null;

    /* JADX INFO: renamed from: Q */
    private static volatile String f17699Q = null;

    /* JADX INFO: renamed from: R */
    private static String f17700R = null;

    /* JADX INFO: renamed from: S */
    private static String f17701S = null;

    /* JADX INFO: renamed from: T */
    private static String f17702T = null;

    /* JADX INFO: renamed from: U */
    private static String f17703U = null;

    /* JADX INFO: renamed from: V */
    private static String f17704V = null;

    /* JADX INFO: renamed from: W */
    private static String f17705W = null;

    /* JADX INFO: renamed from: X */
    private static String f17706X = null;

    /* JADX INFO: renamed from: Y */
    private static String f17707Y = null;

    /* JADX INFO: renamed from: Z */
    private static String f17708Z = null;

    /* JADX INFO: renamed from: a */
    public static String f17709a = null;

    /* JADX INFO: renamed from: aa */
    private static String f17710aa = null;

    /* JADX INFO: renamed from: ab */
    private static String f17711ab = null;

    /* JADX INFO: renamed from: ac */
    private static String f17712ac = null;

    /* JADX INFO: renamed from: ad */
    private static String f17713ad = null;

    /* JADX INFO: renamed from: ae */
    private static volatile PackageInfo f17714ae = null;

    /* JADX INFO: renamed from: af */
    private static BatteryManager f17715af = null;

    /* JADX INFO: renamed from: b */
    public static String f17734b = null;

    /* JADX INFO: renamed from: d */
    public static final String f17736d = "unknown";

    /* JADX INFO: renamed from: e */
    static String f17737e = null;

    /* JADX INFO: renamed from: f */
    private static final String f17738f = "l";

    /* JADX INFO: renamed from: h */
    private static volatile String f17740h;

    /* JADX INFO: renamed from: j */
    private static volatile String f17742j;

    /* JADX INFO: renamed from: k */
    private static int f17743k;

    /* JADX INFO: renamed from: l */
    private static volatile boolean f17744l;

    /* JADX INFO: renamed from: m */
    private static String f17745m;

    /* JADX INFO: renamed from: n */
    private static volatile PackageInfo f17746n;

    /* JADX INFO: renamed from: o */
    private static volatile String f17747o;

    /* JADX INFO: renamed from: g */
    private static final JSONObject f17739g = new JSONObject();

    /* JADX INFO: renamed from: i */
    private static String f17741i = null;

    /* JADX INFO: renamed from: c */
    public static volatile String f17735c = "";

    /* JADX INFO: renamed from: p */
    private static volatile String f17748p = null;

    /* JADX INFO: renamed from: q */
    private static String f17749q = "";

    /* JADX INFO: renamed from: r */
    private static String f17750r = "";

    /* JADX INFO: renamed from: s */
    private static String f17751s = "";

    /* JADX INFO: renamed from: t */
    private static String f17752t = "";

    /* JADX INFO: renamed from: u */
    private static int f17753u = 0;

    /* JADX INFO: renamed from: v */
    private static String f17754v = "";

    /* JADX INFO: renamed from: w */
    private static String f17755w = "";

    /* JADX INFO: renamed from: x */
    private static String f17756x = null;

    /* JADX INFO: renamed from: y */
    private static String f17757y = "";

    /* JADX INFO: renamed from: z */
    private static String f17758z = "";

    /* JADX INFO: renamed from: A */
    private static volatile String f17683A = null;

    /* JADX INFO: renamed from: B */
    private static volatile String f17684B = null;

    /* JADX INFO: renamed from: C */
    private static volatile int f17685C = -1;

    /* JADX INFO: renamed from: D */
    private static volatile double f17686D = 0.0d;

    /* JADX INFO: renamed from: E */
    private static volatile int f17687E = -1;

    /* JADX INFO: renamed from: F */
    private static volatile int f17688F = -999;

    /* JADX INFO: renamed from: G */
    private static volatile int f17689G = -1;

    /* JADX INFO: renamed from: H */
    private static volatile int f17690H = -1;

    /* JADX INFO: renamed from: I */
    private static volatile int f17691I = -1;

    /* JADX INFO: renamed from: J */
    private static volatile int f17692J = -1;

    /* JADX INFO: renamed from: ag */
    private static volatile String f17716ag = null;

    /* JADX INFO: renamed from: ah */
    private static final Object f17717ah = new Object();

    /* JADX INFO: renamed from: ai */
    private static final Object f17718ai = new Object();

    /* JADX INFO: renamed from: aj */
    private static final Object f17719aj = new Object();

    /* JADX INFO: renamed from: ak */
    private static final Object f17720ak = new Object();

    /* JADX INFO: renamed from: al */
    private static final Object f17721al = new Object();

    /* JADX INFO: renamed from: am */
    private static final Object f17722am = new Object();

    /* JADX INFO: renamed from: an */
    private static final Object f17723an = new Object();

    /* JADX INFO: renamed from: ao */
    private static final Object f17724ao = new Object();

    /* JADX INFO: renamed from: ap */
    private static final Object f17725ap = new Object();

    /* JADX INFO: renamed from: aq */
    private static final Object f17726aq = new Object();

    /* JADX INFO: renamed from: ar */
    private static final Object f17727ar = new Object();

    /* JADX INFO: renamed from: as */
    private static final Object f17728as = new Object();

    /* JADX INFO: renamed from: at */
    private static final Object f17729at = new Object();

    /* JADX INFO: renamed from: au */
    private static final Object f17730au = new Object();

    /* JADX INFO: renamed from: av */
    private static final Object f17731av = new Object();

    /* JADX INFO: renamed from: aw */
    private static final Object f17732aw = new Object();

    /* JADX INFO: renamed from: ax */
    private static final Object f17733ax = new Object();

    /* JADX INFO: renamed from: M */
    public static /* synthetic */ void m14504M() {
    }

    /* JADX INFO: renamed from: Q */
    private static void m14508Q() {
    }

    /* JADX INFO: renamed from: S */
    private static void m14510S() {
    }

    /* JADX INFO: renamed from: T */
    private static void m14511T() {
    }

    /* JADX INFO: renamed from: a */
    private static int m14512a(int i) {
        if (i == 20) {
            return 16;
        }
        switch (i) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return 1;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return 3;
            case 13:
                return 13;
            default:
                return -1;
        }
    }

    private C5198l() {
    }

    /* JADX INFO: renamed from: a */
    public static void m14517a(Context context) {
        try {
            m14526d();
            m14546j(context);
            m14539h(context);
            m14537g(context);
            m14533f(context);
            m14514a();
            m14519b();
            m14527d(context);
            m14559p(context);
            m14531e(context);
            m14523c();
            C4569s.m8182b();
            C4545b.m8025a().m8046a(context, C5201o.a.f17775a, new AnonymousClass1());
            m14576y(context);
            m14578z(context);
            m14482A(context);
            m14484B(context);
            try {
                String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
                if (C5202p.m14667b(simOperator) && simOperator.length() > 3) {
                    f17757y = simOperator.substring(0, 3);
                    f17758z = simOperator.substring(3, simOperator.length());
                }
            } catch (Throwable unused) {
            }
            m14562r();
            m14564s();
            m14567t(context);
            m14569u(context);
            m14566t();
            m14568u();
            m14570v();
            m14572w();
            m14575x();
            m14577y();
            m14579z();
            m14483A();
            m14485B();
            m14486C();
            m14488D();
            m14491E();
            m14493F();
            m14495G();
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m14520b(Context context) {
        if (C4569s.m8182b().m8303c("mcc")) {
            return "";
        }
        if (context == null) {
            C4569s.m8182b().m8317g();
        }
        try {
            return !C4571u.m8354a(C4569s.m8182b().m8317g()).m8362b() ? "" : f17757y;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m14524c(Context context) {
        if (C4569s.m8182b().m8303c("mnc")) {
            return "";
        }
        if (context == null) {
            C4569s.m8182b().m8317g();
        }
        try {
            return !C4571u.m8354a(C4569s.m8182b().m8317g()).m8362b() ? "" : f17758z;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m14527d(Context context) {
        if (C4569s.m8182b().m8303c("android_id") || !C4571u.m8354a(C4569s.m8182b().m8317g()).m8362b()) {
            return "";
        }
        if (f17747o != null) {
            return f17747o;
        }
        C4568r c4568rM8298c = C4569s.m8182b().m8298c();
        if (c4568rM8298c != null) {
            if (context == null) {
                context = C4569s.m8182b().m8317g();
            }
            synchronized (f17719aj) {
                try {
                    if (f17747o != null) {
                        return f17747o;
                    }
                    String strM14317c = C5173ad.m14317c(context, C4570t.b.f11855a, C4570t.a.f11835g, "");
                    f17747o = strM14317c;
                    if (TextUtils.isEmpty(strM14317c)) {
                        f17747o = c4568rM8298c.getAid(context);
                        if (!TextUtils.isEmpty(f17747o)) {
                            C5173ad.m14315b(context, C4570t.b.f11855a, C4570t.a.f11835g, f17747o);
                        }
                    }
                    if (f17747o == null) {
                        f17747o = "";
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17747o;
    }

    /* JADX INFO: renamed from: C */
    private static String m14487C(Context context) {
        if (context == null) {
            return "";
        }
        try {
            String strM14527d = m14527d(context);
            if (TextUtils.isEmpty(strM14527d)) {
                return "";
            }
            if (TextUtils.isEmpty(f17737e)) {
                f17737e = C5200n.m14599b(strM14527d);
            }
        } catch (Throwable unused) {
        }
        return f17737e;
    }

    /* JADX INFO: renamed from: a */
    public static String m14514a() {
        if (C4569s.m8182b().m8303c("model")) {
            return "";
        }
        try {
            return !C4571u.m8354a(C4569s.m8182b().m8317g()).m8362b() ? "" : Build.MODEL;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m14519b() {
        if (C4569s.m8182b().m8303c("brand")) {
            return "";
        }
        try {
            return !C4571u.m8354a(C4569s.m8182b().m8317g()).m8362b() ? "" : Build.BRAND;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m14531e(Context context) {
        if (C4569s.m8182b().m8303c("language")) {
            return "";
        }
        if (context == null) {
            context = C4569s.m8182b().m8317g();
        }
        try {
            if (!C4571u.m8354a(C4569s.m8182b().m8317g()).m8362b()) {
                return "";
            }
            if (TextUtils.isEmpty(f17754v)) {
                String language = context.getResources().getConfiguration().locale.getLanguage();
                f17754v = language;
                return language;
            }
            return f17754v;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m14533f(Context context) {
        if (C4569s.m8182b().m8303c("orient")) {
            return 0;
        }
        if (context == null) {
            context = C4569s.m8182b().m8317g();
        }
        return context.getResources().getConfiguration().orientation == 2 ? 2 : 1;
    }

    /* JADX INFO: renamed from: D */
    private static boolean m14489D(Context context) {
        return m14533f(context) == 2;
    }

    /* JADX INFO: renamed from: g */
    public static String m14537g(Context context) {
        if (C4569s.m8182b().m8303c("app_vc")) {
            return "";
        }
        if (context == null) {
            context = C4569s.m8182b().m8317g();
        }
        if (f17753u == 0) {
            try {
                f17753u = m14574x(context).versionCode;
                StringBuilder sb = new StringBuilder();
                sb.append(f17753u);
                return sb.toString();
            } catch (Throwable unused) {
                return "";
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f17753u);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: h */
    public static String m14539h(Context context) {
        if (C4569s.m8182b().m8303c("app_vn")) {
            return "";
        }
        if (context == null) {
            context = C4569s.m8182b().m8317g();
        }
        try {
            if (TextUtils.isEmpty(f17752t)) {
                String str = m14574x(context).versionName;
                f17752t = str;
                return str;
            }
            return f17752t;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: E */
    private static int m14490E(Context context) {
        if (context == null) {
            context = C4569s.m8182b().m8317g();
        }
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* JADX INFO: renamed from: F */
    private static int m14492F(Context context) {
        if (context == null) {
            context = C4569s.m8182b().m8317g();
        }
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    /* JADX INFO: renamed from: i */
    public static String m14543i(Context context) {
        if (C4569s.m8182b().m8303c("screen")) {
            return "";
        }
        if (context == null) {
            context = C4569s.m8182b().m8317g();
        }
        try {
            if (!C4571u.m8354a(C4569s.m8182b().m8317g()).m8362b()) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            sb.append((context == null ? C4569s.m8182b().m8317g() : context).getResources().getDisplayMetrics().widthPixels);
            sb.append(AtomString.ATOM__star_);
            if (context == null) {
                context = C4569s.m8182b().m8317g();
            }
            sb.append(context.getResources().getDisplayMetrics().heightPixels);
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m14546j(Context context) {
        if (C4569s.m8182b().m8303c("package_name")) {
            return "";
        }
        if (context == null) {
            context = C4569s.m8182b().m8317g();
        }
        try {
            if (TextUtils.isEmpty(f17751s)) {
                String str = m14574x(context).packageName;
                f17751s = str;
                return str;
            }
            return f17751s;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: k */
    public static String m14549k(Context context) {
        if (C4569s.m8182b().m8303c("it_src")) {
            return "";
        }
        if (context == null) {
            context = C4569s.m8182b().m8317g();
        }
        try {
            String str = f17709a;
            if (str != null) {
                return str;
            }
            String installerPackageName = context.getPackageManager().getInstallerPackageName(m14546j(context));
            f17709a = installerPackageName;
            if (installerPackageName == null) {
                f17709a = "";
            }
            return f17709a;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: G */
    private static int m14494G(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context == null) {
            return -1;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || !C5202p.m14655a(C12995g.f54641b, context) || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return -1;
            }
            if (activeNetworkInfo.getType() == 1) {
                return -2;
            }
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return -1;
            }
            return telephonyManager.getNetworkType();
        } catch (Throwable unused) {
        }
        return -1;
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: l */
    public static String m14551l(Context context) {
        if (C4569s.m8182b().m8303c("network_type")) {
            return "";
        }
        try {
            if (!C4571u.m8354a(C4569s.m8182b().m8317g()).m8362b()) {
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
                if (C5202p.m14655a(C12995g.f54641b, context)) {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo == null) {
                        return BiddingConst.ADN_ID.OTHER;
                    }
                    int i = 1;
                    if (activeNetworkInfo.getType() == 1) {
                        return "-2";
                    }
                    try {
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
                        return sb.toString();
                    } catch (Throwable unused) {
                    }
                }
                return "-3";
            } catch (Throwable unused2) {
                return BiddingConst.ADN_ID.OTHER;
            }
        } catch (Exception unused3) {
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m14523c() {
        if (C4569s.m8182b().m8303c("timezone")) {
            return "";
        }
        try {
            if (!C4571u.m8354a(C4569s.m8182b().m8317g()).m8362b()) {
                return "";
            }
            try {
                if (TextUtils.isEmpty(f17755w)) {
                    String displayName = TimeZone.getDefault().getDisplayName(false, 0, Locale.ENGLISH);
                    f17755w = displayName;
                    return displayName;
                }
            } catch (Throwable unused) {
            }
            return f17755w;
        } catch (Exception unused2) {
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m14526d() {
        if (C4569s.m8182b().m8303c("os_vc")) {
            return "";
        }
        try {
            if (!C4571u.m8354a(C4569s.m8182b().m8317g()).m8362b()) {
                return "";
            }
            if (TextUtils.isEmpty(f17750r)) {
                f17750r = String.valueOf(Build.VERSION.SDK_INT);
            }
            return f17750r;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m14530e() {
        if (C4569s.m8182b().m8303c("os_vn")) {
            return "";
        }
        if (TextUtils.isEmpty(f17749q)) {
            f17749q = Build.VERSION.RELEASE;
        }
        return f17749q;
    }

    /* JADX INFO: renamed from: P */
    private static int m14507P() {
        return Build.VERSION.SDK_INT;
    }

    /* JADX INFO: renamed from: h */
    private static void m14541h(String str) {
        f17740h = str;
        C5173ad.m14315b(C4569s.m8182b().m8317g(), C4570t.b.f11855a, C4570t.a.f11832d, f17740h);
    }

    /* JADX INFO: renamed from: f */
    public static String m14534f() {
        try {
            if (!C4571u.m8354a(C4569s.m8182b().m8317g()).m8362b()) {
                return "";
            }
            if (f17740h == null) {
                synchronized (f17722am) {
                    try {
                        if (f17740h == null) {
                            f17740h = C5173ad.m14317c(C4569s.m8182b().m8317g(), C4570t.b.f11855a, C4570t.a.f11832d, "");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f17740h;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m14536g() {
        if (f17756x == null) {
            synchronized (f17718ai) {
                try {
                    if (f17756x == null) {
                        C4569s.m8182b();
                    }
                    if (f17756x == null) {
                        f17756x = "";
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17756x;
    }

    /* JADX INFO: renamed from: H */
    private static void m14497H(Context context) {
        C4569s.m8182b();
        C4545b.m8025a().m8046a(context, C5201o.a.f17775a, new AnonymousClass1());
    }

    /* JADX INFO: renamed from: com.anythink.core.common.v.l$1, reason: invalid class name */
    public class AnonymousClass1 implements C4549f.a {
        @Override // com.anythink.core.common.p116c.C4549f.a
        /* JADX INFO: renamed from: a */
        public final void mo8062a(PackageInfo packageInfo) {
            synchronized (C5198l.f17718ai) {
                if (packageInfo != null) {
                    try {
                        String unused = C5198l.f17756x = packageInfo.versionName;
                        String unused2 = C5198l.f17756x;
                        C5198l.m14504M();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static String m14553m(Context context) {
        if (TextUtils.isEmpty(f17734b)) {
            WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            f17734b = String.valueOf(displayMetrics.density);
        }
        return f17734b;
    }

    /* JADX INFO: renamed from: h */
    public static JSONObject m14540h() {
        try {
            return new JSONObject(f17741i);
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14516a(final int i, final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.v.l.2
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (C5198l.f17739g) {
                    if (C5198l.f17739g.has(String.valueOf(i))) {
                        return;
                    }
                    try {
                        C5198l.f17739g.put(String.valueOf(i), str);
                        String unused = C5198l.f17741i = C5198l.f17739g.toString();
                    } catch (Throwable unused2) {
                    }
                }
            }
        }, 13);
    }

    /* JADX INFO: renamed from: a */
    public static String m14515a(String str) {
        try {
            return f17739g.getString(str);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m14542i() {
        if (C4569s.m8182b().m8303c("ua") || !C4571u.m8354a(C4569s.m8182b().m8317g()).m8362b()) {
            return "";
        }
        synchronized (f17720ak) {
            try {
                String strM14545j = m14545j();
                if (!TextUtils.isEmpty(strM14545j)) {
                    return strM14545j;
                }
                String str = Build.VERSION.RELEASE;
                String strM14514a = m14514a();
                String str2 = Build.ID;
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strM14514a) && !TextUtils.isEmpty(str2)) {
                    return "Mozilla/5.0 (Linux; Android " + str + "; " + strM14514a + " Build/" + str2 + ") AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19";
                }
                return "";
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m14545j() {
        if (!TextUtils.isEmpty(f17748p)) {
            return f17748p;
        }
        synchronized (f17720ak) {
            try {
                if (!TextUtils.isEmpty(f17748p)) {
                    return f17748p;
                }
                if (f17748p == null) {
                    f17748p = C5173ad.m14317c(C4569s.m8182b().m8317g(), C4570t.b.f11855a, C4570t.a.f11846r, "");
                    if (!TextUtils.isEmpty(f17748p)) {
                        return f17748p;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static String m14548k() {
        if (f17716ag != null) {
            return f17716ag;
        }
        if (C4569s.m8182b().m8303c(C4902f.f15191bN)) {
            return "";
        }
        if (f17716ag == null) {
            synchronized (f17717ah) {
                if (f17716ag == null) {
                    try {
                        f17716ag = System.getProperty("http.agent");
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        if (f17716ag == null) {
            f17716ag = "";
        }
        return f17716ag;
    }

    /* JADX INFO: renamed from: n */
    public static void m14555n(Context context) {
        try {
            f17748p = WebSettings.getDefaultUserAgent(context);
            C5173ad.m14315b(context, C4570t.b.f11855a, C4570t.a.f11846r, f17748p);
            C5173ad.m14315b(context, C4570t.b.f11855a, C4570t.a.f11847s, Build.VERSION.RELEASE);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.v.l$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f17761a;

        public AnonymousClass3(Context context) {
            this.f17761a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            WebView webView = new WebView(this.f17761a);
            C5201o.m14613a(webView);
            String unused = C5198l.f17748p = webView.getSettings().getUserAgentString();
            String unused2 = C5198l.f17748p;
            C5198l.m14504M();
            C5173ad.m14315b(this.f17761a, C4570t.b.f11855a, C4570t.a.f11846r, C5198l.f17748p);
            C5173ad.m14315b(this.f17761a, C4570t.b.f11855a, C4570t.a.f11847s, Build.VERSION.RELEASE);
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m14557o(Context context) {
        synchronized (f17721al) {
            try {
                if (TextUtils.isEmpty(C4569s.m8182b().m8227D())) {
                    String strM14558p = "";
                    C4568r c4568rM8298c = C4569s.m8182b().m8298c();
                    if (c4568rM8298c != null) {
                        strM14558p = c4568rM8298c.getUniqueId(context);
                    }
                    if (TextUtils.isEmpty(strM14558p)) {
                        strM14558p = m14559p(context);
                    }
                    if (TextUtils.isEmpty(strM14558p) || Pattern.matches("^[0-]+$", strM14558p)) {
                        strM14558p = m14558p();
                    }
                    if (TextUtils.isEmpty(strM14558p)) {
                        strM14558p = m14527d(context);
                    }
                    if (TextUtils.isEmpty(strM14558p)) {
                        strM14558p = UUID.randomUUID().toString();
                    }
                    C4569s.m8182b().m8327l(C5200n.m14597a(strM14558p));
                    C4569s.m8182b().m8227D();
                    C5160f.m14157a("", "3", "", String.valueOf(System.currentTimeMillis()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public static String m14559p(final Context context) {
        if (context == null || C4569s.m8182b().m8303c("gaid")) {
            return "";
        }
        String strM14534f = m14534f();
        if (!TextUtils.isEmpty(strM14534f)) {
            return strM14534f;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return "";
        }
        synchronized (f17722am) {
            try {
                if (!TextUtils.isEmpty(f17740h)) {
                    return f17740h;
                }
                Callable<String> callable = new Callable<String>() { // from class: com.anythink.core.common.v.l.4
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // java.util.concurrent.Callable
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public String call() {
                        String strM8108a;
                        try {
                            try {
                                Class<?> cls = Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient");
                                Class<?> cls2 = Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient$Info");
                                Object objInvoke = cls.getMethod("getAdvertisingIdInfo", Context.class).invoke(null, context);
                                Method method = cls2.getMethod("getId", new Class[0]);
                                method.setAccessible(true);
                                strM8108a = (String) method.invoke(objInvoke, new Object[0]);
                            } catch (Throwable unused) {
                                strM8108a = "";
                            }
                        } catch (Throwable unused2) {
                            strM8108a = new C4555e().m8106a(context).m8108a();
                        }
                        C5198l.m14504M();
                        return strM8108a;
                    }
                };
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
                try {
                    String str = (String) threadPoolExecutor.submit(callable).get(2L, TimeUnit.SECONDS);
                    if (!TextUtils.isEmpty(str) && !Pattern.matches("^[0-]+$", str)) {
                        f17740h = str;
                        C5173ad.m14315b(C4569s.m8182b().m8317g(), C4570t.b.f11855a, C4570t.a.f11832d, f17740h);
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

    /* JADX INFO: renamed from: i */
    private static boolean m14544i(String str) {
        return Pattern.matches("^[0-]+$", str);
    }

    /* JADX INFO: renamed from: l */
    public static String m14550l() {
        if (!TextUtils.isEmpty(f17735c)) {
            return f17735c;
        }
        String strM8239Q = C4569s.m8182b().m8239Q();
        if (!TextUtils.isEmpty(strM8239Q)) {
            f17735c = strM8239Q;
        } else {
            synchronized (f17733ax) {
                String strM8239Q2 = C4569s.m8182b().m8239Q();
                if (TextUtils.isEmpty(strM8239Q2)) {
                    strM8239Q2 = "1";
                    try {
                        Class.forName("com.unity3d.player.UnityPlayer");
                        strM8239Q2 = "2";
                    } catch (Throwable unused) {
                    }
                    try {
                        Class.forName("org.cocos2dx.lib.Cocos2dxActivity");
                        Class.forName("org.cocos2dx.lib.Cocos2dxJavascriptJavaBridge");
                        strM8239Q2 = "4";
                    } catch (Throwable unused2) {
                    }
                    try {
                        Class.forName("com.facebook.react.ReactActivity");
                        strM8239Q2 = "5";
                    } catch (Throwable unused3) {
                    }
                    try {
                        Class.forName("io.flutter.embedding.android.FlutterActivity");
                        strM8239Q2 = "6";
                    } catch (Throwable unused4) {
                    }
                }
                f17735c = strM8239Q2;
            }
        }
        return f17735c;
    }

    /* JADX INFO: renamed from: q */
    public static int m14561q(Context context) {
        if (f17689G == -1) {
            f17689G = C5202p.m14653a(context, "com.tencent.mm") ? 1 : 0;
        }
        return f17689G;
    }

    /* JADX INFO: renamed from: m */
    public static int m14552m() {
        if (f17690H == -1) {
            try {
                f17690H = 1;
            } catch (Throwable unused) {
                f17690H = 0;
            }
        }
        return f17690H;
    }

    /* JADX INFO: renamed from: n */
    public static String m14554n() {
        Object obj;
        String strM8304d = C4569s.m8182b().m8304d();
        if (!TextUtils.isEmpty(strM8304d)) {
            return strM8304d;
        }
        try {
            Map<String, Object> mapM8329m = C4569s.m8182b().m8329m();
            if (mapM8329m != null && (obj = mapM8329m.get(ATAdConst.KEY.WECHAT_APPID)) != null) {
                return obj.toString();
            }
        } catch (Throwable unused) {
        }
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        if (c5263bM15374b != null) {
            return c5263bM15374b.m15222aP();
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static int m14556o() {
        if (f17691I != -1) {
            return f17691I;
        }
        f17691I = 0;
        try {
            f17691I = ((Integer) com.tencent.p1478mm.opensdk.constants.Build.class.getField("SDK_INT").get(null)).intValue();
        } catch (Throwable unused) {
        }
        return f17691I;
    }

    /* JADX INFO: renamed from: b */
    public static int m14518b(String str) {
        if (f17692J != -1) {
            return f17692J;
        }
        f17692J = 0;
        try {
            f17692J = ((Integer) IWXAPI.class.getMethod("getWXAppSupportAPI", new Class[0]).invoke(m14522c(str), new Object[0])).intValue();
        } catch (Throwable unused) {
        }
        return f17692J;
    }

    /* JADX INFO: renamed from: c */
    public static Object m14522c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return WXAPIFactory.class.getMethod("createWXAPI", Context.class, String.class).invoke(null, C4569s.m8182b().m8317g(), str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private static String m14528d(Context context, String str) {
        if (context == null) {
            context = C4569s.m8182b().m8317g();
        }
        if (context != null) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
                StringBuilder sb = new StringBuilder();
                sb.append(packageInfo.versionCode);
                return sb.toString();
            } catch (Throwable unused) {
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static PackageInfo m14513a(Context context, String str) {
        if (context == null) {
            context = C4569s.m8182b().m8317g();
        }
        if (context != null) {
            try {
                return context.getPackageManager().getPackageInfo(str, 0);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static String m14558p() {
        String str;
        if (C4569s.m8182b().m8303c("amazon_id") || !C4571u.m8354a(C4569s.m8182b().m8317g()).m8362b()) {
            return "";
        }
        if (f17742j == null) {
            synchronized (f17723an) {
                try {
                    if (f17742j == null) {
                        String strM14317c = C5173ad.m14317c(C4569s.m8182b().m8317g(), C4570t.b.f11855a, C4570t.a.f11834f, "");
                        f17742j = strM14317c;
                        if (TextUtils.isEmpty(strM14317c)) {
                            try {
                                f17742j = Settings.Secure.getString(C4569s.m8182b().m8317g().getContentResolver(), "advertising_id");
                                if (!TextUtils.isEmpty(f17742j)) {
                                    C5173ad.m14315b(C4569s.m8182b().m8317g(), C4570t.b.f11855a, C4570t.a.f11834f, f17742j);
                                } else {
                                    f17742j = "";
                                }
                            } catch (Throwable unused) {
                                str = f17742j == null ? "" : "";
                            }
                            if (f17742j == null) {
                                f17742j = str;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17742j;
    }

    /* JADX INFO: renamed from: q */
    public static int m14560q() {
        if (!C4571u.m8354a(C4569s.m8182b().m8317g()).m8362b()) {
            return -1;
        }
        if (f17743k <= 0 && !f17744l) {
            synchronized (f17724ao) {
                try {
                    if (!f17744l) {
                        int i = 1;
                        f17744l = true;
                        try {
                            if (Settings.Secure.getInt(C4569s.m8182b().m8317g().getContentResolver(), "limit_ad_tracking") != 0) {
                                i = 2;
                            }
                            f17743k = i;
                        } catch (Throwable unused) {
                            f17743k = -1;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17743k;
    }

    /* JADX INFO: renamed from: r */
    public static String m14562r() {
        if (m14547j("cpu")) {
            return "";
        }
        if (f17695M == null) {
            synchronized (f17729at) {
                try {
                    if (f17695M == null) {
                        f17695M = C5207u.m14729b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17695M;
    }

    /* JADX INFO: renamed from: s */
    public static String m14564s() {
        if (m14547j("isroot")) {
            return "";
        }
        if (f17696N == null) {
            synchronized (f17730au) {
                try {
                    if (f17696N == null) {
                        f17696N = C5207u.m14726a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17696N;
    }

    /* JADX INFO: renamed from: r */
    public static String m14563r(Context context) {
        if (m14547j("isagent")) {
            return "";
        }
        return C5207u.m14727a(context);
    }

    /* JADX INFO: renamed from: s */
    public static String m14565s(Context context) {
        return (m14499I(context) || m14547j(C4902f.f15139aO)) ? "" : C5207u.m14731c(context);
    }

    /* JADX INFO: renamed from: t */
    public static String m14567t(Context context) {
        if (f17697O == null) {
            synchronized (f17731av) {
                try {
                    if (f17697O == null) {
                        f17697O = C5207u.m14732d(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17697O;
    }

    /* JADX INFO: renamed from: u */
    public static String m14569u(Context context) {
        if (f17698P == null) {
            synchronized (f17732aw) {
                try {
                    if (f17698P == null) {
                        f17698P = C5207u.m14733e(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17698P;
    }

    /* JADX INFO: renamed from: v */
    public static String m14571v(Context context) {
        if (m14547j(C4902f.f15140aP)) {
            return "";
        }
        return C5207u.m14730b(context);
    }

    /* JADX INFO: renamed from: w */
    public static String m14573w(Context context) {
        if (m14547j("battery")) {
            return "";
        }
        return C5207u.m14734f(context);
    }

    /* JADX INFO: renamed from: t */
    public static String m14566t() {
        if (m14547j(C4902f.f15142aR)) {
            return "";
        }
        if (f17699Q == null) {
            f17699Q = C5202p.m14651a() ? "1" : "0";
        }
        return f17699Q;
    }

    /* JADX INFO: renamed from: u */
    public static String m14568u() {
        if (m14509R()) {
            return "";
        }
        if (f17700R == null) {
            try {
                f17700R = Build.TYPE;
            } catch (Throwable unused) {
            }
        }
        String str = f17700R;
        if (str == null) {
            f17700R = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f17700R;
    }

    /* JADX INFO: renamed from: v */
    public static String m14570v() {
        if (m14509R()) {
            return "";
        }
        if (TextUtils.isEmpty(f17701S)) {
            try {
                f17701S = Build.TAGS;
            } catch (Throwable unused) {
            }
        }
        String str = f17701S;
        if (str == null) {
            f17701S = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f17701S;
    }

    /* JADX INFO: renamed from: w */
    public static String m14572w() {
        if (m14509R()) {
            return "";
        }
        if (f17702T == null) {
            try {
                f17702T = Build.USER;
            } catch (Throwable unused) {
                f17702T = "";
            }
        }
        String str = f17702T;
        if (str == null) {
            f17702T = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f17702T;
    }

    /* JADX INFO: renamed from: x */
    public static String m14575x() {
        if (m14509R()) {
            return "";
        }
        if (f17703U == null) {
            try {
                f17703U = Build.RADIO;
            } catch (Throwable unused) {
                f17703U = "";
            }
        }
        String str = f17703U;
        if (str == null) {
            f17703U = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f17703U;
    }

    /* JADX INFO: renamed from: y */
    public static String m14577y() {
        if (m14509R()) {
            return "";
        }
        if (f17704V == null) {
            try {
                f17704V = Build.BOOTLOADER;
            } catch (Throwable unused) {
                f17704V = "";
            }
        }
        String str = f17704V;
        return (str == null || !"unknown".equals(str)) ? f17704V : "";
    }

    /* JADX INFO: renamed from: z */
    public static String m14579z() {
        if (m14509R()) {
            return "";
        }
        if (f17705W == null) {
            try {
                f17705W = Build.HARDWARE;
            } catch (Throwable unused) {
                f17705W = "";
            }
        }
        String str = f17705W;
        if (str == null) {
            f17705W = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f17705W;
    }

    /* JADX INFO: renamed from: A */
    public static String m14483A() {
        if (m14509R()) {
            return "";
        }
        if (f17706X == null) {
            try {
                f17706X = Build.HOST;
            } catch (Throwable unused) {
                f17706X = "";
            }
        }
        String str = f17706X;
        if (str == null) {
            f17706X = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f17706X;
    }

    /* JADX INFO: renamed from: B */
    public static String m14485B() {
        if (m14509R()) {
            return "";
        }
        if (f17707Y == null) {
            try {
                f17707Y = Build.VERSION.CODENAME;
            } catch (Throwable unused) {
                f17707Y = "";
            }
        }
        String str = f17707Y;
        if (str == null) {
            f17707Y = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f17707Y;
    }

    /* JADX INFO: renamed from: C */
    public static String m14486C() {
        if (m14509R()) {
            return "";
        }
        if (f17708Z == null) {
            try {
                f17708Z = Build.VERSION.INCREMENTAL;
            } catch (Throwable unused) {
                f17708Z = "";
            }
        }
        String str = f17708Z;
        if (str == null) {
            f17708Z = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f17708Z;
    }

    /* JADX INFO: renamed from: D */
    public static String m14488D() {
        if (m14509R()) {
            return "";
        }
        if (f17710aa == null) {
            try {
                f17710aa = Build.SERIAL;
            } catch (Throwable unused) {
                f17710aa = "";
            }
        }
        String str = f17710aa;
        if (str == null) {
            f17710aa = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f17710aa;
    }

    /* JADX INFO: renamed from: E */
    public static String m14491E() {
        if (m14509R()) {
            return "";
        }
        if (f17711ab == null) {
            try {
                f17711ab = Build.DISPLAY;
            } catch (Throwable unused) {
                f17711ab = "";
            }
        }
        String str = f17711ab;
        if (str == null) {
            f17711ab = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f17711ab;
    }

    /* JADX INFO: renamed from: F */
    public static String m14493F() {
        if (m14509R()) {
            return "";
        }
        if (f17712ac == null) {
            try {
                f17712ac = "1";
            } catch (Throwable unused) {
                f17712ac = "";
            }
        }
        return f17712ac;
    }

    /* JADX INFO: renamed from: G */
    public static String m14495G() {
        if (m14509R()) {
            return "";
        }
        if (f17713ad == null) {
            try {
                f17713ad = Build.BOARD;
            } catch (Throwable unused) {
                f17713ad = "";
            }
        }
        String str = f17713ad;
        if (str == null) {
            f17713ad = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return f17713ad;
    }

    /* JADX INFO: renamed from: j */
    private static boolean m14547j(String str) {
        return C4569s.m8182b().m8303c(str) || !C4571u.m8354a(C4569s.m8182b().m8317g()).m8362b();
    }

    /* JADX INFO: renamed from: R */
    private static boolean m14509R() {
        Context contextM8317g = C4569s.m8182b().m8317g();
        return !C4571u.m8354a(contextM8317g).m8362b() || m14499I(contextM8317g) || C4569s.m8182b().m8303c("device_minor_data_deny");
    }

    /* JADX INFO: renamed from: I */
    private static boolean m14499I(Context context) {
        return !C5265d.m15352a(context).m15374b(C4569s.m8182b().m8334p()).m15242an();
    }

    /* JADX INFO: renamed from: H */
    public static String m14496H() {
        return f17745m;
    }

    /* JADX INFO: renamed from: d */
    public static void m14529d(String str) {
        f17745m = str;
    }

    /* JADX INFO: renamed from: x */
    public static PackageInfo m14574x(Context context) {
        PackageInfo packageInfo;
        if (f17746n == null) {
            synchronized (f17725ap) {
                try {
                    if (f17746n == null) {
                        try {
                            f17746n = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                        } catch (Throwable unused) {
                            if (f17746n == null) {
                                packageInfo = new PackageInfo();
                                f17746n = packageInfo;
                            }
                        }
                        if (f17746n == null) {
                            packageInfo = new PackageInfo();
                            f17746n = packageInfo;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17746n;
    }

    /* JADX INFO: renamed from: J */
    private static PackageInfo m14500J(Context context) {
        PackageInfo packageInfo;
        if (f17714ae == null) {
            synchronized (f17728as) {
                try {
                    if (f17714ae == null) {
                        try {
                            f17714ae = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
                        } catch (Throwable unused) {
                            if (f17714ae == null) {
                                packageInfo = new PackageInfo();
                                f17714ae = packageInfo;
                            }
                        }
                        if (f17714ae == null) {
                            packageInfo = new PackageInfo();
                            f17714ae = packageInfo;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17714ae;
    }

    /* JADX INFO: renamed from: b */
    public static String m14521b(Context context, String str) {
        Signature[] signatureArr;
        Signature signature;
        if (C4569s.m8182b().m8303c(str)) {
            return "";
        }
        if (!TextUtils.isEmpty(f17693K)) {
            return f17693K;
        }
        try {
            PackageInfo packageInfoM14500J = m14500J(context);
            if (packageInfoM14500J != null && (signatureArr = packageInfoM14500J.signatures) != null && signatureArr.length > 0 && (signature = signatureArr[0]) != null) {
                byte[] bArrDigest = MessageDigest.getInstance(C5196j.m14472b("U0hBMQ==")).digest(signature.toByteArray());
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3).toUpperCase());
                    sb.append(SymbolExpUtil.SYMBOL_COLON);
                }
                f17693K = sb.substring(0, sb.length() - 1);
                return f17693K;
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    /* JADX INFO: renamed from: c */
    public static String m14525c(Context context, String str) {
        Signature[] signatureArr;
        Signature signature;
        if (C4569s.m8182b().m8303c(str)) {
            return "";
        }
        if (!TextUtils.isEmpty(f17694L)) {
            return f17694L;
        }
        try {
            PackageInfo packageInfoM14500J = m14500J(context);
            if (packageInfoM14500J != null && (signatureArr = packageInfoM14500J.signatures) != null && signatureArr.length > 0 && (signature = signatureArr[0]) != null) {
                byte[] bArrDigest = MessageDigest.getInstance(C5196j.m14472b("TUQ1")).digest(signature.toByteArray());
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3).toUpperCase());
                    sb.append(SymbolExpUtil.SYMBOL_COLON);
                }
                f17694L = sb.substring(0, sb.length() - 1);
                return f17694L;
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    /* JADX INFO: renamed from: y */
    public static int m14576y(Context context) {
        try {
        } catch (Throwable unused) {
            f17688F = -1;
        }
        if (!m14547j("s_c") && !m14499I(context)) {
            if (f17688F != -999) {
                return f17688F;
            }
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                if (telephonyManager.getSimState() == 5) {
                    f17688F = 2;
                } else if (telephonyManager.getSimState() == 1) {
                    f17688F = 1;
                } else {
                    f17688F = -1;
                }
            } else {
                f17688F = -1;
            }
            return f17688F;
        }
        return -1;
    }

    /* JADX INFO: renamed from: z */
    public static int m14578z(Context context) {
        if (C4569s.m8182b().m8303c("u_a")) {
            return -1;
        }
        if (f17688F != -1) {
            return f17688F;
        }
        if (Settings.Global.getInt(context.getContentResolver(), "adb_enabled", 0) == 1) {
            f17687E = 2;
        } else {
            f17687E = 1;
        }
        return f17687E;
    }

    /* JADX INFO: renamed from: A */
    public static double m14482A(Context context) {
        if (m14547j("battery")) {
            return 0.0d;
        }
        if (f17686D != 0.0d) {
            return f17686D;
        }
        if (f17715af == null) {
            f17715af = (BatteryManager) context.getSystemService("batterymanager");
        }
        BatteryManager batteryManager = f17715af;
        if (batteryManager != null) {
            double intProperty = ((double) batteryManager.getIntProperty(4)) / 100.0d;
            f17686D = intProperty;
            return intProperty;
        }
        return f17686D;
    }

    /* JADX INFO: renamed from: B */
    public static int m14484B(Context context) {
        if (C4569s.m8182b().m8303c("d_s")) {
            return -1;
        }
        if (f17685C != -1) {
            return f17685C;
        }
        if (Settings.Secure.getInt(context.getContentResolver(), "development_settings_enabled", 0) != 0) {
            f17685C = 2;
        } else {
            f17685C = 1;
        }
        return f17685C;
    }

    /* JADX INFO: renamed from: I */
    public static String m14498I() {
        try {
        } catch (Throwable unused) {
            if (f17683A == null) {
            }
        }
        if (C4569s.m8182b().m8303c("ip_v4")) {
            if (f17683A == null) {
                f17683A = "";
            }
            return "";
        }
        if (f17683A != null) {
            String str = f17683A;
            if (f17683A == null) {
                f17683A = "";
            }
            return str;
        }
        if (!ATSDKGlobalSetting.enableGetDeviceInfoInBg) {
            C4569s.m8182b();
            if (!C4569s.m8223z()) {
                String str2 = f17683A;
                if (f17683A == null) {
                    f17683A = "";
                }
                return str2;
            }
        }
        synchronized (f17726aq) {
            if (f17683A != null) {
                String str3 = f17683A;
                if (f17683A == null) {
                    f17683A = "";
                }
                return str3;
            }
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                for (InetAddress inetAddress : Collections.list(((NetworkInterface) it.next()).getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress() && (inetAddress instanceof Inet4Address)) {
                        String hostAddress = inetAddress.getHostAddress();
                        if (!TextUtils.isEmpty(hostAddress)) {
                            f17683A = hostAddress;
                        }
                    }
                }
            }
            if (f17683A == null) {
                f17683A = "";
            }
            if (f17683A == null) {
            }
            return f17683A;
        }
        f17683A = "";
        return f17683A;
    }

    /* JADX INFO: renamed from: J */
    public static String m14501J() {
        try {
        } catch (Throwable unused) {
            if (f17684B == null) {
            }
        }
        if (C4569s.m8182b().m8303c("ip_v6")) {
            if (f17684B == null) {
                f17684B = "";
            }
            return "";
        }
        if (f17684B != null) {
            String str = f17684B;
            if (f17684B == null) {
                f17684B = "";
            }
            return str;
        }
        if (!ATSDKGlobalSetting.enableGetDeviceInfoInBg) {
            C4569s.m8182b();
            if (!C4569s.m8223z()) {
                String str2 = f17684B;
                if (f17684B == null) {
                    f17684B = "";
                }
                return str2;
            }
        }
        synchronized (f17727ar) {
            if (f17684B != null) {
                String str3 = f17684B;
                if (f17684B == null) {
                    f17684B = "";
                }
                return str3;
            }
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                for (InetAddress inetAddress : Collections.list(((NetworkInterface) it.next()).getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress() && (inetAddress instanceof Inet6Address)) {
                        String hostAddress = inetAddress.getHostAddress();
                        if (!TextUtils.isEmpty(hostAddress)) {
                            f17684B = hostAddress;
                        }
                    }
                }
            }
            if (f17684B == null) {
                f17684B = "";
            }
            if (f17684B == null) {
            }
            return f17684B;
        }
        f17684B = "";
        return f17684B;
    }
}
