package com.meizu.cloud.pushsdk.p1180a;

import android.content.Context;
import com.meizu.cloud.pushsdk.notification.model.AppIconSetting;
import com.meizu.cloud.pushsdk.p1180a.C16562b;
import com.meizu.cloud.pushsdk.p1180a.p1181a.C16560b;
import com.meizu.cloud.pushsdk.p1182b.p1185c.ExecutorC16572a;
import com.meizu.cloud.pushsdk.p1195d.p1196a.C16628c;
import java.util.Map;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.a.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16558a {
    /* JADX INFO: renamed from: a */
    public static C16628c m72329a(Context context) {
        C16628c c16628c = new C16628c();
        C16562b c16562bM72331c = m72331c(context);
        Map<String, String> mapM72355a = c16562bM72331c.m72355a();
        Map<String, String> mapM72360b = c16562bM72331c.m72360b();
        Map<String, Object> mapM72363c = c16562bM72331c.m72363c();
        Map<String, Object> mapM72365d = c16562bM72331c.m72365d();
        if (mapM72355a.size() > 0) {
            c16628c.m72795a("ui", mapM72355a);
        }
        if (mapM72360b.size() > 0) {
            c16628c.m72795a(AppIconSetting.DEFAULT_LARGE_ICON, mapM72360b);
        }
        if (mapM72363c.size() > 0) {
            c16628c.m72795a("ai", mapM72363c);
        }
        if (mapM72365d.size() > 0) {
            c16628c.m72795a(AppIconSetting.LARGE_ICON_URL, mapM72365d);
        }
        return c16628c;
    }

    /* JADX INFO: renamed from: b */
    public static void m72330b(final Context context) {
        ExecutorC16572a.m72426a().execute(new Runnable() { // from class: com.meizu.cloud.pushsdk.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                C16560b.m72347a(context).m72348a("POST", null, C16558a.m72329a(context).toString());
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static C16562b m72331c(Context context) {
        return new C16562b.a().m72371a(context).m72372a();
    }
}
