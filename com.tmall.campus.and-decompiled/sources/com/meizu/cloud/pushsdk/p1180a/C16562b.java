package com.meizu.cloud.pushsdk.p1180a;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.location.Location;
import android.os.Build;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.notification.model.BrightRemindSetting;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16653e;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.a.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16562b {

    /* JADX INFO: renamed from: a */
    public static final String f61516a = "b";

    /* JADX INFO: renamed from: b */
    public final HashMap<String, String> f61517b;

    /* JADX INFO: renamed from: c */
    public final HashMap<String, String> f61518c;

    /* JADX INFO: renamed from: d */
    public final HashMap<String, Object> f61519d;

    /* JADX INFO: renamed from: e */
    public final HashMap<String, Object> f61520e;

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.a.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public Context f61521a = null;

        /* JADX INFO: renamed from: a */
        public a m72371a(Context context) {
            this.f61521a = context;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C16562b m72372a() {
            return new C16562b(this);
        }
    }

    public C16562b(a aVar) {
        this.f61517b = new HashMap<>();
        this.f61518c = new HashMap<>();
        this.f61519d = new HashMap<>();
        this.f61520e = new HashMap<>();
        m72367e();
        if (aVar.f61521a != null) {
            m72357a(aVar.f61521a);
        }
        DebugLogger.m72307i(f61516a, "Subject created successfully.");
    }

    /* JADX INFO: renamed from: a */
    public Map<String, String> m72355a() {
        return this.f61517b;
    }

    /* JADX INFO: renamed from: a */
    public void m72356a(int i, int i2) {
        this.f61518c.put("ss", i + "." + i2);
    }

    /* JADX INFO: renamed from: a */
    public void m72357a(Context context) {
        m72366d(context);
        m72368e(context);
        m72361b(context);
        m72369f(context);
        m72364c(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m72358a(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null || !(obj instanceof String) || ((String) obj).isEmpty()) {
            return;
        }
        this.f61519d.put(str, obj);
    }

    /* JADX INFO: renamed from: a */
    public final void m72359a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.f61518c.put(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public Map<String, String> m72360b() {
        return this.f61518c;
    }

    @TargetApi(19)
    /* JADX INFO: renamed from: b */
    public void m72361b(Context context) {
        Display defaultDisplay = null;
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
            if (windowManager == null) {
                return;
            }
            defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            Display.class.getMethod("getSize", Point.class);
            defaultDisplay.getSize(point);
            m72356a(point.x, point.y);
        } catch (Exception unused) {
            String str = f61516a;
            DebugLogger.m72305e(str, "Display.getSize isn't available on older devices.");
            if (defaultDisplay != null) {
                m72356a(defaultDisplay.getWidth(), defaultDisplay.getHeight());
            } else {
                DebugLogger.m72305e(str, "error get display");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m72362b(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null || !(obj instanceof String) || ((String) obj).isEmpty()) {
            return;
        }
        this.f61520e.put(str, obj);
    }

    /* JADX INFO: renamed from: c */
    public Map<String, Object> m72363c() {
        return this.f61519d;
    }

    /* JADX INFO: renamed from: c */
    public final void m72364c(Context context) {
        m72358a("pn", (Object) context.getPackageName());
        m72358a(XStateConstants.KEY_PV, (Object) MzSystemUtils.getAppVersionName(context));
        m72358a("pvc", Integer.valueOf(MzSystemUtils.getAppVersionCode(context)));
        m72358a("st", Integer.valueOf(!TextUtils.isEmpty(MzSystemUtils.findReceiver(context, "com.meizu.ups.push.intent.MESSAGE", context.getPackageName())) ? 1 : 0));
    }

    /* JADX INFO: renamed from: d */
    public Map<String, Object> m72365d() {
        return this.f61520e;
    }

    /* JADX INFO: renamed from: d */
    public final void m72366d(Context context) {
        Location locationM72937c = C16653e.m72937c(context);
        if (locationM72937c == null) {
            DebugLogger.m72305e(f61516a, "Location information not available.");
            return;
        }
        m72362b("lt", Double.valueOf(locationM72937c.getLongitude()));
        m72362b("at", Double.valueOf(locationM72937c.getAltitude()));
        m72362b("lat", Double.valueOf(locationM72937c.getLatitude()));
    }

    /* JADX INFO: renamed from: e */
    public final void m72367e() {
        m72359a(BrightRemindSetting.BRIGHT_REMIND, Build.BRAND);
        m72359a("dc", Build.MODEL);
        m72359a("ot", Build.VERSION.RELEASE);
        m72359a("ov", Build.DISPLAY);
        m72359a("ll", MzSystemUtils.getCurrentLanguage());
    }

    /* JADX INFO: renamed from: e */
    public final void m72368e(Context context) {
        m72359a("op", MzSystemUtils.getOperator(context));
    }

    /* JADX INFO: renamed from: f */
    public final void m72369f(Context context) {
        m72359a("ma", MzSystemUtils.getMacAddress(context));
        m72362b("nt", MzSystemUtils.getNetWorkType(context));
        m72362b("wb", MzSystemUtils.getBssId(context));
        m72362b("wl", MzSystemUtils.getWifiList(context));
    }
}
