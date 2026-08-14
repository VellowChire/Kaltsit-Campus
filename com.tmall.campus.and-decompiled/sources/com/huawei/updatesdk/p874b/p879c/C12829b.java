package com.huawei.updatesdk.p874b.p879c;

import android.app.UiModeManager;
import android.content.Context;
import com.huawei.updatesdk.p860a.p861a.C12793a;
import com.huawei.updatesdk.p860a.p869b.p870a.C12810a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.c.b */
/* JADX INFO: loaded from: classes5.dex */
public class C12829b {

    /* JADX INFO: renamed from: a */
    private static final Map<Integer, Class<? extends AbstractC12830c>> f54038a;

    /* JADX INFO: renamed from: b */
    private static AbstractC12830c f54039b;

    /* JADX INFO: renamed from: c */
    private static int f54040c;

    static {
        HashMap map = new HashMap();
        f54038a = map;
        f54040c = -1;
        map.put(3, C12828a.class);
        map.put(1, C12832e.class);
        map.put(2, C12833f.class);
        map.put(0, C12831d.class);
    }

    /* JADX INFO: renamed from: a */
    private static int m57815a(Context context) {
        if (m57818c(context)) {
            return 1;
        }
        if (m57819d(context)) {
            return 2;
        }
        return m57817b(context) ? 3 : 0;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC12830c m57816a() {
        AbstractC12830c abstractC12830c = f54039b;
        if (abstractC12830c != null) {
            return abstractC12830c;
        }
        Context contextM57718a = C12810a.m57717c().m57718a();
        if (f54040c < 0) {
            f54040c = m57815a(contextM57718a);
        }
        C12793a.m57627b("DeviceImplFactory", "deviceType: " + f54040c);
        Class<? extends AbstractC12830c> cls = f54038a.get(Integer.valueOf(f54040c));
        if (cls == null) {
            C12831d c12831d = new C12831d();
            f54039b = c12831d;
            return c12831d;
        }
        try {
            f54039b = cls.newInstance();
        } catch (Throwable unused) {
            f54039b = new C12831d();
            C12793a.m57626a("DeviceImplFactory", "createDeviceInfo error and create default phone deviceinfo");
        }
        return f54039b;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m57817b(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.automotive");
    }

    /* JADX INFO: renamed from: c */
    private static boolean m57818c(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        C12793a.m57627b("DeviceImplFactory", "UI mode: " + uiModeManager.getCurrentModeType());
        return uiModeManager.getCurrentModeType() == 4;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m57819d(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.watch");
    }
}
