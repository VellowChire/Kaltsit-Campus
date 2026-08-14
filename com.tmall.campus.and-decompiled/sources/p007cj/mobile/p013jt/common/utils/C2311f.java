package p007cj.mobile.p013jt.common.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.track.C2283b;
import p007cj.mobile.p013jt.common.track.event.C2289c;
import p007cj.mobile.p013jt.common.track.event.C2293g;
import p007cj.mobile.p013jt.common.track.event.C2294h;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2311f extends BroadcastReceiver {
    /* JADX INFO: renamed from: a */
    public static void m1478a() {
        C2289c c2289c = new C2289c(C2314g.f3266e);
        c2289c.f3189d = ((Integer) C2314g.f3267f.first).intValue();
        c2289c.f3190e = ((Integer) C2314g.f3267f.second).intValue();
        C2283b.m1456a(C2314g.f3263b, c2289c);
        C2168a.m1336a("AppStoreUtil", "onDownloaded: 下载完成");
    }

    /* JADX INFO: renamed from: b */
    public static void m1479b() {
        C2293g c2293g = new C2293g(C2314g.f3266e);
        c2293g.f3189d = ((Integer) C2314g.f3267f.first).intValue();
        c2293g.f3190e = ((Integer) C2314g.f3267f.second).intValue();
        C2283b.m1456a(C2314g.f3265d, c2293g);
    }

    /* JADX INFO: renamed from: c */
    public static void m1480c() {
        C2294h c2294h = new C2294h(C2314g.f3266e);
        c2294h.f3189d = ((Integer) C2314g.f3267f.first).intValue();
        c2294h.f3190e = ((Integer) C2314g.f3267f.second).intValue();
        C2283b.m1456a(C2314g.f3264c, c2294h);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            if (!"android.intent.action.PACKAGE_ADDED".equals(intent.getAction()) || intent.getData() == null) {
                return;
            }
            String schemeSpecificPart = intent.getData().getSchemeSpecificPart();
            C2168a.m1335a("onReceive:  app_added  " + schemeSpecificPart);
            int intExtra = intent.getIntExtra("android.content.pm.extra.STATUS", 0);
            String str = C2314g.f3262a;
            if (str == null || !TextUtils.equals(schemeSpecificPart, str)) {
                return;
            }
            m1478a();
            m1480c();
            if (intExtra == 1) {
                Log.e("AppStoreUtil", "install fail ");
            } else {
                Log.e("AppStoreUtil", "install success ");
                m1479b();
            }
            C2314g.f3262a = null;
            C2314g.f3263b.clear();
            C2314g.f3264c.clear();
            C2314g.f3265d.clear();
            C2314g.f3266e = "";
            C2314g.f3267f = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
