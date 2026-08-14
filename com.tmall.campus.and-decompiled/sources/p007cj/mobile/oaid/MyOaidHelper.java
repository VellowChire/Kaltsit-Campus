package p007cj.mobile.oaid;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p007cj.mobile.C1449_a;
import p007cj.mobile._a3;
import p007cj.mobile._a4;
import p007cj.mobile._bq;
import p007cj.mobile._br;
import p007cj.mobile._c3;
import p007cj.mobile._ca;
import p007cj.mobile._dv;
import p007cj.mobile._e1;
import p007cj.mobile._e3;
import p007cj.mobile._eg;
import p007cj.mobile._fk;
import p007cj.mobile._g0;
import p007cj.mobile._hj;
import p007cj.mobile._hk;
import p007cj.mobile._hm;
import p007cj.mobile._ib;
import p007cj.mobile._kj;
import p007cj.mobile._mv;
import p007cj.mobile._oz;
import p007cj.mobile._pd;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: loaded from: classes.dex */
public class MyOaidHelper {
    private static final long TIMEOUT_MS = 100;
    private static final AtomicBoolean GETTING_STATUS = new AtomicBoolean(false);
    private static final AtomicReference<_a4> CURRENT_LISTENER = new AtomicReference<>();
    private static final Handler MAIN_HANDLER = new Handler(Looper.getMainLooper());
    private static long startTime = 0;

    /* JADX INFO: renamed from: cj.mobile.oaid.MyOaidHelper$_a */
    public class RunnableC2645_a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            if (MyOaidHelper.GETTING_STATUS.get()) {
                MyOaidHelper.printD("[MyOaidHelper] OAID获取超时（100ms）");
                MyOaidHelper.GETTING_STATUS.set(false);
                MyOaidHelper.deliverResultSafely("");
                MyOaidHelper.CURRENT_LISTENER.set(null);
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.oaid.MyOaidHelper$_b */
    public class C2646_b implements _a4 {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ Runnable f4222_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ Context f4223_b;

        public C2646_b(RunnableC2645_a runnableC2645_a, Context context) {
            this.f4222_a = runnableC2645_a;
            this.f4223_b = context;
        }

        @Override // p007cj.mobile._a4
        /* JADX INFO: renamed from: _a */
        public final void mo379_a(String str) {
            String str2;
            MyOaidHelper.MAIN_HANDLER.removeCallbacks(this.f4222_a);
            if (MyOaidHelper.GETTING_STATUS.get()) {
                MyOaidHelper.GETTING_STATUS.set(false);
                MyOaidHelper.deliverResultSafely(str);
                MyOaidHelper.CURRENT_LISTENER.set(null);
                return;
            }
            MyOaidHelper.printD("[MyOaidHelper] OAID结果已处理过，忽略重复回调");
            long jCurrentTimeMillis = System.currentTimeMillis() - MyOaidHelper.startTime;
            MyOaidHelper.printD("[MyOaidHelper] OAID获取耗时: " + jCurrentTimeMillis + "ms");
            if (str == null || str.isEmpty()) {
                str2 = "[MyOaidHelper] 获取到的OAID为空";
            } else {
                MyOaidHelper.printD("[MyOaidHelper] 获取到OAID: " + str);
                if (jCurrentTimeMillis > 100) {
                    MyOaidHelper.printD("[MyOaidHelper] 获取耗时超过100ms，进行缓存操作");
                    MyOaidHelper.storeOaidToCache(this.f4223_b, str);
                    return;
                }
                str2 = "[MyOaidHelper] 获取耗时在100ms内，不进行缓存";
            }
            MyOaidHelper.printD(str2);
        }
    }

    /* JADX INFO: renamed from: cj.mobile.oaid.MyOaidHelper$_c */
    public class RunnableC2647_c implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _eg f4224_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ _a4 f4225_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ Runnable f4226_c;

        public RunnableC2647_c(_eg _egVar, C2646_b c2646_b, RunnableC2645_a runnableC2645_a) {
            this.f4224_a = _egVar;
            this.f4225_b = c2646_b;
            this.f4226_c = runnableC2645_a;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f4224_a.mo371_a(this.f4225_b);
            } catch (Throwable th) {
                StringBuilder sbM779_a = _ib.m779_a("[MyOaidHelper] 获取OAID异常: ");
                sbM779_a.append(th.getMessage());
                MyOaidHelper.printD(sbM779_a.toString());
                MyOaidHelper.MAIN_HANDLER.removeCallbacks(this.f4226_c);
                if (MyOaidHelper.GETTING_STATUS.get()) {
                    MyOaidHelper.GETTING_STATUS.set(false);
                    MyOaidHelper.deliverResultSafely("");
                    MyOaidHelper.CURRENT_LISTENER.set(null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.oaid.MyOaidHelper$_d */
    public class RunnableC2648_d implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _a4 f4227_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ String f4228_b;

        public RunnableC2648_d(_a4 _a4Var, String str) {
            this.f4227_a = _a4Var;
            this.f4228_b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f4227_a.mo379_a(this.f4228_b);
            } catch (Throwable th) {
                StringBuilder sbM779_a = _ib.m779_a("[MyOaidHelper] 回调监听器异常: ");
                sbM779_a.append(th.getMessage());
                MyOaidHelper.printD(sbM779_a.toString());
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.oaid.MyOaidHelper$_e */
    public class RunnableC2649_e implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ Context f4229_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ String f4230_b;

        public RunnableC2649_e(Context context, String str) {
            this.f4229_a = context;
            this.f4230_b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                _a3 _a3VarM378_a = _a3.m378_a();
                Context context = this.f4229_a;
                String str = this.f4230_b;
                _a3VarM378_a.getClass();
                _a3.f222_b = str;
                try {
                    _kj.m841_a(context, "ptg_ids_sp_oaid", str);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                MyOaidHelper.printD("[MyOaidHelper] OAID已存储到SP: " + this.f4230_b);
                _ca.m497_c().f449_a = this.f4230_b;
                MyOaidHelper.printD("[MyOaidHelper] OAID已设置到DeviceManager");
            } catch (Throwable th2) {
                StringBuilder sbM779_a = _ib.m779_a("[MyOaidHelper] 存储OAID到缓存异常: ");
                sbM779_a.append(th2.getMessage());
                MyOaidHelper.printD(sbM779_a.toString());
            }
        }
    }

    public static _eg createOaidGetter(Context context) {
        try {
            if (Build.BRAND.equalsIgnoreCase(RomHelper.MANUFACTURER_HONOR) && !(!TextUtils.isEmpty(_hk.m741_a(C3657a.f4932a)))) {
                _e3 _e3Var = new _e3(context);
                if (_e3Var.m593_a()) {
                    return _e3Var;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (!_hk.m744_c() && !(!TextUtils.isEmpty(_hk.m741_a(C3657a.f4932a)))) {
            if (_hk.m752_k()) {
                return new _oz(context);
            }
            if (!_hk.m750_i() && !_hk.m749_h()) {
                if (!_hk.m753_l() && !(!TextUtils.isEmpty(_hk.m741_a("ro.miui.ui.version.name"))) && !_hk.m743_b()) {
                    if (_hk.m751_j()) {
                        return new _mv(context);
                    }
                    if (_hk.m746_e()) {
                        return new _g0(context);
                    }
                    if (_hk.m748_g()) {
                        return new _hj(context);
                    }
                    if (_hk.m742_a()) {
                        return new C1449_a(context);
                    }
                    if (_hk.m745_d() || _hk.m747_f()) {
                        return new _fk(context);
                    }
                    try {
                        context.getPackageManager().getPackageInfo("com.coolpad.deviceidsupport", 0);
                        return new _bq(context);
                    } catch (Exception unused) {
                        if (_hk.m741_a("ro.odm.manufacturer").equalsIgnoreCase("PRIZE")) {
                            return new _br(context);
                        }
                        if (!TextUtils.isEmpty(_hk.m741_a("ro.build.freeme.label"))) {
                            return new _dv(context);
                        }
                    }
                }
                return new _pd(context);
            }
            return new _hm(context);
            return new _c3();
        }
        return new _e1(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void deliverResultSafely(String str) {
        _a4 _a4Var = CURRENT_LISTENER.get();
        if (_a4Var != null) {
            MAIN_HANDLER.post(new RunnableC2648_d(_a4Var, str));
        }
    }

    private static String getManufacturer() {
        return Build.MANUFACTURER.toUpperCase();
    }

    public static void getOAid(Context context, _a4 _a4Var) {
        try {
            printD("[MyOaidHelper] manufacturer = " + getManufacturer().toUpperCase());
            createOaidGetter(context).mo371_a(_a4Var);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void printD(String str) {
    }

    public static void safeGetOAid(Context context, _a4 _a4Var) {
        AtomicBoolean atomicBoolean = GETTING_STATUS;
        if (atomicBoolean.get()) {
            printD("[MyOaidHelper] OAID正在获取中，忽略重复请求");
            return;
        }
        atomicBoolean.set(true);
        CURRENT_LISTENER.set(_a4Var);
        startTime = System.currentTimeMillis();
        RunnableC2645_a runnableC2645_a = new RunnableC2645_a();
        MAIN_HANDLER.postDelayed(runnableC2645_a, 100L);
        try {
            printD("[MyOaidHelper] manufacturer = " + getManufacturer().toUpperCase());
            C1976_d.m1230_b(new RunnableC2647_c(createOaidGetter(context), new C2646_b(runnableC2645_a, context), runnableC2645_a));
        } catch (Throwable th) {
            StringBuilder sbM779_a = _ib.m779_a("[MyOaidHelper] 初始化OAID获取器异常: ");
            sbM779_a.append(th.getMessage());
            printD(sbM779_a.toString());
            MAIN_HANDLER.removeCallbacks(runnableC2645_a);
            GETTING_STATUS.set(false);
            deliverResultSafely("");
            CURRENT_LISTENER.set(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void storeOaidToCache(Context context, String str) {
        if (context == null || str == null || str.isEmpty()) {
            return;
        }
        C1976_d.m1230_b(new RunnableC2649_e(context, str));
    }
}
