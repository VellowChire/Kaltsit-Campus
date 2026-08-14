package com.meizu.cloud.pushsdk.p1195d.p1201e;

import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.C13009t;
import com.meizu.cloud.pushsdk.notification.model.BrightRemindSetting;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16651c;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16653e;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.e.c */
/* JADX INFO: loaded from: classes5.dex */
public class C16648c {

    /* JADX INFO: renamed from: a */
    public static final String f62013a = "c";

    /* JADX INFO: renamed from: b */
    public final HashMap<String, String> f62014b;

    /* JADX INFO: renamed from: c */
    public final HashMap<String, Object> f62015c;

    /* JADX INFO: renamed from: d */
    public final HashMap<String, String> f62016d;

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.e.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public Context f62017a = null;

        /* JADX INFO: renamed from: a */
        public a m72915a(Context context) {
            this.f62017a = context;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C16648c m72916a() {
            return new C16648c(this);
        }
    }

    public C16648c(a aVar) {
        this.f62014b = new HashMap<>();
        this.f62015c = new HashMap<>();
        this.f62016d = new HashMap<>();
        m72910d();
        m72911e();
        m72912f();
        m72913g();
        if (aVar.f62017a != null) {
            m72903a(aVar.f62017a);
        }
        C16651c.m72926c(f62013a, "Subject created successfully.", new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    public Map<String, Object> m72902a() {
        return this.f62015c;
    }

    /* JADX INFO: renamed from: a */
    public void m72903a(Context context) {
        m72907b(context);
        m72909c(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m72904a(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null || !(obj instanceof String) || ((String) obj).isEmpty()) {
            return;
        }
        this.f62015c.put(str, obj);
    }

    /* JADX INFO: renamed from: a */
    public final void m72905a(String str, String str2) {
        if (str == null || str2 == null || str.isEmpty() || str2.isEmpty()) {
            return;
        }
        this.f62016d.put(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public Map<String, String> m72906b() {
        return this.f62016d;
    }

    /* JADX INFO: renamed from: b */
    public void m72907b(Context context) {
        Location locationM72937c = C16653e.m72937c(context);
        if (locationM72937c == null) {
            C16651c.m72924a(f62013a, "Location information not available.", new Object[0]);
            return;
        }
        m72904a("la", Double.valueOf(locationM72937c.getLatitude()));
        m72904a("lt", Double.valueOf(locationM72937c.getLongitude()));
        m72904a("al", Double.valueOf(locationM72937c.getAltitude()));
        m72904a("lla", Float.valueOf(locationM72937c.getAccuracy()));
        m72904a("speed", Float.valueOf(locationM72937c.getSpeed()));
        m72904a(BrightRemindSetting.BRIGHT_REMIND, Float.valueOf(locationM72937c.getBearing()));
    }

    /* JADX INFO: renamed from: c */
    public Map<String, String> m72908c() {
        return this.f62014b;
    }

    /* JADX INFO: renamed from: c */
    public void m72909c(Context context) {
        String strM72936b = C16653e.m72936b(context);
        if (strM72936b != null) {
            m72905a("ca", strM72936b);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m72910d() {
        m72905a("ot", "android-" + Build.VERSION.RELEASE);
    }

    /* JADX INFO: renamed from: e */
    public final void m72911e() {
        m72905a("ov", Build.DISPLAY);
    }

    /* JADX INFO: renamed from: f */
    public final void m72912f() {
        m72905a(C13009t.f54761v, Build.MODEL);
    }

    /* JADX INFO: renamed from: g */
    public final void m72913g() {
        m72905a("df", Build.MANUFACTURER);
    }
}
