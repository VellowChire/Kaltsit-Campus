package com.smartdigimkt.p1440y2;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p157m.C4902f;
import com.smartdigimkt.p1291a4.C17488a;
import com.smartdigimkt.p1298b4.C17560a;
import com.smartdigimkt.p1300c.AbstractC17571i;
import com.smartdigimkt.p1311d3.C17722m;
import com.smartdigimkt.p1311d3.RunnableC17719j;
import com.smartdigimkt.p1312d4.C17723a;
import com.smartdigimkt.p1318e3.C17794a;
import com.smartdigimkt.p1318e3.C17795b;
import com.smartdigimkt.p1319e4.C17798b;
import com.smartdigimkt.p1319e4.RunnableC17797a;
import com.smartdigimkt.p1350j4.C18114f;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1399r4.C18806c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1441y3.C19233c;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import com.smartdigimkt.p1442y4.C19241e;
import com.smartdigimkt.sdk.api.IDlHandler;
import com.smartdigimkt.sdk.api.IExHandler;
import com.smartdigimkt.sdk.api.IOdHandler;
import com.smartdigimkt.sdk.api.SDMDebuggerConfig;
import com.smartdigimkt.sdk.api.SDMInitConfig;
import com.smartdigimkt.sdk.api.SDMSDK;
import com.smartdigimkt.sdk.core.bridge.entity.AppInfoEntity;
import java.io.File;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.smartdigimkt.y2.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C19229g {

    /* JADX INFO: renamed from: L */
    public static volatile C19229g f70852L;

    /* JADX INFO: renamed from: M */
    public static final Object f70853M = new Object();

    /* JADX INFO: renamed from: N */
    public static final Object f70854N = new Object();

    /* JADX INFO: renamed from: A */
    public String f70855A;

    /* JADX INFO: renamed from: B */
    public SDMDebuggerConfig f70856B;

    /* JADX INFO: renamed from: C */
    public boolean f70857C;

    /* JADX INFO: renamed from: H */
    public C19228f f70862H;

    /* JADX INFO: renamed from: a */
    public String f70866a;

    /* JADX INFO: renamed from: b */
    public String f70867b;

    /* JADX INFO: renamed from: c */
    public volatile Context f70868c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f70869d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f70870e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f70871f;

    /* JADX INFO: renamed from: g */
    public volatile SDMInitConfig f70872g;

    /* JADX INFO: renamed from: h */
    public String f70873h;

    /* JADX INFO: renamed from: l */
    public volatile boolean f70877l;

    /* JADX INFO: renamed from: n */
    public long f70879n;

    /* JADX INFO: renamed from: p */
    public volatile C18114f f70881p;

    /* JADX INFO: renamed from: v */
    public volatile String f70887v;

    /* JADX INFO: renamed from: w */
    public volatile String f70888w;

    /* JADX INFO: renamed from: x */
    public volatile String f70889x;

    /* JADX INFO: renamed from: y */
    public volatile String f70890y;

    /* JADX INFO: renamed from: i */
    public String f70874i = "";

    /* JADX INFO: renamed from: j */
    public String f70875j = "";

    /* JADX INFO: renamed from: k */
    public final ConcurrentHashMap f70876k = new ConcurrentHashMap();

    /* JADX INFO: renamed from: m */
    public long f70878m = 0;

    /* JADX INFO: renamed from: o */
    public long f70880o = 0;

    /* JADX INFO: renamed from: u */
    public boolean f70886u = false;

    /* JADX INFO: renamed from: D */
    public boolean f70858D = false;

    /* JADX INFO: renamed from: E */
    public boolean f70859E = false;

    /* JADX INFO: renamed from: G */
    public final Object f70861G = new Object();

    /* JADX INFO: renamed from: I */
    public final AtomicBoolean f70863I = new AtomicBoolean(false);

    /* JADX INFO: renamed from: J */
    public volatile String f70864J = "";

    /* JADX INFO: renamed from: K */
    public volatile long f70865K = 0;

    /* JADX INFO: renamed from: q */
    public final C17723a f70882q = new C17723a();

    /* JADX INFO: renamed from: r */
    public final C17488a f70883r = new C17488a();

    /* JADX INFO: renamed from: s */
    public final C17560a f70884s = new C17560a();

    /* JADX INFO: renamed from: t */
    public final C17798b f70885t = new C17798b();

    /* JADX INFO: renamed from: F */
    public final ConcurrentHashMap f70860F = new ConcurrentHashMap();

    /* JADX INFO: renamed from: z */
    public final String f70891z = AbstractC17571i.m76523a(new StringBuilder(), File.separator, "sdm.test");

    /* JADX INFO: renamed from: a */
    public static void m78210a(C19229g c19229g, Context context) {
        c19229g.getClass();
        long jM78363a = AbstractC19261y.m78363a(context, "sdm_adx_rp_sdk", C4570t.a.f11854z);
        c19229g.f70878m = jM78363a;
        if (jM78363a == 0) {
            long j = c19229g.f70879n;
            c19229g.f70878m = j;
            AbstractC19261y.m78364a(context, "sdm_adx_rp_sdk", C4570t.a.f11854z, j);
        }
        Date date = new Date(c19229g.f70879n);
        long time = new Date(date.getYear(), date.getMonth(), date.getDate()).getTime();
        Date date2 = new Date(c19229g.f70878m);
        c19229g.f70880o = ((time - new Date(date2.getYear(), date2.getMonth(), date2.getDate()).getTime()) / 86400000) + 1;
    }

    /* JADX INFO: renamed from: c */
    public static void m78212c(C19229g c19229g) {
        Context context = c19229g.f70868c;
        try {
            AbstractC19244h.m78262a(c19229g.f70876k);
            AbstractC19244h.m78307w(context);
            C17795b c17795bM78226e = m78213f().m78226e();
            if (c17795bM78226e != null) {
                c17795bM78226e.initDeviceInfo(context);
            }
            AbstractC19244h.m78275g(context);
            AbstractC19244h.m78292p();
            AbstractC19244h.m78302u();
            AbstractC19244h.m78293p(context);
            AbstractC19244h.m78305v(context);
            AbstractC19244h.m78303u(context);
            AbstractC19244h.m78310y(context);
            AbstractC19244h.m78301t();
            AbstractC19244h.m78304v();
            AbstractC19244h.m78260a(context);
            AbstractC19244h.m78287m(context);
            AbstractC19244h.m78289n(context);
            AbstractC19244h.m78311y();
            m78213f().getClass();
            C17722m c17722mM76626b = C17722m.m76626b();
            C19241e c19241e = new C19241e();
            c17722mM76626b.getClass();
            C19202e.m78157a().m78163a(new RunnableC17719j(c17722mM76626b, context, c19241e), 0L, 17);
            AbstractC19244h.m78308x(context);
            AbstractC19244h.m78300t(context);
            AbstractC19244h.m78270e(context);
            AbstractC19244h.m78276h(context);
            try {
                String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
                char[] cArr = AbstractC19247k.f70998a;
                if (simOperator != null && simOperator.length() > 0 && simOperator.length() > 3) {
                    AbstractC19244h.f70990u = simOperator.substring(0, 3);
                    AbstractC19244h.f70992v = simOperator.substring(3, simOperator.length());
                }
            } catch (Throwable unused) {
            }
            AbstractC19244h.m78254B();
            AbstractC19244h.m78290o();
            AbstractC19244h.m78306w();
            AbstractC19244h.m78283k(context);
            AbstractC19244h.m78285l(context);
            if (!AbstractC19244h.m78265b(C4902f.f15142aR) && AbstractC19244h.f70936M == null) {
                AbstractC19244h.f70936M = AbstractC19247k.m78335b() ? "1" : "0";
            }
            AbstractC19244h.m78286m();
            AbstractC19244h.m78284l();
            AbstractC19244h.m78288n();
            AbstractC19244h.m78281j();
            AbstractC19244h.m78269d();
            AbstractC19244h.m78274g();
            AbstractC19244h.m78277h();
            AbstractC19244h.m78271e();
            AbstractC19244h.m78279i();
            AbstractC19244h.m78282k();
            AbstractC19244h.m78273f();
            if (!AbstractC19244h.m78257E() && AbstractC19244h.f70948Y == null) {
                try {
                    AbstractC19244h.f70948Y = String.valueOf(1);
                } catch (Throwable unused2) {
                    AbstractC19244h.f70948Y = "";
                }
            }
            AbstractC19244h.m78266c();
        } catch (Exception unused3) {
        }
    }

    /* JADX INFO: renamed from: f */
    public static C19229g m78213f() {
        if (f70852L == null) {
            synchronized (C19229g.class) {
                try {
                    if (f70852L == null) {
                        f70852L = new C19229g();
                    }
                } finally {
                }
            }
        }
        return f70852L;
    }

    /* JADX INFO: renamed from: b */
    public final String m78222b() {
        if (TextUtils.isEmpty(this.f70867b)) {
            this.f70867b = AbstractC19261y.m78366b(this.f70868c, "sdm_adx_rp_sdk", "sdm_adx_rp_appkey");
        }
        if (!TextUtils.isEmpty(this.f70867b)) {
            return this.f70867b;
        }
        AppInfoEntity appInfoEntity = AbstractC19244h.f70959e0;
        if (appInfoEntity != null) {
            String mediationAppKey = appInfoEntity.getMediationAppKey();
            if (!TextUtils.isEmpty(mediationAppKey)) {
                return mediationAppKey;
            }
        }
        return this.f70867b;
    }

    /* JADX INFO: renamed from: d */
    public final Context m78225d() {
        if (this.f70868c != null) {
            return this.f70868c;
        }
        try {
            Object objInvoke = Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
            if (objInvoke instanceof Application) {
                this.f70868c = ((Application) objInvoke).getApplicationContext();
            }
        } catch (Throwable unused) {
        }
        return this.f70868c;
    }

    /* JADX INFO: renamed from: e */
    public final C17795b m78226e() {
        IExHandler iExHandler;
        IDlHandler iDlHandler;
        C17488a c17488a = this.f70883r;
        if (c17488a.f65025a) {
            return c17488a.f65027c;
        }
        synchronized (c17488a.f65026b) {
            if (c17488a.f65025a) {
                return c17488a.f65027c;
            }
            IOdHandler iOdHandler = null;
            try {
                iExHandler = (IExHandler) AbstractC19247k.m78324a(IExHandler.class, "com.smartdigimkt.pd.ExHandler");
            } catch (Throwable unused) {
                iExHandler = null;
            }
            try {
                iDlHandler = (IDlHandler) AbstractC19247k.m78324a(IDlHandler.class, "com.smartdigimkt.dlpd.DlHandler");
            } catch (Throwable unused2) {
                iDlHandler = null;
            }
            try {
                iOdHandler = (IOdHandler) AbstractC19247k.m78324a(IOdHandler.class, "com.smartdigimkt.odpd.OdHandler");
            } catch (Throwable unused3) {
            }
            if (iExHandler != null || iDlHandler != null || iOdHandler != null) {
                Objects.toString(iExHandler);
                Objects.toString(iDlHandler);
                Objects.toString(iOdHandler);
                c17488a.f65027c = new C17795b(iExHandler, iDlHandler, iOdHandler);
            }
            c17488a.f65025a = true;
            return c17488a.f65027c;
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m78227g() {
        try {
            if (TextUtils.isEmpty(this.f70887v)) {
                m78218a(m78225d(), m78214a());
            }
        } catch (Exception unused) {
        }
        return this.f70887v;
    }

    /* JADX INFO: renamed from: h */
    public final String m78228h() {
        if (TextUtils.isEmpty(this.f70889x)) {
            this.f70889x = AbstractC19261y.m78366b(this.f70868c, C4570t.b.f11861g, C4570t.a.f11814B);
        }
        return this.f70889x;
    }

    /* JADX INFO: renamed from: i */
    public final String m78229i() {
        if (TextUtils.isEmpty(this.f70888w)) {
            this.f70888w = AbstractC19261y.m78366b(this.f70868c, "sdm_adx_rp_sdk", C4570t.a.f11851w);
        }
        return this.f70888w;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m78230j() {
        return this.f70857C && this.f70856B != null;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m78231k() {
        return this.f70858D || this.f70859E;
    }

    /* JADX INFO: renamed from: l */
    public final void m78232l() {
        synchronized (f70853M) {
            try {
                if (this.f70871f) {
                    return;
                }
                this.f70871f = true;
                this.f70886u = AbstractC19247k.m78335b();
                C19202e.m78157a().m78163a(new RunnableC19226d(this), 0L, 7);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m78223b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String str2 = (String) this.f70860F.get(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        String strM78314b = (String) this.f70860F.get(str);
        if (TextUtils.isEmpty(strM78314b)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            strM78314b = AbstractC19245i.m78314b(str + m78227g());
            try {
                this.f70860F.put(str, strM78314b);
            } catch (Exception unused) {
            }
            String str3 = jCurrentTimeMillis + "";
            C18240c c18240c = new C18240c(null, null);
            c18240c.f67763a = "3000004";
            c18240c.f67765c = str;
            c18240c.f67774l = "2";
            c18240c.f67775m = null;
            c18240c.f67776n = str3;
            AbstractC19029h.m77931a(c18240c);
        }
        return strM78314b;
    }

    /* JADX INFO: renamed from: a */
    public final void m78217a(Context context, SDMInitConfig sDMInitConfig) {
        Objects.toString(context);
        Objects.toString(sDMInitConfig);
        synchronized (f70853M) {
            if (context != null) {
                try {
                    if (context instanceof Activity) {
                        this.f70868c = context.getApplicationContext();
                    } else {
                        this.f70868c = context;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (context == null) {
                return;
            }
            if (sDMInitConfig == null) {
                return;
            }
            if (this.f70869d) {
                return;
            }
            this.f70869d = true;
            this.f70872g = sDMInitConfig;
            if (context instanceof Application) {
                C19233c.m78233a().m78241a((Application) context);
            }
            this.f70879n = System.currentTimeMillis();
            String appId = sDMInitConfig.getAppId();
            String appKey = sDMInitConfig.getAppKey();
            this.f70873h = sDMInitConfig.getBundleName();
            this.f70875j = sDMInitConfig.getSystemDevFrameworkType();
            this.f70856B = sDMInitConfig.getDebuggerConfig();
            try {
                Map<String, Object> extraMap = sDMInitConfig.getExtraMap();
                if (extraMap != null) {
                    this.f70876k.clear();
                    for (Map.Entry<String, Object> entry : extraMap.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (key != null && value != null) {
                            this.f70876k.put(key, value);
                        }
                    }
                }
            } catch (Throwable th2) {
                Log.e("sdm_context", "init() >>> extraMap putAll error.", th2);
            }
            this.f70866a = appId;
            this.f70867b = appKey;
            C19202e.m78157a().m78163a(new RunnableC19224b(this, appId, appKey, context), 0L, 7);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m78211b(C19229g c19229g) {
        Context contextM78225d = c19229g.m78225d();
        if (contextM78225d != null) {
            try {
                C19228f c19228f = c19229g.f70862H;
                if (c19228f != null) {
                    contextM78225d.unregisterReceiver(c19228f);
                    C17794a c17794aM76777a = C17794a.m76777a(contextM78225d);
                    C19228f c19228f2 = c19229g.f70862H;
                    c17794aM76777a.getClass();
                    try {
                        try {
                            LocalBroadcastManager.getInstance(c17794aM76777a.f65891a).unregisterReceiver(c19228f2);
                        } catch (Throwable unused) {
                            LocalBroadcastManager.getInstance(c17794aM76777a.f65891a).unregisterReceiver(c19228f2);
                        }
                    } catch (Throwable unused2) {
                    }
                }
                c19229g.f70862H = null;
            } catch (Throwable unused3) {
            }
            try {
                c19229g.f70862H = new C19228f(c19229g);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                contextM78225d.registerReceiver(c19229g.f70862H, intentFilter);
                C17794a.m76777a(contextM78225d).m76778a(c19229g.f70862H, intentFilter);
            } catch (Throwable unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m78220a(SDMSDK.InitCallBack initCallBack, String str) {
        if (initCallBack == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            initCallBack.fail(str);
            return;
        }
        String str2 = this.f70885t.f65904c;
        if (!TextUtils.isEmpty(str2)) {
            initCallBack.fail(str2);
        } else {
            initCallBack.success();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m78219a(SDMSDK.InitCallBack initCallBack) {
        synchronized (f70853M) {
            try {
                if (!this.f70869d) {
                    m78220a(initCallBack, "Please call init method first.");
                    return;
                }
                if (this.f70868c == null) {
                    m78220a(initCallBack, "The context can not be null or empty.");
                    return;
                }
                if (this.f70872g == null) {
                    m78220a(initCallBack, "The sdmInitConfig can not be null or empty.");
                    return;
                }
                if (TextUtils.isEmpty(this.f70866a)) {
                    m78220a(initCallBack, "The appId can not be null or empty.");
                    return;
                }
                if (TextUtils.isEmpty(this.f70867b)) {
                    m78220a(initCallBack, "The appKey can not be null or empty.");
                    return;
                }
                if (this.f70870e) {
                    m78220a(initCallBack, "");
                    return;
                }
                Context context = this.f70868c;
                Map<String, Object> extraMap = this.f70872g.getExtraMap();
                C19225c c19225c = new C19225c(this, initCallBack);
                C17798b c17798b = this.f70885t;
                if (c17798b.f65904c != null) {
                    if (TextUtils.isEmpty(c17798b.f65904c)) {
                        c19225c.onValidationSucceed();
                    } else {
                        c19225c.onValidationFail(c17798b.f65904c);
                    }
                } else {
                    C19202e.m78157a().m78165c(new RunnableC17797a(c17798b, c19225c, extraMap, context));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m78224c() {
        if (TextUtils.isEmpty(this.f70890y)) {
            this.f70890y = AbstractC19261y.m78366b(this.f70868c, C4570t.b.f11861g, C4570t.a.f11815C);
        }
        return this.f70890y;
    }

    /* JADX INFO: renamed from: a */
    public final String m78214a() {
        if (TextUtils.isEmpty(this.f70866a)) {
            this.f70866a = AbstractC19261y.m78366b(this.f70868c, "sdm_adx_rp_sdk", "sdm_adx_rp_appid");
        }
        if (!TextUtils.isEmpty(this.f70866a)) {
            return this.f70866a;
        }
        AppInfoEntity appInfoEntity = AbstractC19244h.f70959e0;
        if (appInfoEntity != null) {
            String mediationAppId = appInfoEntity.getMediationAppId();
            if (!TextUtils.isEmpty(mediationAppId)) {
                return mediationAppId;
            }
        }
        return this.f70866a;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m78221a(String str) {
        C17723a c17723a = this.f70882q;
        return c17723a != null && c17723a.f65608a.contains(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m78215a(Context context) {
        if (context != null && this.f70868c == null) {
            this.f70868c = context;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m78209a(C19229g c19229g) {
        boolean zExists = false;
        if (c19229g.f70868c != null) {
            try {
                zExists = new File(c19229g.f70868c.getExternalFilesDir(null), c19229g.f70891z).exists();
                if (!zExists) {
                    zExists = new File(c19229g.f70868c.getFilesDir(), c19229g.f70891z).exists();
                }
            } catch (Throwable unused) {
            }
        }
        c19229g.f70858D = zExists;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0080  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m78216a(Context context, SDMDebuggerConfig sDMDebuggerConfig) {
        C17795b c17795bM78226e;
        boolean z;
        if (context == null) {
            if (m78231k()) {
                Log.e("sdm_context", "setDebuggerConfig fail, because context is null.");
                return;
            }
            return;
        }
        if (sDMDebuggerConfig == null) {
            if (m78231k()) {
                Log.i("sdm_context", "debugConfig is null not in debug mode.");
                return;
            }
            return;
        }
        if (this.f70868c == null) {
            C19229g c19229gM78213f = m78213f();
            Context applicationContext = context.getApplicationContext();
            c19229gM78213f.getClass();
            if (applicationContext != null) {
                if (applicationContext instanceof Activity) {
                    c19229gM78213f.f70868c = applicationContext.getApplicationContext();
                } else {
                    c19229gM78213f.f70868c = applicationContext;
                }
            }
        }
        this.f70855A = sDMDebuggerConfig.getDeviceId();
        this.f70856B = sDMDebuggerConfig;
        String strM78260a = AbstractC19244h.m78260a(context);
        if (TextUtils.isEmpty(strM78260a) || !strM78260a.equals(this.f70855A)) {
            String strM78294q = AbstractC19244h.m78294q();
            z = (!TextUtils.isEmpty(strM78294q) && strM78294q.equals(this.f70855A)) || ((c17795bM78226e = m78213f().m78226e()) != null && c17795bM78226e.checkDebuggerDevice(context, this.f70855A));
        }
        this.f70857C = z;
        if (TextUtils.isEmpty(this.f70855A)) {
            if (m78231k()) {
                Log.e("sdm_context", "Setting Debugger's device fail, because deviceId is empty.");
            }
            this.f70857C = false;
        } else {
            if (this.f70857C) {
                if (m78231k()) {
                    Log.i("sdm_context", "Setting Debugger's device success.");
                }
                if (this.f70856B == null || !m78231k()) {
                    return;
                }
                Log.i("sdm_context", "Debugger config is in effect now.");
                return;
            }
            if (m78231k()) {
                Log.e("sdm_context", "The incoming device id does not match the current device id, and the debugger mode cannot take effect.");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m78218a(Context context, String str) {
        boolean z;
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = c19181aM78058a.f70678r;
        synchronized (this.f70861G) {
            try {
                if (this.f70865K == 0) {
                    this.f70865K = AbstractC19261y.m78363a(this.f70868c, "sdm_adx_rp_sdk", C4570t.a.f11850v);
                }
                if (Math.max(0L, jCurrentTimeMillis - this.f70865K) > j) {
                    this.f70887v = AbstractC19245i.m78314b(str + jCurrentTimeMillis);
                    this.f70865K = jCurrentTimeMillis;
                    z = true;
                } else {
                    z = false;
                }
            } finally {
            }
        }
        if (z) {
            this.f70860F.clear();
            HashMap map = new HashMap();
            map.put(C4570t.a.f11848t, this.f70887v);
            map.put(C4570t.a.f11850v, Long.valueOf(jCurrentTimeMillis));
            if (context != null) {
                try {
                    C18806c.m77581a().m77582a(context, "sdm_adx_rp_sdk").mo77579a(map);
                } catch (Throwable unused) {
                }
            }
            C18240c c18240c = new C18240c(null, null);
            c18240c.f67763a = "3000004";
            c18240c.f67765c = null;
            c18240c.f67774l = "1";
            c18240c.f67775m = null;
            c18240c.f67776n = jCurrentTimeMillis + "";
            AbstractC19029h.m77931a(c18240c);
            return;
        }
        if (TextUtils.isEmpty(this.f70887v)) {
            synchronized (this.f70861G) {
                try {
                    if (TextUtils.isEmpty(this.f70887v)) {
                        this.f70887v = AbstractC19261y.m78366b(context, "sdm_adx_rp_sdk", C4570t.a.f11848t);
                    }
                } finally {
                }
            }
        }
    }
}
