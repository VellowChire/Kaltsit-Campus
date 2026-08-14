package com.beizi.fusion;

import android.content.Context;
import android.os.Build;
import android.system.Os;
import android.system.StructStat;
import android.system.StructTimespec;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.beizi.fusion.model.DevInfo;
import com.beizi.fusion.model.RequestInfo;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Locale;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: com.beizi.fusion.w6 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6680w6 {

    /* JADX INFO: renamed from: K */
    public static String f26990K = "SDK_UID_KEY_NEW";

    /* JADX INFO: renamed from: L */
    private static C6680w6 f26991L;

    /* JADX INFO: renamed from: A */
    private String f26992A;

    /* JADX INFO: renamed from: B */
    private String f26993B;

    /* JADX INFO: renamed from: C */
    private long f26994C;

    /* JADX INFO: renamed from: D */
    private long f26995D;

    /* JADX INFO: renamed from: E */
    private String f26996E;

    /* JADX INFO: renamed from: F */
    private Context f26997F;

    /* JADX INFO: renamed from: G */
    private String f26998G;

    /* JADX INFO: renamed from: H */
    private String f26999H;

    /* JADX INFO: renamed from: I */
    private RequestInfo f27000I;

    /* JADX INFO: renamed from: J */
    private DevInfo f27001J;

    /* JADX INFO: renamed from: c */
    private String f27004c;

    /* JADX INFO: renamed from: g */
    private String f27008g;

    /* JADX INFO: renamed from: h */
    private String f27009h;

    /* JADX INFO: renamed from: i */
    private String f27010i;

    /* JADX INFO: renamed from: j */
    private String f27011j;

    /* JADX INFO: renamed from: k */
    private String f27012k;

    /* JADX INFO: renamed from: l */
    private boolean f27013l;

    /* JADX INFO: renamed from: m */
    private boolean f27014m;

    /* JADX INFO: renamed from: n */
    private String f27015n;

    /* JADX INFO: renamed from: o */
    private String f27016o;

    /* JADX INFO: renamed from: p */
    private boolean f27017p;

    /* JADX INFO: renamed from: q */
    private boolean f27018q;

    /* JADX INFO: renamed from: r */
    private String f27019r;

    /* JADX INFO: renamed from: s */
    private String f27020s;

    /* JADX INFO: renamed from: t */
    private String f27021t;

    /* JADX INFO: renamed from: u */
    private String f27022u;

    /* JADX INFO: renamed from: v */
    private String f27023v;

    /* JADX INFO: renamed from: w */
    private String f27024w;

    /* JADX INFO: renamed from: x */
    private String f27025x;

    /* JADX INFO: renamed from: y */
    private String f27026y;

    /* JADX INFO: renamed from: z */
    private String f27027z;

    /* JADX INFO: renamed from: a */
    private String f27002a = null;

    /* JADX INFO: renamed from: b */
    public boolean f27003b = false;

    /* JADX INFO: renamed from: d */
    private EnumC6358l7 f27005d = EnumC6358l7.DEVICE_OTHER;

    /* JADX INFO: renamed from: e */
    private String f27006e = null;

    /* JADX INFO: renamed from: f */
    private String f27007f = null;

    private C6680w6() {
        Context contextM23874n = C6508q1.m23854i().m23874n();
        this.f26997F = contextM23874n;
        if (contextM23874n == null) {
            return;
        }
        RequestInfo requestInfo = RequestInfo.getInstance(contextM23874n);
        this.f27000I = requestInfo;
        if (requestInfo == null) {
            return;
        }
        if (!requestInfo.isInit) {
            requestInfo.init();
        }
        this.f27001J = this.f27000I.getDevInfo();
    }

    /* JADX INFO: renamed from: E */
    private String m25222E() {
        try {
            int i = Build.VERSION.SDK_INT;
            StructStat structStatStat = Os.stat("/data/data");
            if (structStatStat == null) {
                return "";
            }
            if (i < 27) {
                return structStatStat.st_atime + ".0";
            }
            StructTimespec structTimespec = structStatStat.st_atim;
            return structTimespec.tv_sec + "." + structTimespec.tv_nsec;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: G */
    private boolean m25223G() {
        if (Build.MANUFACTURER.equalsIgnoreCase("HUAWEI")) {
            return true;
        }
        String str = Build.BRAND;
        return str.equalsIgnoreCase("HUAWEI") || str.equalsIgnoreCase(RomHelper.MANUFACTURER_HONOR);
    }

    /* JADX INFO: renamed from: H */
    private boolean m25224H() {
        if (Build.MANUFACTURER.equalsIgnoreCase("OPPO")) {
            return true;
        }
        String str = Build.BRAND;
        return str.equalsIgnoreCase("OPPO") || str.equalsIgnoreCase("REALME");
    }

    /* JADX INFO: renamed from: I */
    private boolean m25225I() {
        return Build.MANUFACTURER.equalsIgnoreCase("VIVO") || Build.BRAND.equalsIgnoreCase("VIVO");
    }

    /* JADX INFO: renamed from: K */
    private boolean m25226K() {
        if (Build.MANUFACTURER.equalsIgnoreCase("XIAOMI")) {
            return true;
        }
        String str = Build.BRAND;
        return str.equalsIgnoreCase("XIAOMI") || str.equalsIgnoreCase("REDMI");
    }

    /* JADX INFO: renamed from: m */
    public static synchronized C6680w6 m25227m() {
        try {
            if (f26991L == null) {
                synchronized (C6680w6.class) {
                    try {
                        if (f26991L == null) {
                            f26991L = new C6680w6();
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f26991L;
    }

    /* JADX INFO: renamed from: z */
    private void m25228z() {
        try {
            WindowManager windowManager = (WindowManager) C6076b4.m20076j().f23185u.getSystemService(AtomString.ATOM_EXT_window);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            this.f27006e = displayMetrics.widthPixels + "_" + displayMetrics.heightPixels;
            float f = ((float) displayMetrics.heightPixels) / displayMetrics.ydpi;
            float f2 = ((float) displayMetrics.widthPixels) / displayMetrics.xdpi;
            double dSqrt = Math.sqrt((double) ((f2 * f2) + (f * f)));
            this.f27007f = String.format("%.2f", Double.valueOf(Math.round(dSqrt * r2) / Math.pow(10.0d, 2.0d)));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: A */
    public String m25229A() {
        if (TextUtils.isEmpty(this.f27007f)) {
            DevInfo devInfo = this.f27001J;
            if (devInfo != null) {
                this.f27007f = devInfo.getScreenSize();
            } else {
                m25228z();
            }
        }
        return this.f27007f;
    }

    /* JADX INFO: renamed from: B */
    public String m25230B() {
        if (TextUtils.isEmpty(this.f27002a)) {
            DevInfo devInfo = this.f27001J;
            if (devInfo != null) {
                this.f27002a = devInfo.getSdkUID();
            } else {
                this.f27002a = (String) AbstractC6584sm.m24511a(C6076b4.m20076j().f23185u, f26990K, "");
            }
        }
        return this.f27002a;
    }

    /* JADX INFO: renamed from: C */
    public String m25231C() {
        RequestInfo requestInfo;
        if (TextUtils.isEmpty(this.f26993B) && (requestInfo = this.f27000I) != null) {
            this.f26993B = requestInfo.getSdkVersion();
        }
        return this.f26993B;
    }

    /* JADX INFO: renamed from: D */
    public String m25232D() {
        try {
            if (C6508q1.m23854i().m23879t()) {
                return null;
            }
            if (TextUtils.isEmpty(this.f26999H)) {
                if (m25225I()) {
                    this.f26999H = AbstractC6743wo.m25550b(C6076b4.m20076j().f23185u, "com.bbk.appstore");
                } else if (m25224H()) {
                    this.f26999H = AbstractC6743wo.m25550b(C6076b4.m20076j().f23185u, "com.heytap.market");
                } else if (m25226K()) {
                    this.f26999H = AbstractC6743wo.m25550b(C6076b4.m20076j().f23185u, "com.xiaomi.market");
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this.f26999H;
    }

    /* JADX INFO: renamed from: F */
    public String m25233F() {
        if (this.f27017p) {
            return this.f27019r;
        }
        this.f27017p = true;
        String strM22624c = AbstractC6349kq.m22624c();
        this.f27019r = strM22624c;
        return strM22624c;
    }

    /* JADX INFO: renamed from: J */
    public synchronized boolean m25234J() {
        if (this.f27014m) {
            return this.f27013l;
        }
        this.f27014m = true;
        boolean zM20425a = AbstractC6108c8.m20425a(C6076b4.m20076j().f23185u, "com.tencent.mm");
        this.f27013l = zM20425a;
        return zM20425a;
    }

    /* JADX INFO: renamed from: a */
    public String m25235a() {
        if (C6508q1.m23854i().m23879t()) {
            return null;
        }
        if (m25223G() && TextUtils.isEmpty(this.f27012k)) {
            this.f27012k = AbstractC6743wo.m25553d(C6076b4.m20076j().f23185u);
        }
        return this.f27012k;
    }

    /* JADX INFO: renamed from: b */
    public String m25236b() {
        if (TextUtils.isEmpty(this.f26998G)) {
            try {
                if (C6508q1.m23854i().m23877r()) {
                    this.f26998G = AbstractC6743wo.m25545a(C6508q1.m23854i().m23874n());
                } else {
                    this.f26998G = C6508q1.m23854i().m23865b();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return this.f26998G;
    }

    /* JADX INFO: renamed from: c */
    public long m25237c() {
        RequestInfo requestInfo;
        if (this.f26994C == 0 && (requestInfo = this.f27000I) != null) {
            try {
                this.f26994C = Long.parseLong(requestInfo.getInstallTime());
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        return this.f26994C;
    }

    /* JADX INFO: renamed from: d */
    public String m25238d() {
        RequestInfo requestInfo;
        if (TextUtils.isEmpty(this.f26996E) && (requestInfo = this.f27000I) != null) {
            this.f26996E = requestInfo.getPackageName();
        }
        return this.f26996E;
    }

    /* JADX INFO: renamed from: e */
    public long m25239e() {
        RequestInfo requestInfo;
        if (this.f26995D == 0 && (requestInfo = this.f27000I) != null) {
            try {
                this.f26995D = Long.parseLong(requestInfo.getUpdateTime());
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        return this.f26995D;
    }

    /* JADX INFO: renamed from: f */
    public String m25240f() {
        RequestInfo requestInfo;
        if (TextUtils.isEmpty(this.f26992A) && (requestInfo = this.f27000I) != null) {
            this.f26992A = requestInfo.getAppVersion();
        }
        return this.f26992A;
    }

    /* JADX INFO: renamed from: g */
    public String m25241g() {
        if (TextUtils.isEmpty(this.f27022u)) {
            DevInfo devInfo = this.f27001J;
            if (devInfo != null) {
                this.f27022u = devInfo.getBrand();
            } else {
                this.f27022u = Build.BRAND;
            }
        }
        return this.f27022u;
    }

    /* JADX INFO: renamed from: h */
    public String m25242h() {
        if (TextUtils.isEmpty(this.f27008g)) {
            DevInfo devInfo = this.f27001J;
            if (devInfo != null) {
                this.f27008g = devInfo.getDensity();
            } else {
                try {
                    if (TextUtils.isEmpty(this.f27008g)) {
                        this.f27008g = C6076b4.m20076j().f23185u.getResources().getDisplayMetrics().density + "";
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return this.f27008g;
    }

    /* JADX INFO: renamed from: i */
    public EnumC6358l7 m25243i() {
        EnumC6358l7 enumC6358l7 = this.f27005d;
        EnumC6358l7 enumC6358l72 = EnumC6358l7.DEVICE_OTHER;
        if (enumC6358l7 == enumC6358l72) {
            DevInfo devInfo = this.f27001J;
            if (devInfo != null) {
                String devType = devInfo.getDevType();
                if ("1".equals(devType)) {
                    this.f27005d = EnumC6358l7.DEVICE_PHONE;
                } else if ("2".equals(devType)) {
                    this.f27005d = EnumC6358l7.DEVICE_FLAT;
                }
            } else if (enumC6358l7 == enumC6358l72) {
                try {
                    try {
                        if (((TelephonyManager) C6076b4.m20076j().f23185u.getSystemService("phone")).getPhoneType() != 0) {
                            this.f27005d = EnumC6358l7.DEVICE_PHONE;
                        } else {
                            this.f27005d = EnumC6358l7.DEVICE_FLAT;
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                } catch (Throwable unused) {
                    int i = C6076b4.m20076j().f23185u.getResources().getConfiguration().screenLayout & 15;
                    if (i == 4 || i == 3) {
                        this.f27005d = EnumC6358l7.DEVICE_FLAT;
                    } else {
                        this.f27005d = EnumC6358l7.DEVICE_PHONE;
                    }
                }
            }
        }
        return this.f27005d;
    }

    /* JADX INFO: renamed from: j */
    public String m25244j() {
        if (TextUtils.isEmpty(this.f27011j)) {
            this.f27011j = AbstractC6743wo.m25551c();
        }
        return this.f27011j;
    }

    /* JADX INFO: renamed from: k */
    public String m25245k() {
        if (C6508q1.m23854i().m23879t()) {
            return null;
        }
        if (m25223G() && TextUtils.isEmpty(this.f27015n)) {
            this.f27015n = AbstractC6743wo.m25546a(C6076b4.m20076j().f23185u, "com.huawei.hwid");
        }
        return this.f27015n;
    }

    /* JADX INFO: renamed from: l */
    public String m25246l() {
        if (TextUtils.isEmpty(this.f27027z)) {
            this.f27027z = AbstractC6287ik.m22145a(this.f26997F);
        }
        return this.f27027z;
    }

    /* JADX INFO: renamed from: n */
    public String m25247n() {
        if (TextUtils.isEmpty(this.f27025x)) {
            DevInfo devInfo = this.f27001J;
            if (devInfo != null) {
                this.f27025x = devInfo.getLanguage();
            } else {
                this.f27025x = Locale.getDefault().getLanguage();
            }
        }
        return this.f27025x;
    }

    /* JADX INFO: renamed from: o */
    public String m25248o() {
        if (TextUtils.isEmpty(this.f27024w)) {
            this.f27024w = AbstractC6107c7.m20418c();
        }
        return this.f27024w;
    }

    /* JADX INFO: renamed from: p */
    public String m25249p() {
        if (TextUtils.isEmpty(this.f27009h)) {
            this.f27009h = m25222E();
        }
        return this.f27009h;
    }

    /* JADX INFO: renamed from: q */
    public String m25250q() {
        if (TextUtils.isEmpty(this.f27023v)) {
            DevInfo devInfo = this.f27001J;
            if (devInfo != null) {
                this.f27023v = devInfo.getModel();
            } else {
                this.f27023v = Build.MODEL;
            }
        }
        return this.f27023v;
    }

    /* JADX INFO: renamed from: r */
    public String m25251r() {
        if (TextUtils.isEmpty(this.f27026y)) {
            this.f27026y = AbstractC6287ik.m22146b(this.f26997F);
        }
        return this.f27026y;
    }

    /* JADX INFO: renamed from: s */
    public String m25252s() {
        return AbstractC6349kq.m22620a();
    }

    /* JADX INFO: renamed from: t */
    public String m25253t() {
        if (this.f27018q) {
            return this.f27020s;
        }
        this.f27018q = true;
        String strM22623b = AbstractC6349kq.m22623b();
        this.f27020s = strM22623b;
        return strM22623b;
    }

    /* JADX INFO: renamed from: u */
    public String m25254u() {
        if (TextUtils.isEmpty(this.f27021t)) {
            this.f27021t = Build.VERSION.SDK_INT + " (" + Build.VERSION.RELEASE + ")";
        }
        return this.f27021t;
    }

    /* JADX INFO: renamed from: v */
    public String m25255v() {
        if (TextUtils.isEmpty(this.f27010i)) {
            this.f27010i = AbstractC6743wo.m25560k(C6076b4.m20076j().f23185u);
        }
        return this.f27010i;
    }

    /* JADX INFO: renamed from: w */
    public String m25256w() {
        if (TextUtils.isEmpty(this.f27006e)) {
            DevInfo devInfo = this.f27001J;
            if (devInfo != null) {
                this.f27006e = devInfo.getResolution();
            } else {
                m25228z();
            }
        }
        return this.f27006e;
    }

    /* JADX INFO: renamed from: x */
    public String m25257x() {
        if (TextUtils.isEmpty(this.f27016o)) {
            DevInfo devInfo = this.f27001J;
            if (devInfo != null) {
                this.f27016o = devInfo.getRomVersion();
            } else {
                try {
                    C6260hk c6260hkM21847a = C6260hk.m21847a();
                    c6260hkM21847a.m21856c();
                    this.f27016o = c6260hkM21847a.m21855b();
                } catch (Throwable unused) {
                }
            }
        }
        return this.f27016o;
    }

    /* JADX INFO: renamed from: y */
    public String m25258y() {
        if (TextUtils.isEmpty(this.f27004c)) {
            DevInfo devInfo = this.f27001J;
            if (devInfo != null) {
                this.f27004c = devInfo.getRoot();
            } else {
                this.f27004c = AbstractC6743wo.m25548b();
            }
        }
        return this.f27004c;
    }
}
