package com.amap.api.location;

import android.content.Context;
import android.os.Handler;
import com.amap.api.col.p0933l.C3948fj;
import com.autonavi.aps.amapapi.utils.C5628b;

/* JADX INFO: loaded from: classes2.dex */
public class UmidtokenInfo {

    /* JADX INFO: renamed from: d */
    private static AMapLocationClient f9170d;

    /* JADX INFO: renamed from: a */
    static Handler f9167a = new Handler();

    /* JADX INFO: renamed from: b */
    static String f9168b = null;

    /* JADX INFO: renamed from: e */
    private static long f9171e = 30000;

    /* JADX INFO: renamed from: c */
    static boolean f9169c = true;

    public static String getUmidtoken() {
        return f9168b;
    }

    public static void setLocAble(boolean z) {
        f9169c = z;
    }

    public static synchronized void setUmidtoken(Context context, String str) {
        try {
            f9168b = str;
            C3948fj.m4395a(str);
            if (f9170d == null && f9169c) {
                C4275a c4275a = new C4275a();
                f9170d = new AMapLocationClient(context);
                AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
                aMapLocationClientOption.setOnceLocation(true);
                aMapLocationClientOption.setNeedAddress(false);
                f9170d.setLocationOption(aMapLocationClientOption);
                f9170d.setLocationListener(c4275a);
                f9170d.startLocation();
                f9167a.postDelayed(new Runnable() { // from class: com.amap.api.location.UmidtokenInfo.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            if (UmidtokenInfo.f9170d != null) {
                                UmidtokenInfo.f9170d.onDestroy();
                            }
                        } catch (Throwable th) {
                            C5628b.m17647a(th, "UmidListener", "postDelayed");
                        }
                    }
                }, 30000L);
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "UmidListener", "setUmidtoken");
        }
    }

    /* JADX INFO: renamed from: com.amap.api.location.UmidtokenInfo$a */
    public static class C4275a implements AMapLocationListener {
        @Override // com.amap.api.location.AMapLocationListener
        public final void onLocationChanged(AMapLocation aMapLocation) {
            try {
                if (UmidtokenInfo.f9170d != null) {
                    UmidtokenInfo.f9167a.removeCallbacksAndMessages(null);
                    UmidtokenInfo.f9170d.onDestroy();
                }
            } catch (Throwable th) {
                C5628b.m17647a(th, "UmidListener", "onLocationChanged");
            }
        }
    }
}
