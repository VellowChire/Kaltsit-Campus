package p007cj.mobile.p013jt.common.utils;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2343q0 {
    /* JADX INFO: renamed from: a */
    public static void m1543a(String str, int i) {
        NetworkInfo activeNetworkInfo;
        try {
            try {
                ConnectivityManager connectivityManagerM1544a = C2345r0.m1544a();
                if (connectivityManagerM1544a != null && (activeNetworkInfo = connectivityManagerM1544a.getActiveNetworkInfo()) != null) {
                    if (activeNetworkInfo.isConnected()) {
                        int i2 = C2340p.f3319b;
                        AbstractC2338o.f3314a.f3322a.execute(new RunnableC2339o0(i, str));
                    }
                }
            } catch (Exception e) {
                C2168a.m1339b("NetStateUtil", "isNetActiveAndConnected error: " + e.getMessage());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
