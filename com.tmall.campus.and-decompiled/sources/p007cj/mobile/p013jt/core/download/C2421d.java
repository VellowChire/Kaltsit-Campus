package p007cj.mobile.p013jt.core.download;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.byazt.p645s.DownloadInfo;
import java.util.concurrent.atomic.AtomicInteger;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.track.C2283b;
import p007cj.mobile.p013jt.common.track.event.C2294h;
import p007cj.mobile.p013jt.common.utils.C2317h;

/* JADX INFO: renamed from: cj.mobile.jt.core.download.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2421d extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null || !"com.jutui.ads.INSTALL_APK_START".equals(intent.getAction())) {
            return;
        }
        String stringExtra = intent.getStringExtra("key");
        AtomicInteger atomicInteger = C2424g.f3557h;
        C2424g c2424g = AbstractC2423f.f3556a;
        c2424g.getClass();
        C2418a c2418a = null;
        try {
            if (c2424g.f3562e.containsKey(stringExtra)) {
                c2418a = (C2418a) c2424g.f3562e.get(stringExtra);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (c2418a != null) {
            if (c2418a.f3553m) {
                C2168a.m1336a(DownloadInfo.TAG, "Report dn_inst_start abandon(reported)");
            } else {
                c2418a.f3553m = true;
                C2283b.m1456a(c2418a.f3547g, new C2294h(c2418a.f3549i));
                C2168a.m1336a(DownloadInfo.TAG, "onInstallStart: 开始安装");
            }
            C2317h.m1498c(context, c2418a.f3542b);
        }
    }
}
