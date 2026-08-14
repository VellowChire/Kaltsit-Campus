package p007cj.mobile;

import android.content.Context;
import java.io.File;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.doodle.Doodle;
import p007cj.mobile.adsdk.lib.provider.arb.ArbitraryManger;
import p007cj.mobile.adsdk.lib.utils.TextUtil;

/* JADX INFO: loaded from: classes.dex */
public final class _a9 {

    /* JADX INFO: renamed from: _a */
    public static volatile int f234_a = 0;

    /* JADX INFO: renamed from: _b */
    public static volatile boolean f235_b = false;

    /* JADX INFO: renamed from: _c */
    public static final C1451_a f236_c = new C1451_a();

    /* JADX INFO: renamed from: cj.mobile._a9$_a */
    public class C1451_a extends ThreadLocal<Integer> {
        @Override // java.lang.ThreadLocal
        public final Integer initialValue() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: _a */
    public static synchronized void m386_a(Context context, C1694_u c1694_u) {
        int iIntValue;
        if (context == null) {
            return;
        }
        if (f234_a != 0) {
            return;
        }
        f234_a = 1;
        try {
            if (c1694_u.f2380_e) {
                f234_a = 0;
                Context context2 = PtgAdSdk.getContext();
                try {
                    _cl.m527_b();
                    if (_cl.f624_b) {
                        Doodle.imageUnload(context2, "", "");
                    }
                } catch (Throwable unused) {
                }
            }
            String str = c1694_u.f2376_a;
            try {
                _cl.m527_b();
                if (_cl.f624_b) {
                    if (Doodle.isImageLoaded(str)) {
                        f234_a = 2;
                        return;
                    }
                }
            } catch (Throwable unused2) {
            }
            m388_b(context, c1694_u);
            iIntValue = f236_c.get().intValue();
        } catch (Throwable unused3) {
            try {
                f234_a = 3;
                if (f234_a == 1) {
                    iIntValue = -4;
                } else {
                    iIntValue = -4;
                }
            } finally {
                if (f234_a == 1) {
                    f234_a = 0;
                }
            }
        }
        if (f234_a == 1) {
            f234_a = 0;
        }
        try {
            _aa.m389_a(c1694_u, f234_a, iIntValue);
        } catch (Throwable unused4) {
        }
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m387_a() {
        return f234_a == 2 && f235_b;
    }

    /* JADX INFO: renamed from: _b */
    public static synchronized void m388_b(Context context, C1694_u c1694_u) {
        int iImagePreload;
        if (c1694_u == null) {
            f236_c.set(110);
            f234_a = 0;
            return;
        }
        f235_b = c1694_u.f2385_j;
        if (!f235_b) {
            f236_c.set(112);
        }
        File cacheFile = Doodle.getCacheFile(c1694_u.f2377_b);
        if (cacheFile != null && cacheFile.exists()) {
            String str = c1694_u.f2376_a;
            String path = cacheFile.getPath();
            String str2 = c1694_u.f2378_c;
            if (!TextUtil.isEmpty(str) && !TextUtil.isEmpty(path)) {
                if (c1694_u.f2384_i > 0 && System.currentTimeMillis() >= c1694_u.f2384_i) {
                    f236_c.set(111);
                    try {
                        _cl.m527_b();
                        if (_cl.f624_b) {
                            Doodle.imageUnload(context, str, "");
                        }
                    } catch (Throwable unused) {
                    }
                } else {
                    ArbitraryManger.identifyPlatform();
                    try {
                        _cl.m527_b();
                        iImagePreload = !_cl.f624_b ? -3 : Doodle.imagePreload(context, str, path, str2);
                    } catch (Throwable unused2) {
                        iImagePreload = -4;
                    }
                    if (iImagePreload == 0) {
                        f236_c.set(0);
                        f234_a = 2;
                    } else {
                        f236_c.set(Integer.valueOf(iImagePreload));
                        f234_a = 3;
                    }
                }
                return;
            }
            f236_c.set(114);
            f234_a = 0;
            return;
        }
        f236_c.set(113);
        f234_a = 0;
    }

    /* JADX INFO: renamed from: _a */
    public static void m385_a(Context context) {
        C1694_u c1694_uM776_b;
        if (f234_a == 0 && (c1694_uM776_b = _i7.m776_b()) != null && c1694_uM776_b.f2382_g) {
            m386_a(context, c1694_uM776_b);
        }
    }
}
