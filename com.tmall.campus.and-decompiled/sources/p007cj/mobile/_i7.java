package p007cj.mobile;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.doodle.Doodle;
import p007cj.mobile.adsdk.lib.utils.C1976_d;

/* JADX INFO: loaded from: classes.dex */
public final class _i7 {

    /* JADX INFO: renamed from: _a */
    public static long f1379_a;

    /* JADX INFO: renamed from: cj.mobile._i7$_a */
    public class RunnableC1589_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ C1694_u f1380_a;

        public RunnableC1589_a(C1694_u c1694_u) {
            this.f1380_a = c1694_u;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C1694_u c1694_u = this.f1380_a;
            if (c1694_u == null) {
                return;
            }
            try {
                String str = c1694_u.f2377_b;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                File cacheFile = null;
                try {
                    try {
                        cacheFile = Doodle.getCacheFile(str);
                        if (cacheFile == null || !cacheFile.exists()) {
                            cacheFile = Doodle.downloadOnly(str);
                        } else {
                            cacheFile.getPath();
                        }
                        if (cacheFile != null && cacheFile.exists()) {
                            cacheFile.getPath();
                            _a9.m388_b(PtgAdSdk.getContext(), this.f1380_a);
                        }
                    } catch (Exception e) {
                        e.getMessage();
                        if (this.f1380_a.f2383_h) {
                            return;
                        }
                        try {
                            Doodle.clearCache(str);
                        } catch (Exception unused) {
                        }
                        if (cacheFile == null) {
                            return;
                        }
                    }
                    if (this.f1380_a.f2383_h) {
                        return;
                    }
                    try {
                        Doodle.clearCache(str);
                    } catch (Exception unused2) {
                    }
                    if (cacheFile == null) {
                        return;
                    }
                    cacheFile.delete();
                } catch (Throwable th) {
                    if (!this.f1380_a.f2383_h) {
                        try {
                            Doodle.clearCache(str);
                        } catch (Exception unused3) {
                        }
                        if (cacheFile != null) {
                            try {
                                cacheFile.delete();
                            } catch (Exception unused4) {
                            }
                        }
                    }
                    throw th;
                }
            } catch (Exception unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m774_a() {
        try {
            Context context = PtgAdSdk.getContext();
            ConcurrentHashMap<String, SharedPreferences> concurrentHashMap = _kj.f1635_a;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap2 = _kj.f1636_b;
                if (concurrentHashMap2.containsKey("fw_sdk_config")) {
                    ((Map) concurrentHashMap2.get("fw_sdk_config")).remove("ptg_pre_img");
                }
                SharedPreferences sharedPreferencesM848_c = _kj.m848_c(context, "fw_sdk_config");
                if (sharedPreferencesM848_c == null) {
                    return;
                }
                try {
                    sharedPreferencesM848_c.edit().remove("ptg_pre_img").commit();
                } catch (Exception e) {
                    e.getMessage();
                }
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    /* JADX INFO: renamed from: _b */
    public static C1694_u m776_b() {
        String strM849_d = _kj.m849_d(PtgAdSdk.getContext(), "ptg_pre_img");
        if (strM849_d != null && !strM849_d.isEmpty()) {
            try {
                String strM983_a = _mx.m983_a(strM849_d);
                if (strM983_a.isEmpty()) {
                    return null;
                }
                return C1694_u.m1103_a(new JSONObject(strM983_a));
            } catch (Exception e) {
                e.getMessage();
                m774_a();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: _a */
    public static void m775_a(C1694_u c1694_u) {
        if (c1694_u == null) {
            m774_a();
            return;
        }
        if (c1694_u.f2383_h) {
            try {
                _kj.m841_a(PtgAdSdk.getContext(), "ptg_pre_img", _mx.m984_b(c1694_u.f2388_m));
            } catch (Exception e) {
                e.getMessage();
            }
        } else {
            m774_a();
        }
        if (c1694_u.f2380_e) {
            Context context = PtgAdSdk.getContext();
            try {
                _cl.m527_b();
                if (_cl.f624_b) {
                    Doodle.imageUnload(context, "", "");
                }
            } catch (Throwable unused) {
            }
        }
        boolean z = c1694_u.f2385_j;
        synchronized (_a9.class) {
            _a9.f235_b = z;
        }
        String str = c1694_u.f2376_a;
        try {
            _cl.m527_b();
            if (_cl.f624_b) {
                if (Doodle.isImageLoaded(str)) {
                    return;
                }
            }
        } catch (Throwable unused2) {
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jMax = Math.max(c1694_u.f2379_d, 10000L);
        long j = f1379_a;
        if (j <= 0 || jCurrentTimeMillis - j >= jMax) {
            f1379_a = jCurrentTimeMillis;
            C1976_d.m1230_b(new RunnableC1589_a(c1694_u));
        }
    }
}
