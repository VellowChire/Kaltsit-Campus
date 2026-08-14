package p007cj.mobile.oaid;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile._a3;
import p007cj.mobile._a4;
import p007cj.mobile._c7;
import p007cj.mobile._ca;
import p007cj.mobile._dw;
import p007cj.mobile._g6;
import p007cj.mobile._kj;
import p007cj.mobile._mw;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.interf.PtgCustomController;
import p007cj.mobile.adsdk.lib.utils.C1976_d;

/* JADX INFO: loaded from: classes.dex */
public class OaidManager {
    public static final String TAG = "OaidHelperTag";
    private static final AtomicBoolean isRequstedOaid = new AtomicBoolean(false);

    /* JADX INFO: renamed from: cj.mobile.oaid.OaidManager$_a */
    public class C2650_a implements _a4 {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ long f4231_a;

        public C2650_a(long j) {
            this.f4231_a = j;
        }

        @Override // p007cj.mobile._a4
        /* JADX INFO: renamed from: _a */
        public final void mo379_a(String str) {
            OaidManager.printD("[GMSADIDHelper] gaid = " + str + "，cost = " + (System.currentTimeMillis() - this.f4231_a));
            _a3 _a3VarM378_a = _a3.m378_a();
            Context context = PtgAdSdk.getContext();
            _a3VarM378_a.getClass();
            _a3.f223_c = str;
            try {
                _kj.m841_a(context, "ptg_ids_sp_gaid", str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            _ca.m497_c().f450_b = str;
        }
    }

    /* JADX INFO: renamed from: cj.mobile.oaid.OaidManager$_b */
    public class RunnableC2651_b implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ Context f4232_a;

        /* JADX INFO: renamed from: cj.mobile.oaid.OaidManager$_b$_a */
        public class _a implements _a4 {

            /* JADX INFO: renamed from: _a */
            public final /* synthetic */ long f4233_a;

            /* JADX INFO: renamed from: cj.mobile.oaid.OaidManager$_b$_a$_a, reason: collision with other inner class name */
            public class C25874_a implements _a4 {
                public C25874_a() {
                }

                @Override // p007cj.mobile._a4
                /* JADX INFO: renamed from: _a */
                public final void mo379_a(String str) {
                    OaidManager.printD("[MsaOaidHelper] oaid = " + str + "，cost = " + (System.currentTimeMillis() - _a.this.f4233_a));
                    if (TextUtils.isEmpty(str)) {
                        str = OaidManager.getMediaOaid();
                    }
                    OaidManager.oaidCallback(str);
                    _a3 _a3VarM378_a = _a3.m378_a();
                    Context context = RunnableC2651_b.this.f4232_a;
                    _a3VarM378_a.getClass();
                    _a3.f222_b = str;
                    try {
                        _kj.m841_a(context, "ptg_ids_sp_oaid", str);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }

            public _a(long j) {
                this.f4233_a = j;
            }

            @Override // p007cj.mobile._a4
            /* JADX INFO: renamed from: _a */
            public final void mo379_a(String str) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        OaidManager.printD("[OaidHelper] oaid为空, 尝试[MsaOaidHelper]方式获取oaid");
                        _g6.m703_a(RunnableC2651_b.this.f4232_a, new C25874_a());
                    } else {
                        OaidManager.printD("[OaidHelper] oaid = " + str + "，cost = " + (System.currentTimeMillis() - this.f4233_a));
                        OaidManager.oaidCallback(str);
                        _a3 _a3VarM378_a = _a3.m378_a();
                        Context context = RunnableC2651_b.this.f4232_a;
                        _a3VarM378_a.getClass();
                        _a3.f222_b = str;
                        try {
                            _kj.m841_a(context, "ptg_ids_sp_oaid", str);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }

        /* JADX INFO: renamed from: cj.mobile.oaid.OaidManager$_b$_b */
        public class _b implements _a4 {

            /* JADX INFO: renamed from: _a */
            public final /* synthetic */ long f4236_a;

            public _b(long j) {
                this.f4236_a = j;
            }

            @Override // p007cj.mobile._a4
            /* JADX INFO: renamed from: _a */
            public final void mo379_a(String str) {
                OaidManager.printD("[GMSADIDHelper] gaid = " + str + "，cost = " + (System.currentTimeMillis() - this.f4236_a));
                OaidManager.gaidCallback(str);
                _a3 _a3VarM378_a = _a3.m378_a();
                Context context = RunnableC2651_b.this.f4232_a;
                _a3VarM378_a.getClass();
                _a3.f223_c = str;
                try {
                    _kj.m841_a(context, "ptg_ids_sp_gaid", str);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        public RunnableC2651_b(Context context) {
            this.f4232_a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String strM849_d;
            String str;
            String strM849_d2 = "";
            if (OaidManager.canGetOaid()) {
                try {
                    _a3 _a3VarM378_a = _a3.m378_a();
                    Context context = this.f4232_a;
                    _a3VarM378_a.getClass();
                    if (TextUtils.isEmpty(_a3.f222_b)) {
                        try {
                            strM849_d = _kj.m849_d(context, "ptg_ids_sp_oaid");
                        } catch (Throwable th) {
                            th.printStackTrace();
                            strM849_d = "";
                        }
                        _a3.f222_b = strM849_d;
                    } else {
                        strM849_d = _a3.f222_b;
                    }
                    if (!TextUtils.isEmpty(strM849_d)) {
                        OaidManager.oaidCallback(strM849_d);
                    }
                    if (TextUtils.isEmpty(strM849_d)) {
                        String mediaOaid = OaidManager.getMediaOaid();
                        if (!TextUtils.isEmpty(mediaOaid)) {
                            OaidManager.oaidCallback(mediaOaid);
                        }
                    }
                    OaidManager.printD("[OaidHelper] 获取oaid");
                    MyOaidHelper.getOAid(this.f4232_a, new _a(System.currentTimeMillis()));
                } catch (Exception unused) {
                }
            } else {
                OaidManager.oaidCallback("");
            }
            try {
                _a3 _a3VarM378_a2 = _a3.m378_a();
                Context context2 = this.f4232_a;
                _a3VarM378_a2.getClass();
                if (TextUtils.isEmpty(_a3.f223_c)) {
                    try {
                        strM849_d2 = _kj.m849_d(context2, "ptg_ids_sp_gaid");
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    _a3.f223_c = strM849_d2;
                    str = strM849_d2;
                } else {
                    str = _a3.f223_c;
                }
                if (!TextUtils.isEmpty(str)) {
                    OaidManager.gaidCallback(str);
                }
                new _dw(this.f4232_a).mo371_a(new _b(System.currentTimeMillis()));
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.oaid.OaidManager$_c */
    public class C2652_c implements _a4 {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ Context f4238_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ _a4 f4239_b;

        /* JADX INFO: renamed from: cj.mobile.oaid.OaidManager$_c$_a */
        public class _a implements _a4 {
            public _a() {
            }

            @Override // p007cj.mobile._a4
            /* JADX INFO: renamed from: _a */
            public final void mo379_a(String str) {
                _a3 _a3VarM378_a = _a3.m378_a();
                Context context = C2652_c.this.f4238_a;
                _a3VarM378_a.getClass();
                _a3.f222_b = str;
                try {
                    _kj.m841_a(context, "ptg_ids_sp_oaid", str);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                C2652_c.this.f4239_b.mo379_a(str);
            }
        }

        public C2652_c(Context context, _a4 _a4Var) {
            this.f4238_a = context;
            this.f4239_b = _a4Var;
        }

        @Override // p007cj.mobile._a4
        /* JADX INFO: renamed from: _a */
        public final void mo379_a(String str) {
            if (TextUtils.isEmpty(str)) {
                _g6.m703_a(this.f4238_a, new _a());
                return;
            }
            _a3 _a3VarM378_a = _a3.m378_a();
            Context context = this.f4238_a;
            _a3VarM378_a.getClass();
            _a3.f222_b = str;
            try {
                _kj.m841_a(context, "ptg_ids_sp_oaid", str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            this.f4239_b.mo379_a(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean canGetOaid() {
        return Build.VERSION.SDK_INT > 28;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void gaidCallback(String str) {
        _c7 _c7Var = _mw.f2030_a;
        if (_c7Var != null) {
            _c7Var.f450_b = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getMediaOaid() {
        PtgCustomController ptgCustomController = PtgAdSdk.getConfig().getPtgCustomController();
        return ptgCustomController != null ? ptgCustomController.getMediaDeviceOaId() : "";
    }

    public static void getOaidAsync(Context context, _a4 _a4Var) {
        String strM849_d;
        if (_a4Var == null) {
            return;
        }
        if (!canGetOaid()) {
            _a4Var.mo379_a("");
            return;
        }
        PtgCustomController ptgCustomController = PtgAdSdk.getConfig().getPtgCustomController();
        if (ptgCustomController != null && !ptgCustomController.isAllowSDKObtainOaId()) {
            _a4Var.mo379_a(ptgCustomController.getMediaDeviceOaId());
            return;
        }
        _a3.m378_a().getClass();
        if (TextUtils.isEmpty(_a3.f222_b)) {
            try {
                strM849_d = _kj.m849_d(context, "ptg_ids_sp_oaid");
            } catch (Throwable th) {
                th.printStackTrace();
                strM849_d = "";
            }
            _a3.f222_b = strM849_d;
        } else {
            strM849_d = _a3.f222_b;
        }
        if (!TextUtils.isEmpty(strM849_d)) {
            _a4Var.mo379_a(strM849_d);
            return;
        }
        AtomicBoolean atomicBoolean = isRequstedOaid;
        if (!atomicBoolean.get()) {
            try {
                atomicBoolean.compareAndSet(false, true);
                MyOaidHelper.safeGetOAid(context, new C2652_c(context, _a4Var));
                return;
            } catch (Exception unused) {
            }
        }
        _a4Var.mo379_a("");
    }

    public static synchronized void init(Context context) {
        C1976_d.m1230_b(new RunnableC2651_b(context));
    }

    public static void initGaid() {
        try {
            new _dw(PtgAdSdk.getContext()).mo371_a(new C2650_a(System.currentTimeMillis()));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void oaidCallback(String str) {
        _c7 _c7Var = _mw.f2030_a;
        if (_c7Var != null) {
            _c7Var.f449_a = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void printD(String str) {
    }
}
