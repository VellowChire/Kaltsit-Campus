package com.p1265qm.advlib.trdparty.identifier.utils;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.p1265qm.advlib.trdparty.identifier.bean.FcDeviceInfo;
import com.p1265qm.advlib.trdparty.identifier.p1266a.C17346c;
import com.p1265qm.advlib.trdparty.identifier.p1267b.C17350a;
import com.p1265qm.advlib.trdparty.identifier.p1267b.C17351b;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import com.p1265qm.advlib.trdparty.identifier.utils.p1272s.C17374a;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.a */
/* JADX INFO: loaded from: classes6.dex */
public class C17355a implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public static Map<String, Boolean> f64478a;

    /* JADX INFO: renamed from: b */
    public static WeakReference<Activity> f64479b;

    /* JADX INFO: renamed from: c */
    private static long f64480c = System.currentTimeMillis();

    /* JADX INFO: renamed from: d */
    private static boolean f64481d = false;

    /* JADX INFO: renamed from: e */
    private static int f64482e;

    /* JADX INFO: renamed from: f */
    private int f64483f;

    /* JADX INFO: renamed from: a */
    public static void m75941a() {
        int i;
        try {
            Context contextM75777k = C17346c.m75777k();
            if (contextM75777k != null && TextUtils.isEmpty(C17351b.m75835a(contextM75777k)) && (i = f64482e) <= 2) {
                f64482e = i + 1;
                C17373a.m76066a((Object) ("doSomething" + f64482e));
                if (C17351b.f64395d == -1) {
                    C17351b.m75840a(C17346c.m75779m(), "error");
                }
                String strM76042b = C17369o.m76042b(C17346c.m75777k(), "inno_isupimei", "0");
                if (C17351b.f64399h == 0 && "0".equals(strM76042b) && C17346c.m75779m() != null && !TextUtils.isEmpty(C17346c.m75779m().imei)) {
                    C17351b.m75840a(C17346c.m75779m(), "upimei");
                }
                if (C17351b.f64400i <= 0 || System.currentTimeMillis() - C17351b.f64401j <= C17351b.f64400i) {
                    return;
                }
                try {
                    if (System.currentTimeMillis() - Long.parseLong(C17369o.m76042b(C17346c.m75777k(), "inno_YKsuccessTime", "0")) > C17351b.f64400i) {
                        C17351b.m75838a(new FcDeviceInfo("heart"));
                    }
                } catch (Throwable th) {
                    C17373a.m76069a(th);
                }
            }
        } catch (Throwable th2) {
            C17373a.m76069a(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m75942b() {
        try {
            if (m75943c()) {
                return;
            }
            try {
                C17365k c17365k = C17365k.f64532d;
                if (c17365k != null) {
                    c17365k.m76013f();
                }
            } catch (Throwable th) {
                C17373a.m76069a(th);
            }
            if (f64480c == 0) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            C17350a.m75795a(jCurrentTimeMillis);
            C17350a.m75799b((jCurrentTimeMillis - f64480c) / 1000);
            f64480c = 0L;
            f64481d = false;
        } catch (Throwable th2) {
            C17373a.m76069a(th2);
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m75943c() {
        return this.f64483f > 0;
    }

    /* JADX INFO: renamed from: d */
    public void m75944d() {
        try {
            if (f64481d) {
                return;
            }
            f64481d = true;
            long jM75811g = C17350a.m75811g();
            C17350a.m75794a();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (f64480c == 0) {
                f64480c = jCurrentTimeMillis;
            }
            if (jCurrentTimeMillis - 30000 <= jM75811g || jM75811g == 0) {
                return;
            }
            C17350a.m75798b();
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        C17373a.m76066a((Object) "activity created");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        try {
            if (activity == C17346c.m75777k()) {
                NetworkConnectChangedReceiver.m75939a();
                C17346c.m75790x();
            }
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        try {
            m75941a();
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        try {
            try {
                if (!AppInfomation.m75897l(activity).contains(AtomString.ATOM_EXT_push) && m75943c()) {
                    if (!C17351b.f64402k && System.currentTimeMillis() - C17346c.f64376n > 10000) {
                        C17351b.m75840a(C17346c.m75779m(), "auto");
                    }
                    String strM76079b = C17374a.m76073a(C17346c.m75777k()).m76079b();
                    if (!C17351b.f64403l && !TextUtils.isEmpty(strM76079b)) {
                        C17351b.m75840a(C17346c.m75779m(), AtomString.ATOM_EXT_abs);
                    }
                    try {
                        C17365k.m76007b(C17346c.m75777k());
                        if (C17346c.m75779m() != null && AppInfomation.m75879c(C17346c.m75779m().cid)) {
                            C17346c.m75779m().isvir2 = "1";
                        }
                    } catch (Throwable th) {
                        C17373a.m76069a(th);
                    }
                }
            } catch (Throwable th2) {
                C17373a.m76069a(th2);
            }
            try {
                f64479b = new WeakReference<>(activity);
            } catch (Throwable th3) {
                C17373a.m76069a(th3);
            }
            m75941a();
            m75944d();
        } catch (Throwable th4) {
            C17373a.m76069a(th4);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.f64483f++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        this.f64483f--;
        m75942b();
    }
}
