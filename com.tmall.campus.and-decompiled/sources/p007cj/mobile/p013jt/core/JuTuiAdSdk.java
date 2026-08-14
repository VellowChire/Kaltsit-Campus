package p007cj.mobile.p013jt.core;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import p007cj.mobile.p013jt.common.lifecycle.C2167f;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.track.C2283b;
import p007cj.mobile.p013jt.common.utils.AbstractC2338o;
import p007cj.mobile.p013jt.common.utils.C2310e1;
import p007cj.mobile.p013jt.common.utils.C2317h;
import p007cj.mobile.p013jt.common.utils.C2322i1;
import p007cj.mobile.p013jt.common.utils.C2323j;
import p007cj.mobile.p013jt.common.utils.C2324j0;
import p007cj.mobile.p013jt.common.utils.C2340p;
import p007cj.mobile.p013jt.common.utils.C2357x0;
import p007cj.mobile.p013jt.common.utils.RunnableC2309e0;
import p007cj.mobile.p013jt.common.utils.RunnableC2319h1;
import p007cj.mobile.p013jt.common.video.C2397n0;
import p007cj.mobile.p013jt.common.video.cache.C2370c;
import p007cj.mobile.p013jt.common.video.cache.C2375h;
import p007cj.mobile.p013jt.core.modle.C2462d0;
import p007cj.mobile.p013jt.core.modle.RunnableC2460c0;

/* JADX INFO: loaded from: classes.dex */
public class JuTuiAdSdk {

    /* JADX INFO: renamed from: a */
    public static volatile boolean f3494a = false;

    /* JADX INFO: renamed from: b */
    public static Context f3495b;

    /* JADX INFO: renamed from: c */
    public static JuTuiAdSdk f3496c;

    /* JADX INFO: renamed from: d */
    public static JuTuiPrivacyController f3497d;

    /* JADX INFO: renamed from: a */
    public static void m1606a(Application application) {
        try {
            if (C2167f.f3045j == null) {
                synchronized (C2167f.f3046k) {
                    try {
                        if (C2167f.f3045j == null) {
                            C2167f.f3045j = new C2167f(application);
                        }
                    } finally {
                    }
                }
            }
            C2167f c2167f = C2167f.f3045j;
        } catch (Exception unused) {
        }
    }

    public static Context getAppContext() {
        return f3495b;
    }

    public static JuTuiAdSdk getInstance() {
        if (f3496c == null) {
            synchronized (JuTuiAdSdk.class) {
                try {
                    if (f3496c == null) {
                        f3496c = new JuTuiAdSdk();
                    }
                } finally {
                }
            }
        }
        return f3496c;
    }

    public static String getVersionName() {
        return "4.2.0.5";
    }

    public static boolean isInitComplete() {
        return f3494a;
    }

    public synchronized void init(Context context, JuTuiInitConfig juTuiInitConfig) {
        File file;
        try {
            if (f3494a) {
                return;
            }
            if (context == null || juTuiInitConfig == null || C2310e1.m1476a(juTuiInitConfig.getAppId()) || C2310e1.m1476a(juTuiInitConfig.getToken())) {
                C2168a.m1338b("init fail, because less params");
            } else {
                f3495b = C2317h.m1491a(context);
                C2462d0 c2462d0M1686a = C2462d0.m1686a();
                c2462d0M1686a.getClass();
                int i = C2340p.f3319b;
                C2340p c2340p = AbstractC2338o.f3314a;
                c2340p.f3322a.execute(new RunnableC2460c0(c2462d0M1686a));
                C2322i1 c2322i1M1505a = C2322i1.m1505a();
                Context context2 = f3495b;
                if (TextUtils.isEmpty(c2322i1M1505a.f3282a)) {
                    c2340p.f3322a.execute(new RunnableC2319h1(c2322i1M1505a, context2));
                }
                AdSettings.f3479d = juTuiInitConfig.isEnable();
                AdSettings.setNeedPersonalRecommend(juTuiInitConfig.isNeedPersonalRecommend());
                AdSettings.setAppId(juTuiInitConfig.getAppId());
                AdSettings.setToken(juTuiInitConfig.getToken());
                JuTuiPrivacyController privateController = f3497d;
                if (privateController == null) {
                    privateController = juTuiInitConfig.getPrivateController();
                }
                AdSettings.init(privateController);
                C2324j0.m1512a(f3495b);
                C2324j0 c2324j0M1511a = C2324j0.m1511a();
                c2324j0M1511a.getClass();
                new Thread(new RunnableC2309e0(c2324j0M1511a)).start();
                C2323j.m1509a(f3495b);
                C2357x0.m1558b(f3495b);
                C2283b.m1455a(f3495b);
                m1606a((Application) f3495b);
                C2370c c2370cM1570a = C2370c.m1570a();
                Context context3 = f3495b;
                c2370cM1570a.getClass();
                C2168a.m1336a("VideoCacheManager", "Initializing VideoCacheManager");
                c2370cM1570a.f3370a = new C2375h(context3, 104857600L, 100, 86400000L);
                C2168a.m1336a("VideoCacheManager", "VideoCacheManager initialized successfully");
                C2168a.m1336a("VideoCacheManager", "Clearing all cache");
                C2375h c2375h = c2370cM1570a.f3370a;
                if (c2375h != null && (file = c2375h.f3383a) != null && file.exists()) {
                    File[] fileArrListFiles = c2375h.f3383a.listFiles();
                    if (fileArrListFiles != null) {
                        for (File file2 : fileArrListFiles) {
                            file2.delete();
                        }
                    }
                    C2168a.m1336a("VideoDiskCache", "Disk cache cleared");
                }
                C2397n0.m1602a().m1605a((Application) f3495b);
                f3494a = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setCustomController(JuTuiPrivacyController juTuiPrivacyController) {
        if (f3494a) {
            Log.w("JuTuiAdSdk", "请在调用 init 之前调用 setCustomController 修改敏感信息");
        } else {
            f3497d = juTuiPrivacyController;
            AdSettings.init(juTuiPrivacyController);
        }
    }
}
