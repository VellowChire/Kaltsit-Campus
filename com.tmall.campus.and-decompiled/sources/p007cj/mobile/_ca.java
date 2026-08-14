package p007cj.mobile;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.huawei.hms.common.PackageConstants;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;
import p007cj.mobile.adsdk.lib.interf.PtgCustomController;
import p007cj.mobile.adsdk.lib.model.AdLocation;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.TextUtil;
import p007cj.mobile.adsdk.lib.utils.dev.ScreenUtils;
import p007cj.mobile.oaid.OaidManager;

/* JADX INFO: loaded from: classes.dex */
public final class _ca {

    /* JADX INFO: renamed from: _a */
    public static _c7 f476_a;

    /* JADX INFO: renamed from: _b */
    public static volatile String[] f477_b;

    /* JADX INFO: renamed from: _c */
    public static volatile Integer f478_c;

    /* JADX INFO: renamed from: _d */
    public static volatile _a7 f479_d;

    /* JADX INFO: renamed from: _e */
    public static final AtomicBoolean f480_e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _f */
    public static final AtomicLong f481_f = new AtomicLong(0);

    /* JADX INFO: renamed from: _g */
    public static volatile boolean f482_g = false;

    /* JADX INFO: renamed from: _h */
    public static volatile boolean f483_h = false;

    /* JADX INFO: renamed from: _i */
    public static volatile boolean f484_i = false;

    /* JADX INFO: renamed from: cj.mobile._ca$_a */
    public class C1479_a implements _a4 {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ InterfaceC1481_c f485_a;

        public C1479_a(InterfaceC1481_c interfaceC1481_c) {
            this.f485_a = interfaceC1481_c;
        }

        @Override // p007cj.mobile._a4
        /* JADX INFO: renamed from: _a */
        public final void mo379_a(String str) {
            _c7 _c7Var = _ca.f476_a;
            if (_c7Var != null) {
                if (TextUtils.isEmpty(_c7Var.f449_a)) {
                    _ca.f476_a.f449_a = str;
                }
                if (TextUtil.isEmpty(_ca.f476_a.f451_c) && Build.VERSION.SDK_INT <= 28) {
                    _c7 _c7Var2 = _ca.f476_a;
                    PtgCustomController ptgCustomController = PtgAdSdk.getConfig().getPtgCustomController();
                    _c7Var2.f451_c = ptgCustomController != null ? ptgCustomController.getMediaDeviceImei() : "";
                }
                if (TextUtil.isEmpty(_ca.f476_a.f452_d)) {
                    _c7 _c7Var3 = _ca.f476_a;
                    PtgCustomController ptgCustomController2 = PtgAdSdk.getConfig().getPtgCustomController();
                    _c7Var3.f452_d = (ptgCustomController2 == null || ptgCustomController2.isAllowSDKObtainAndroidId()) ? _c9.m491_a(PtgAdSdk.getContext()) : ptgCustomController2.getMediaAndroidId();
                }
                if (TextUtil.isEmpty(_ca.f476_a.f453_e)) {
                    _c7 _c7Var4 = _ca.f476_a;
                    PtgCustomController ptgCustomController3 = PtgAdSdk.getConfig().getPtgCustomController();
                    _c7Var4.f453_e = ptgCustomController3 != null ? ptgCustomController3.getMediaMacAddress() : "";
                }
                if (TextUtil.isEmpty(_ca.f476_a.f450_b)) {
                    OaidManager.initGaid();
                }
            }
            InterfaceC1481_c interfaceC1481_c = this.f485_a;
            if (interfaceC1481_c != null) {
                interfaceC1481_c.mo501_a();
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._ca$_b */
    public class RunnableC1480_b implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            boolean z = true;
            try {
                if (PtgAdSdk.getContext() != null) {
                    _ca.f482_g = Settings.Secure.getInt(PtgAdSdk.getContext().getContentResolver(), "development_settings_enabled", 0) > 0;
                }
            } catch (Exception unused) {
            }
            try {
                if (PtgAdSdk.getContext() != null) {
                    _ca.f483_h = Settings.Secure.getInt(PtgAdSdk.getContext().getContentResolver(), "adb_enabled", 0) > 0;
                }
            } catch (Exception unused2) {
            }
            try {
                String property = System.getProperty("http.proxyHost");
                String property2 = System.getProperty("http.proxyPort");
                if (property2 == null) {
                    property2 = BiddingConst.ADN_ID.OTHER;
                }
                int i = Integer.parseInt(property2);
                if (TextUtils.isEmpty(property) || i == -1) {
                    z = false;
                }
                _ca.f484_i = z;
            } catch (Exception unused3) {
            }
            _ca.f480_e.set(false);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._ca$_c */
    public interface InterfaceC1481_c {
        /* JADX INFO: renamed from: _a */
        void mo501_a();
    }

    /* JADX INFO: renamed from: _a */
    public static JSONArray m494_a() {
        String[] strArr = f477_b;
        if (strArr == null) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = Build.SUPPORTED_ABIS;
            if (strArr2 != null) {
                for (String str : strArr2) {
                    if (!TextUtils.isEmpty(str)) {
                        arrayList.add(str);
                    }
                }
            }
            f477_b = (String[]) arrayList.toArray(new String[0]);
            strArr = f477_b;
        }
        JSONArray jSONArray = new JSONArray();
        for (String str2 : strArr) {
            jSONArray.put(str2);
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: _a */
    public static synchronized void m495_a(InterfaceC1481_c interfaceC1481_c) {
        OaidManager.getOaidAsync(PtgAdSdk.getContext(), new C1479_a(interfaceC1481_c));
    }

    /* JADX INFO: renamed from: _b */
    public static _a7 m496_b() {
        if (f479_d == null) {
            f479_d = new _a7();
            _a7 _a7Var = f479_d;
            if (TextUtils.isEmpty(_a6.f226_c)) {
                try {
                    Context context = PtgAdSdk.getContext();
                    if (context != null) {
                        _a6.f226_c = String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
                    }
                } catch (Exception unused) {
                }
            }
            _a7Var.f229_b = _a6.f226_c;
            _a7 _a7Var2 = f479_d;
            if (TextUtils.isEmpty(_a6.f225_b)) {
                try {
                    Context context2 = PtgAdSdk.getContext();
                    if (context2 != null) {
                        _a6.f225_b = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionName;
                    }
                } catch (Exception unused2) {
                }
            }
            _a7Var2.f228_a = _a6.f225_b;
            f479_d.f230_c = _a6.m382_a();
            _a7 _a7Var3 = f479_d;
            if (TextUtils.isEmpty(_a6.f227_d)) {
                try {
                    Context context3 = PtgAdSdk.getContext();
                    if (context3 != null) {
                        _a6.f227_d = context3.getPackageName();
                    }
                } catch (Exception unused3) {
                }
            }
            _a7Var3.f231_d = _a6.f227_d;
        }
        return f479_d;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0274 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0166 A[Catch: all -> 0x0164, TryCatch #3 {all -> 0x0164, blocks: (B:70:0x015b, B:81:0x017f, B:84:0x018e, B:75:0x0166, B:78:0x0174, B:86:0x0196, B:88:0x019e, B:92:0x01a9, B:95:0x01b8), top: B:173:0x015b }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018e A[Catch: all -> 0x0164, Exception -> 0x01c0, TRY_LEAVE, TryCatch #0 {Exception -> 0x01c0, blocks: (B:81:0x017f, B:84:0x018e, B:92:0x01a9, B:95:0x01b8), top: B:167:0x015f }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01c2  */
    /* JADX INFO: renamed from: _c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static _c7 m497_c() {
        int iM465_a;
        String simOperator;
        int i;
        PtgCustomController ptgCustomController;
        String strValueOf;
        _c7 _c7Var;
        _c7 _c7Var2;
        Context context;
        String strValueOf2;
        String str;
        PackageInfo packageInfo;
        PackageInfo packageInfo2;
        if (f476_a == null) {
            _c7 _c7Var3 = new _c7();
            f476_a = _c7Var3;
            _c7Var3.f454_f = Build.MANUFACTURER;
            f476_a.f455_g = Build.MODEL;
            f476_a.f457_i = Build.VERSION.RELEASE;
            _c7 _c7Var4 = f476_a;
            _c7Var4.f456_h = 1;
            try {
                iM465_a = _bo.m465_a(PtgAdSdk.getContext());
            } catch (Exception unused) {
                iM465_a = 0;
            }
            _c7Var4.f458_j = iM465_a;
            _c7 _c7Var5 = f476_a;
            PtgCustomController ptgCustomController2 = PtgAdSdk.getConfig().getPtgCustomController();
            if (ptgCustomController2 == null || ptgCustomController2.isCanUseCarrier()) {
                try {
                    simOperator = ((TelephonyManager) PtgAdSdk.getContext().getSystemService("phone")).getSimOperator();
                } catch (Exception unused2) {
                }
                if (!TextUtils.isEmpty(simOperator)) {
                    if ("46000".equals(simOperator) || "46002".equals(simOperator) || "46004".equals(simOperator) || "46007".equals(simOperator)) {
                        i = 1;
                    } else if ("46001".equals(simOperator) || "46006".equals(simOperator) || "46009".equals(simOperator)) {
                        i = 2;
                    } else if ("46003".equals(simOperator) || "46005".equals(simOperator) || "46011".equals(simOperator)) {
                        i = 3;
                    } else if ("46020".equals(simOperator)) {
                        i = 4;
                    }
                    _c7Var5.f459_k = i;
                    f476_a.f460_l = m498_d();
                    _c7 _c7Var6 = f476_a;
                    ptgCustomController = PtgAdSdk.getConfig().getPtgCustomController();
                    double longitude = 0.0d;
                    if (ptgCustomController == null || ptgCustomController.isAllowSDKObtainLocation()) {
                        try {
                            _dz _dzVar = new _dz();
                            _dzVar.f781_a = 0.0d;
                            _dzVar.f782_b = 0.0d;
                            _dzVar.f783_c = new Date().getTime() / 1000;
                            f476_a.f461_m = _dzVar;
                        } catch (Exception unused3) {
                        }
                    } else {
                        _dz _dzVar2 = new _dz();
                        AdLocation mediaLocation = ptgCustomController.getMediaLocation();
                        if (mediaLocation != null) {
                            _dzVar2.f781_a = mediaLocation.getLatitude();
                            longitude = mediaLocation.getLongitude();
                        } else {
                            _dzVar2.f781_a = 0.0d;
                        }
                        _dzVar2.f782_b = longitude;
                        _dzVar2.f783_c = new Date().getTime() / 1000;
                        f476_a.f461_m = _dzVar2;
                    }
                    _c7 _c7Var7 = f476_a;
                    _c7Var6.f461_m = _c7Var7.f461_m;
                    _c7Var7.f468_t = m498_d();
                    _c7 _c7Var8 = f476_a;
                    String str2 = null;
                    if (_mp.m973_e()) {
                        strValueOf = "";
                        _c7Var8.f471_w = strValueOf;
                        _c7 _c7Var9 = f476_a;
                        try {
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        if (_mp.m973_e()) {
                            str = PackageConstants.SERVICES_PACKAGE_APPMARKET;
                        } else {
                            String str3 = Build.MANUFACTURER;
                            if (str3.equalsIgnoreCase("vivo")) {
                                str = "com.bbk.appstore";
                            } else if (str3.equalsIgnoreCase("xiaomi")) {
                                str = "com.xiaomi.market";
                            } else {
                                if (str3.equalsIgnoreCase("oppo")) {
                                    PackageInfo packageInfo3 = PtgAdSdk.getContext().getPackageManager().getPackageInfo(Build.VERSION.SDK_INT >= 28 ? "com.heytap.market" : "com.oppo.market", 0);
                                    if (packageInfo3 != null) {
                                        strValueOf2 = String.valueOf(packageInfo3.versionCode);
                                        str2 = strValueOf2;
                                    }
                                } else {
                                    str2 = "";
                                }
                                if (str2 == null) {
                                    str2 = "";
                                }
                                _c7Var9.f472_x = str2;
                                _c7Var = f476_a;
                                if (_c7Var != null) {
                                    if (TextUtils.isEmpty(_a6.f225_b)) {
                                        try {
                                            Context context2 = PtgAdSdk.getContext();
                                            if (context2 != null) {
                                                _a6.f225_b = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionName;
                                            }
                                        } catch (Exception unused4) {
                                        }
                                    }
                                    _c7Var.f466_r = _a6.f225_b;
                                    if (TextUtils.isEmpty(_a6.f226_c)) {
                                        try {
                                            Context context3 = PtgAdSdk.getContext();
                                            if (context3 != null) {
                                                _a6.f226_c = String.valueOf(context3.getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionCode);
                                            }
                                        } catch (Exception unused5) {
                                        }
                                    }
                                    _c7Var.f467_s = _a6.f226_c;
                                    _c7Var.f464_p = _a6.m382_a();
                                    if (TextUtils.isEmpty(_a6.f227_d)) {
                                        try {
                                            Context context4 = PtgAdSdk.getContext();
                                            if (context4 != null) {
                                                _a6.f227_d = context4.getPackageName();
                                            }
                                        } catch (Exception unused6) {
                                        }
                                    }
                                    _c7Var.f465_q = _a6.f227_d;
                                }
                                _c7 _c7Var10 = f476_a;
                                if (PtgAdSdk.getContext() != null) {
                                    _on _onVar = new _on(_c7Var10);
                                    AtomicBoolean atomicBoolean = _op.f2286_a;
                                    Context context5 = PtgAdSdk.getContext();
                                    if (context5 != null && _op.f2287_b.get() <= 3 && _op.f2286_a.compareAndSet(false, true)) {
                                        C1976_d.m1230_b(new _oo(context5, _onVar));
                                    } else {
                                        _op.m1059_a(_onVar, "");
                                    }
                                }
                                _c7Var2 = f476_a;
                                context = PtgAdSdk.getContext();
                                if (context != null && _c7Var2 != null) {
                                    try {
                                        ScreenUtils.buildScreenInfo(context, _c7Var2);
                                        _c7Var2.f473_y = _cb.m502_a(context) ? 2 : 1;
                                    } catch (Exception unused7) {
                                    }
                                }
                                C1976_d.m1230_b(new _c8(f476_a));
                            }
                        }
                        packageInfo = PtgAdSdk.getContext().getPackageManager().getPackageInfo(str, 0);
                        if (packageInfo == null) {
                            if (str2 == null) {
                            }
                            _c7Var9.f472_x = str2;
                            _c7Var = f476_a;
                            if (_c7Var != null) {
                            }
                            _c7 _c7Var102 = f476_a;
                            if (PtgAdSdk.getContext() != null) {
                            }
                            _c7Var2 = f476_a;
                            context = PtgAdSdk.getContext();
                            if (context != null) {
                                ScreenUtils.buildScreenInfo(context, _c7Var2);
                                _c7Var2.f473_y = _cb.m502_a(context) ? 2 : 1;
                            }
                            C1976_d.m1230_b(new _c8(f476_a));
                        } else {
                            strValueOf2 = String.valueOf(packageInfo.versionCode);
                            str2 = strValueOf2;
                            if (str2 == null) {
                            }
                            _c7Var9.f472_x = str2;
                            _c7Var = f476_a;
                            if (_c7Var != null) {
                            }
                            _c7 _c7Var1022 = f476_a;
                            if (PtgAdSdk.getContext() != null) {
                            }
                            _c7Var2 = f476_a;
                            context = PtgAdSdk.getContext();
                            if (context != null) {
                            }
                            C1976_d.m1230_b(new _c8(f476_a));
                        }
                    } else {
                        try {
                            packageInfo2 = PtgAdSdk.getContext().getPackageManager().getPackageInfo("com.huawei.hwid", 0);
                        } catch (Exception unused8) {
                        }
                        if (packageInfo2 != null) {
                            strValueOf = String.valueOf(packageInfo2.versionCode);
                            if (strValueOf == null) {
                            }
                            _c7Var8.f471_w = strValueOf;
                            _c7 _c7Var92 = f476_a;
                            if (_mp.m973_e()) {
                            }
                            packageInfo = PtgAdSdk.getContext().getPackageManager().getPackageInfo(str, 0);
                            if (packageInfo == null) {
                            }
                        }
                        strValueOf = null;
                        if (strValueOf == null) {
                        }
                        _c7Var8.f471_w = strValueOf;
                        _c7 _c7Var922 = f476_a;
                        if (_mp.m973_e()) {
                        }
                        packageInfo = PtgAdSdk.getContext().getPackageManager().getPackageInfo(str, 0);
                        if (packageInfo == null) {
                        }
                    }
                }
                i = 0;
                _c7Var5.f459_k = i;
                f476_a.f460_l = m498_d();
                _c7 _c7Var62 = f476_a;
                ptgCustomController = PtgAdSdk.getConfig().getPtgCustomController();
                double longitude2 = 0.0d;
                if (ptgCustomController == null) {
                    _dz _dzVar3 = new _dz();
                    _dzVar3.f781_a = 0.0d;
                    _dzVar3.f782_b = 0.0d;
                    _dzVar3.f783_c = new Date().getTime() / 1000;
                    f476_a.f461_m = _dzVar3;
                    _c7 _c7Var72 = f476_a;
                    _c7Var62.f461_m = _c7Var72.f461_m;
                    _c7Var72.f468_t = m498_d();
                    _c7 _c7Var82 = f476_a;
                    String str22 = null;
                    if (_mp.m973_e()) {
                    }
                }
            } else {
                i = 0;
                _c7Var5.f459_k = i;
                f476_a.f460_l = m498_d();
                _c7 _c7Var622 = f476_a;
                ptgCustomController = PtgAdSdk.getConfig().getPtgCustomController();
                double longitude22 = 0.0d;
                if (ptgCustomController == null) {
                }
            }
        }
        if (TextUtils.isEmpty(f476_a.f469_u)) {
            _c7 _c7Var11 = f476_a;
            PtgCustomController ptgCustomController3 = PtgAdSdk.getConfig().getPtgCustomController();
            _c7Var11.f469_u = ptgCustomController3 != null ? ptgCustomController3.getAliBoot() : "";
        }
        if (TextUtils.isEmpty(f476_a.f470_v)) {
            _c7 _c7Var12 = f476_a;
            PtgCustomController ptgCustomController4 = PtgAdSdk.getConfig().getPtgCustomController();
            _c7Var12.f470_v = ptgCustomController4 != null ? ptgCustomController4.getAliUpdate() : "";
        }
        return f476_a;
    }

    /* JADX INFO: renamed from: _d */
    public static String m498_d() {
        PtgCustomController ptgCustomController = PtgAdSdk.getConfig().getPtgCustomController();
        if (ptgCustomController != null && !ptgCustomController.isCanUseCarrier()) {
            return "";
        }
        Context context = PtgAdSdk.getContext();
        if (TextUtils.isEmpty(_bo.f400_a) && System.currentTimeMillis() - _bo.f401_b >= 30000) {
            _bo.f401_b = System.currentTimeMillis();
            try {
                _bo.f400_a = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
            } catch (Exception unused) {
            }
        }
        return _bo.f400_a;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    /* JADX INFO: renamed from: _e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m499_e() {
        Integer num = f478_c;
        if (num != null) {
            return num.intValue();
        }
        try {
        } catch (Throwable unused) {
            String property = System.getProperty("os.arch");
            if (property == null || !property.contains("64")) {
            }
        }
        int i = Process.is64Bit() ? 64 : 32;
        f478_c = Integer.valueOf(i);
        return i;
    }

    /* JADX INFO: renamed from: _f */
    public static void m500_f() {
        AtomicBoolean atomicBoolean = f480_e;
        if (atomicBoolean.get()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        AtomicLong atomicLong = f481_f;
        if (jCurrentTimeMillis - atomicLong.get() < 10000) {
            return;
        }
        atomicBoolean.set(true);
        atomicLong.set(jCurrentTimeMillis);
        C1976_d.m1230_b(new RunnableC1480_b());
    }
}
