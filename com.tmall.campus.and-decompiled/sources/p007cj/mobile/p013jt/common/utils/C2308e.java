package p007cj.mobile.p013jt.common.utils;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.byazt.p549nr.BaseConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Timer;
import p007cj.mobile.p013jt.common.download.AbstractC2150a;
import p007cj.mobile.p013jt.common.download.C2152c;
import p007cj.mobile.p013jt.common.download.C2153d;
import p007cj.mobile.p013jt.common.download.RunnableC2157h;
import p007cj.mobile.p013jt.common.download.RunnableC2159j;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.track.C2283b;
import p007cj.mobile.p013jt.common.track.event.C2288b;
import p007cj.mobile.p013jt.common.track.event.C2290d;
import p007cj.mobile.p013jt.common.track.event.C2295i;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2425a;
import p007cj.mobile.p013jt.core.modle.AppInformation;
import p007cj.mobile.p013jt.core.modle.C2455a;
import p007cj.mobile.p013jt.core.modle.C2462d0;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.p014ui.C2555f;
import p007cj.mobile.p013jt.core.p014ui.JuTuiWebActivity;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2308e {
    /* JADX WARN: Removed duplicated region for block: B:66:0x0163  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m1472a(Context context, C2468g0 c2468g0, C2288b c2288b, InterfaceC2425a interfaceC2425a) {
        boolean z;
        if (context == null || c2468g0 == null) {
            return;
        }
        Pair pair = new Pair(Integer.valueOf(c2288b.f3189d), Integer.valueOf(c2288b.f3190e));
        boolean z2 = true;
        if (C2310e1.m1476a(c2468g0.f3685b.f3652m)) {
            z = false;
        } else {
            C2343q0.m1543a(c2468g0.f3684a, 7);
            String str = c2468g0.f3685b.f3652m;
            ArrayList arrayList = C2317h.f3269a;
            if (!C2310e1.m1476a(str)) {
                try {
                    Intent intentM1492a = C2317h.m1492a(str);
                    if (intentM1492a != null) {
                        if (!C2462d0.m1686a().f3670a || str.startsWith("http") || context.getPackageManager().resolveActivity(intentM1492a, 65536) == null) {
                            context.startActivity(intentM1492a);
                        } else if (C2327k0.m1525a(context, intentM1492a)) {
                        }
                        Timer timer = new Timer();
                        timer.schedule(new C2305d(context, c2468g0, timer, pair, interfaceC2425a), 50L, 100L);
                        z = true;
                    }
                } catch (Exception unused) {
                    C2168a.m1335a("deeplink fail, because target app not installed");
                }
            }
            C2290d c2290d = new C2290d(c2468g0.f3684a, "deeplink_fail");
            c2290d.f3189d = ((Integer) pair.first).intValue();
            c2290d.f3190e = ((Integer) pair.second).intValue();
            C2283b.m1456a(c2468g0.f3687d.f3776d, c2290d);
            C2343q0.m1543a(c2468g0.f3684a, 9);
            z = false;
        }
        if (z) {
            z2 = z;
        } else {
            C2455a c2455a = c2468g0.f3685b;
            if (!C2310e1.m1476a((c2455a == null || C2310e1.m1476a(c2455a.f3653n)) ? "" : c2468g0.f3685b.f3653n)) {
                C2296a c2296a = interfaceC2425a != null ? new C2296a(interfaceC2425a) : null;
                HashMap map = JuTuiWebActivity.f3918j;
                String str2 = "callback_" + System.currentTimeMillis() + "_" + System.identityHashCode(c2468g0);
                synchronized (JuTuiWebActivity.f3919k) {
                    JuTuiWebActivity.f3918j.put(str2, new C2555f(c2296a));
                }
                Intent intent = new Intent(context, (Class<?>) JuTuiWebActivity.class);
                intent.addFlags(268435456);
                C2455a c2455a2 = c2468g0.f3685b;
                intent.putExtra("webUrl", (c2455a2 == null || C2310e1.m1476a(c2455a2.f3653n)) ? "" : c2468g0.f3685b.f3653n);
                intent.putExtra("adType", c2468g0.f3685b.f3641b);
                intent.putExtra("slotId", c2468g0.f3685b.f3642c);
                intent.putExtra("replacePkg", c2468g0.f3688e.f3789c);
                intent.putExtra("callbackKey", str2);
                try {
                    context.startActivity(intent);
                } catch (Exception unused2) {
                    C2168a.m1338b("go landingPage fail");
                    synchronized (JuTuiWebActivity.f3919k) {
                        JuTuiWebActivity.f3918j.remove(str2);
                    }
                }
            }
        }
        if (!z2) {
            try {
                String str3 = c2468g0.f3688e.f3789c;
                if (!C2310e1.m1476a(str3)) {
                    List listM1689c = c2468g0.m1689c();
                    List listM1693g = c2468g0.m1693g();
                    List listM1690d = c2468g0.m1690d();
                    String str4 = c2468g0.f3684a;
                    C2314g.f3262a = str3;
                    C2314g.f3263b = listM1689c;
                    C2314g.f3264c = listM1693g;
                    C2314g.f3265d = listM1690d;
                    C2314g.f3266e = str4;
                    C2314g.f3267f = pair;
                    C2295i c2295i = new C2295i(str4);
                    c2295i.f3189d = ((Integer) pair.first).intValue();
                    c2295i.f3190e = ((Integer) pair.second).intValue();
                    C2283b.m1456a(c2468g0.m1692f(), c2295i);
                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(BaseConstants.MARKET_PREFIX + str3));
                    intent2.addFlags(268435456);
                    context.startActivity(intent2);
                    return;
                }
            } catch (ActivityNotFoundException e) {
                e.printStackTrace();
            }
        } else if (z2) {
            return;
        }
        if (C2310e1.m1476a(c2468g0.f3685b.f3646g)) {
            return;
        }
        AppInformation appInformation = c2468g0.f3689f;
        String str5 = c2468g0.f3685b.f3646g;
        String appDesc = appInformation == null ? "" : appInformation.getAppDesc();
        String appPackageName = appInformation == null ? "" : appInformation.getAppPackageName();
        String str6 = c2468g0.f3685b.f3642c;
        if (TextUtils.isEmpty(str5)) {
            return;
        }
        C2152c c2152c = AbstractC2150a.f3014a;
        RunnableC2159j runnableC2159j = (RunnableC2159j) c2152c.f3015a.get(str6);
        if (runnableC2159j == null) {
            runnableC2159j = new RunnableC2159j(str5, appDesc, appPackageName, str6);
            c2152c.f3015a.put(str6, runnableC2159j);
        }
        runnableC2159j.f3033c.put(runnableC2159j.f3031a, new C2299b(c2468g0));
        C2153d c2153d = runnableC2159j.f3035e;
        int i = c2153d.f3023f;
        if (i == 0 || i == 3 || i == 4) {
            c2153d.f3023f = 0;
            C2358y.f3345a.post(new RunnableC2157h(runnableC2159j, c2153d));
            runnableC2159j.f3032b.execute(runnableC2159j);
            return;
        }
        if (i == 5) {
            if (c2153d.f3020c == null) {
                runnableC2159j.m1322a(c2153d, "filePath is null");
                return;
            }
            C2153d c2153d2 = runnableC2159j.f3035e;
            File file = new File(c2153d2.f3019b, c2153d2.f3021d);
            C2168a.m1338b("filepath=: " + file.getAbsolutePath() + "fileIsExists=" + file.exists() + ",fileLength=" + file.length() + ", progressTotalSize=" + runnableC2159j.f3035e.f3024g);
            if (file.exists()) {
                long length = file.length();
                C2153d c2153d3 = runnableC2159j.f3035e;
                if (length == c2153d3.f3024g) {
                    runnableC2159j.m1321a(c2153d3, file);
                    return;
                }
            }
            runnableC2159j.m1322a(runnableC2159j.f3035e, "filepath may be invalid or damaged");
        }
    }
}
