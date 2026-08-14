package com.alipay.apmobilesecuritysdk.p039a;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Environment;
import com.alipay.apmobilesecuritysdk.common.C3572a;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.p040b.C3569a;
import com.alipay.apmobilesecuritysdk.p041c.C3570a;
import com.alipay.apmobilesecuritysdk.p041c.C3571b;
import com.alipay.apmobilesecuritysdk.p042d.C3577e;
import com.alipay.apmobilesecuritysdk.p043e.C3578a;
import com.alipay.apmobilesecuritysdk.p043e.C3579b;
import com.alipay.apmobilesecuritysdk.p043e.C3580c;
import com.alipay.apmobilesecuritysdk.p043e.C3581d;
import com.alipay.apmobilesecuritysdk.p043e.C3584g;
import com.alipay.apmobilesecuritysdk.p043e.C3585h;
import com.alipay.apmobilesecuritysdk.p043e.C3586i;
import com.alipay.sdk.p048m.p050a0.C3643b;
import com.alipay.sdk.p048m.p054c0.C3667b;
import com.alipay.sdk.p048m.p056d0.C3674d;
import com.alipay.sdk.p048m.p060f0.C3691c;
import com.alipay.sdk.p048m.p060f0.C3692d;
import com.alipay.sdk.p048m.p062g0.InterfaceC3696a;
import com.alipay.sdk.p048m.p092z.C3799a;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

/* JADX INFO: renamed from: com.alipay.apmobilesecuritysdk.a.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3568a {

    /* JADX INFO: renamed from: a */
    public Context f4783a;

    /* JADX INFO: renamed from: b */
    public C3569a f4784b = C3569a.m2229a();

    /* JADX INFO: renamed from: c */
    public int f4785c = 4;

    public C3568a(Context context) {
        this.f4783a = context;
    }

    /* JADX INFO: renamed from: a */
    public static String m2222a(Context context) {
        String strM2226b = m2226b(context);
        return C3799a.m3146a(strM2226b) ? C3585h.m2292f(context) : strM2226b;
    }

    /* JADX INFO: renamed from: a */
    public static String m2223a(Context context, String str) {
        try {
            m2227b();
            String strM2296a = C3586i.m2296a(str);
            if (!C3799a.m3146a(strM2296a)) {
                return strM2296a;
            }
            String strM2275a = C3584g.m2275a(context, str);
            C3586i.m2300a(str, strM2275a);
            return !C3799a.m3146a(strM2275a) ? strM2275a : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2224a() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String[] strArr = {"2017-01-27 2017-01-28", "2017-11-10 2017-11-11", "2017-12-11 2017-12-12"};
        int iRandom = (int) (Math.random() * 24.0d * 60.0d * 60.0d);
        for (int i = 0; i < 3; i++) {
            try {
                String[] strArrSplit = strArr[i].split(TextNode.PADDING_TEXT);
                if (strArrSplit != null && strArrSplit.length == 2) {
                    Date date = new Date();
                    Date date2 = simpleDateFormat.parse(strArrSplit[0] + " 00:00:00");
                    Date date3 = simpleDateFormat.parse(strArrSplit[1] + " 23:59:59");
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(date3);
                    calendar.add(13, iRandom);
                    Date time = calendar.getTime();
                    if (date.after(date2) && date.before(time)) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private C3691c m2225b(Map<String, String> map) {
        String str;
        String str2;
        String str3;
        C3579b c3579bM2254b;
        C3579b c3579bM2256c;
        String str4 = "";
        try {
            Context context = this.f4783a;
            C3692d c3692d = new C3692d();
            String strM3145a = C3799a.m3145a(map, "appName", "");
            String strM3145a2 = C3799a.m3145a(map, ChannelProtocol.SessionId, "");
            String strM3145a3 = C3799a.m3145a(map, "rpcVersion", "");
            String strM2223a = m2223a(context, strM3145a);
            String securityToken = UmidSdkWrapper.getSecurityToken(context);
            String strM2288d = C3585h.m2288d(context);
            if (C3799a.m3149b(strM3145a2)) {
                c3692d.f4992c = strM3145a2;
            } else {
                c3692d.f4992c = strM2223a;
            }
            c3692d.f4993d = securityToken;
            c3692d.f4994e = strM2288d;
            c3692d.f4990a = "android";
            C3580c c3580cM2263c = C3581d.m2263c(context);
            if (c3580cM2263c != null) {
                str2 = c3580cM2263c.f4793a;
                str = c3580cM2263c.f4795c;
            } else {
                str = "";
                str2 = str;
            }
            if (C3799a.m3146a(str2) && (c3579bM2256c = C3578a.m2256c(context)) != null) {
                str2 = c3579bM2256c.f4790a;
                str = c3579bM2256c.f4792c;
            }
            C3580c c3580cM2261b = C3581d.m2261b();
            if (c3580cM2261b != null) {
                str4 = c3580cM2261b.f4793a;
                str3 = c3580cM2261b.f4795c;
            } else {
                str3 = "";
            }
            if (C3799a.m3146a(str4) && (c3579bM2254b = C3578a.m2254b()) != null) {
                str4 = c3579bM2254b.f4790a;
                str3 = c3579bM2254b.f4792c;
            }
            c3692d.f4997h = str2;
            c3692d.f4996g = str4;
            c3692d.f4999j = strM3145a3;
            if (C3799a.m3146a(str2)) {
                c3692d.f4991b = str4;
                str = str3;
            } else {
                c3692d.f4991b = str2;
            }
            c3692d.f4998i = str;
            c3692d.f4995f = C3577e.m2246a(context, map);
            return C3674d.m2502b(this.f4783a, this.f4784b.m2233c()).mo2533a(c3692d);
        } catch (Throwable th) {
            th.printStackTrace();
            C3570a.m2236a(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m2226b(Context context) {
        try {
            String strM2302b = C3586i.m2302b();
            if (!C3799a.m3146a(strM2302b)) {
                return strM2302b;
            }
            C3580c c3580cM2262b = C3581d.m2262b(context);
            if (c3580cM2262b != null) {
                C3586i.m2299a(c3580cM2262b);
                String str = c3580cM2262b.f4793a;
                if (C3799a.m3149b(str)) {
                    return str;
                }
            }
            C3579b c3579bM2255b = C3578a.m2255b(context);
            if (c3579bM2255b == null) {
                return "";
            }
            C3586i.m2298a(c3579bM2255b);
            String str2 = c3579bM2255b.f4790a;
            return C3799a.m3149b(str2) ? str2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m2227b() {
        try {
            String[] strArr = {"device_feature_file_name", "wallet_times", "wxcasxx_v3", "wxcasxx_v4", "wxxzyy_v1"};
            for (int i = 0; i < 5; i++) {
                String str = strArr[i];
                File file = new File(Environment.getExternalStorageDirectory(), ".SystemConfig/" + str);
                if (file.exists() && file.canWrite()) {
                    file.delete();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m2228a(Map<String, String> map) {
        boolean z;
        String str;
        try {
            C3570a.m2234a(this.f4783a, C3799a.m3145a(map, "tid", ""), C3799a.m3145a(map, "utdid", ""), m2222a(this.f4783a));
            String strM3145a = C3799a.m3145a(map, "appName", "");
            m2227b();
            m2226b(this.f4783a);
            m2223a(this.f4783a, strM3145a);
            C3586i.m2297a();
            int i = 0;
            if (m2224a() || C3572a.m2238a(this.f4783a)) {
                z = C3799a.m3146a(m2223a(this.f4783a, strM3145a)) || C3799a.m3146a(m2226b(this.f4783a));
            } else {
                C3577e.m2247a();
                if (!(!C3799a.m3147a(C3577e.m2248b(this.f4783a, map), C3586i.m2304c()))) {
                    String strM3145a2 = C3799a.m3145a(map, "tid", "");
                    String strM3145a3 = C3799a.m3145a(map, "utdid", "");
                    if ((C3799a.m3149b(strM3145a2) && !C3799a.m3147a(strM3145a2, C3586i.m2306d())) || ((C3799a.m3149b(strM3145a3) && !C3799a.m3147a(strM3145a3, C3586i.m2308e())) || !C3586i.m2301a(this.f4783a, strM3145a) || C3799a.m3146a(m2223a(this.f4783a, strM3145a)) || C3799a.m3146a(m2226b(this.f4783a)))) {
                    }
                }
            }
            Context context = this.f4783a;
            C3643b.m2402a(APSecuritySdk.getInstance(context));
            C3585h.m2285b(context, String.valueOf(C3643b.m2422m()));
            if (z) {
                new C3571b();
                UmidSdkWrapper.startUmidTaskSync(this.f4783a, C3569a.m2229a().m2232b());
                C3691c c3691cM2225b = m2225b(map);
                int iM2518c = c3691cM2225b != null ? c3691cM2225b.m2518c() : 2;
                if (iM2518c == 1) {
                    C3585h.m2283a(this.f4783a, c3691cM2225b.m2517b());
                    C3585h.m2289d(this.f4783a, c3691cM2225b.m2516a());
                    C3585h.m2291e(this.f4783a, c3691cM2225b.f4985g);
                    C3585h.m2280a(this.f4783a, c3691cM2225b.f4986h);
                    C3585h.m2293f(this.f4783a, c3691cM2225b.f4987i);
                    C3585h.m2294g(this.f4783a, c3691cM2225b.f4989k);
                    C3586i.m2305c(C3577e.m2248b(this.f4783a, map));
                    C3586i.m2300a(strM3145a, c3691cM2225b.f4982d);
                    C3586i.m2303b(c3691cM2225b.f4981c);
                    C3586i.m2307d(c3691cM2225b.f4988j);
                    String strM3145a4 = C3799a.m3145a(map, "tid", "");
                    if (!C3799a.m3149b(strM3145a4) || C3799a.m3147a(strM3145a4, C3586i.m2306d())) {
                        strM3145a4 = C3586i.m2306d();
                    } else {
                        C3586i.m2309e(strM3145a4);
                    }
                    C3586i.m2309e(strM3145a4);
                    String strM3145a5 = C3799a.m3145a(map, "utdid", "");
                    if (!C3799a.m3149b(strM3145a5) || C3799a.m3147a(strM3145a5, C3586i.m2308e())) {
                        strM3145a5 = C3586i.m2308e();
                    } else {
                        C3586i.m2311f(strM3145a5);
                    }
                    C3586i.m2311f(strM3145a5);
                    C3586i.m2297a();
                    C3581d.m2260a(this.f4783a, C3586i.m2312g());
                    C3581d.m2258a();
                    C3578a.m2253a(this.f4783a, new C3579b(C3586i.m2302b(), C3586i.m2304c(), C3586i.m2310f()));
                    C3578a.m2251a();
                    C3584g.m2278a(this.f4783a, strM3145a, C3586i.m2296a(strM3145a));
                    C3584g.m2276a();
                    C3585h.m2281a(this.f4783a, strM3145a, System.currentTimeMillis());
                } else if (iM2518c != 3) {
                    if (c3691cM2225b != null) {
                        str = "Server error, result:" + c3691cM2225b.f4975b;
                    } else {
                        str = "Server error, returned null";
                    }
                    C3570a.m2235a(str);
                    if (C3799a.m3146a(m2223a(this.f4783a, strM3145a))) {
                        i = 4;
                    }
                } else {
                    i = 1;
                }
            }
            this.f4785c = i;
            InterfaceC3696a interfaceC3696aM2502b = C3674d.m2502b(this.f4783a, this.f4784b.m2233c());
            Context context2 = this.f4783a;
            ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getType() == 1 && C3585h.m2287c(context2)) {
                new C3667b(context2.getFilesDir().getAbsolutePath() + "/log/ap", interfaceC3696aM2502b).m2483a();
            }
        } catch (Exception e) {
            C3570a.m2236a(e);
        }
        return this.f4785c;
    }
}
