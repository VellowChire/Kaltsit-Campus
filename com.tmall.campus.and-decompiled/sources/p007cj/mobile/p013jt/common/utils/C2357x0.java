package p007cj.mobile.p013jt.common.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import p007cj.mobile.p013jt.common.cryptor.C2148d;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.net.C2185n;
import p007cj.mobile.p013jt.common.oaid.impl.AbstractC2230s;
import p007cj.mobile.p013jt.common.task.C2277b;
import p007cj.mobile.p013jt.core.AdSettings;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.x0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2357x0 {
    /* JADX INFO: renamed from: a */
    public static void m1557a(Context context) {
        if (context == null) {
            C2168a.m1338b("Context is null, cannot proceed with init task");
            return;
        }
        if (!C2345r0.m1546c()) {
            C2168a.m1344f("Network not available, skipping init task");
            return;
        }
        try {
            C2336n0.m1536b().m1539e();
        } catch (Exception e) {
            C2168a.m1338b("Failed to request user location: " + e.getMessage());
        }
        C2185n.m1365a(context).m1355a(new C2277b(new C2351u0()));
    }

    /* JADX INFO: renamed from: b */
    public static void m1558b(Context context) {
        if (context == null) {
            C2168a.m1338b("Context cannot be null");
            return;
        }
        if (!C2310e1.m1476a(AdSettings.f3491p)) {
            String str = AdSettings.f3491p;
            if (!C2310e1.m1476a(str)) {
                String strM1316b = C2148d.m1316b(str);
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("jutui_sp", 0).edit();
                editorEdit.putString("last_oaid_encode", strM1316b);
                editorEdit.commit();
                C2168a.m1335a("OAID saved successfully");
            }
            m1557a(context);
            return;
        }
        if (!AdSettings.f3483h) {
            m1557a(context);
            return;
        }
        if (Build.VERSION.SDK_INT < 28) {
            C2168a.m1335a("Android version below 28, OAID not supported");
            m1557a(context);
            return;
        }
        long j = context.getSharedPreferences("jutui_sp", 0).getLong("last_check_oaid", 0L);
        boolean z = !C2310e1.m1476a(C2148d.m1315a(context.getSharedPreferences("jutui_sp", 0).getString("last_oaid_encode", "")));
        boolean z2 = System.currentTimeMillis() - j < 86400000;
        if (z && z2) {
            C2168a.m1335a("Using cached OAID");
            m1557a(context);
        } else if (AbstractC2230s.m1397a(context).mo1369a()) {
            AbstractC2230s.m1397a(context).mo1368a(new C2355w0(context));
        } else {
            C2168a.m1344f("Device does not support OAID");
            m1557a(context);
        }
    }
}
