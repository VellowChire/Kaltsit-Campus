package com.kwad.sdk.utils;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.kwad.sdk.core.config.C14968d;
import com.kwad.sdk.core.p1106c.AbstractC14964d;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.widget.DialogC15646e;
import com.kwad.sdk.wrapper.C15668m;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.utils.at */
/* JADX INFO: loaded from: classes5.dex */
public final class C15565at {
    private static Handler bgW = new Handler(Looper.getMainLooper());
    private C14968d bpL;

    /* JADX INFO: renamed from: com.kwad.sdk.utils.at$a */
    public static final class a {
        private static final C15565at bpP = new C15565at();
    }

    /* JADX INFO: renamed from: VN */
    public static C15565at m71011VN() {
        return a.bpP;
    }

    /* JADX INFO: renamed from: dC */
    public final void m71026dC(final String str) {
        GlobalThreadPools.m69226Oi().execute(new Runnable() { // from class: com.kwad.sdk.utils.at.1
            @Override // java.lang.Runnable
            public final void run() {
                C14994c.m68247d("PackageInstallHelper", "init configStr:" + str);
                if (TextUtils.isEmpty(str)) {
                    C14994c.m68256w("PackageInstallHelper", "config is empty");
                } else {
                    C15565at.this.bpL = C15565at.m71023hU(str);
                }
            }
        });
    }

    /* JADX INFO: renamed from: hU */
    public static C14968d m71023hU(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            C14968d c14968d = new C14968d();
            c14968d.parseJson(jSONObject);
            return c14968d;
        } catch (Exception e) {
            C14994c.m68257w("PackageInstallHelper", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: VO */
    private C14968d m71012VO() {
        if (this.bpL == null) {
            this.bpL = new C14968d();
        }
        return this.bpL;
    }

    /* JADX INFO: renamed from: VP */
    public final void m71025VP() {
        try {
            C14962b.m68046LW();
            C14962b.m68049a(new AbstractC14964d() { // from class: com.kwad.sdk.utils.at.2
                @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
                /* JADX INFO: renamed from: onActivityStopped */
                public final void mo63426f(Activity activity) {
                    super.mo63426f(activity);
                    C14994c.m68247d("PackageInstallHelper", "onActivityStopped:" + activity);
                    if (C15565at.bgW != null) {
                        C15565at.bgW.removeCallbacksAndMessages(null);
                    }
                }

                @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
                public final void onBackToBackground() {
                    super.onBackToBackground();
                    C14994c.m68247d("PackageInstallHelper", "onBackToBackground:");
                    if (C15565at.bgW != null) {
                        C15565at.bgW.removeCallbacksAndMessages(null);
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: VQ */
    private static boolean m71013VQ() {
        return C15623k.m71388Uy() || C15623k.m71389Uz();
    }

    /* JADX INFO: renamed from: s */
    public final void m71027s(final Activity activity) {
        C14968d c14968dM71012VO = m71012VO();
        if (c14968dM71012VO == null || c14968dM71012VO.aQR == 0) {
            C14994c.m68247d("PackageInstallHelper", "config is null or enableDialog is false");
            return;
        }
        int i = c14968dM71012VO.aQS;
        if (i < 0) {
            return;
        }
        if (!m71013VQ()) {
            C14994c.m68247d("PackageInstallHelper", "not support");
            return;
        }
        if (m71021a(c14968dM71012VO)) {
            return;
        }
        if (m71017VU() >= c14968dM71012VO.aQU) {
            C14994c.m68247d("PackageInstallHelper", "show times is over max");
            return;
        }
        if (m71024t(activity)) {
            C14994c.m68247d("PackageInstallHelper", "has install permission");
            return;
        }
        Handler handler = bgW;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            bgW.postDelayed(new Runnable() { // from class: com.kwad.sdk.utils.at.3
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        final Activity activity2 = (Activity) C15668m.wrapContextIfNeed(activity);
                        if (activity2.isFinishing() || activity2.isDestroyed()) {
                            return;
                        }
                        C14994c.m68247d("PackageInstallHelper", "show dialog");
                        DialogC15646e.a aVar = new DialogC15646e.a(activity2);
                        aVar.m71513iH("去授权").m71514iI("残忍拒绝").m71512iG("需要授予安装其他应用权限");
                        aVar.m71511a(new DialogC15646e.b() { // from class: com.kwad.sdk.utils.at.3.1
                            @Override // com.kwad.sdk.widget.DialogC15646e.b
                            /* JADX INFO: renamed from: a */
                            public final void mo71028a(DialogInterface dialogInterface) {
                                C15599by.m71280e(dialogInterface);
                                C15623k.m71391cV(activity2);
                            }

                            @Override // com.kwad.sdk.widget.DialogC15646e.b
                            /* JADX INFO: renamed from: b */
                            public final void mo71029b(DialogInterface dialogInterface) {
                                C15599by.m71280e(dialogInterface);
                            }

                            @Override // com.kwad.sdk.widget.DialogC15646e.b
                            /* JADX INFO: renamed from: c */
                            public final void mo71030c(DialogInterface dialogInterface) {
                                C15599by.m71280e(dialogInterface);
                            }
                        });
                        try {
                            aVar.m71510XL().show();
                            C15565at c15565at = C15565at.this;
                            C15565at.m71015VS();
                            C15565at c15565at2 = C15565at.this;
                            C15565at.m71016VT();
                        } catch (Exception unused) {
                        }
                    } catch (Exception e) {
                        ServiceProvider.reportSdkCaughtException(e);
                    }
                }
            }, i);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m71021a(C14968d c14968d) {
        int iM71014VR = m71014VR();
        if (iM71014VR <= c14968d.aQT) {
            return false;
        }
        C14994c.m68247d("PackageInstallHelper", "todayShow:" + iM71014VR + " > showTimesPerDay:" + c14968d.aQT);
        return true;
    }

    /* JADX INFO: renamed from: t */
    private static boolean m71024t(Activity activity) {
        return activity.getPackageManager().canRequestPackageInstalls();
    }

    /* JADX INFO: renamed from: VR */
    private static int m71014VR() {
        String strM70953i = C15554ai.m70953i("ksadsdk_perf", "install_permission_times_per_day", "");
        if (TextUtils.isEmpty(strM70953i)) {
            return 0;
        }
        String[] strArrSplit = strM70953i.split("_");
        try {
            if (strArrSplit[0].equals(m71018VV())) {
                return Integer.parseInt(strArrSplit[1]);
            }
            return 0;
        } catch (Exception e) {
            C14994c.m68256w("PackageInstallHelper", Log.getStackTraceString(e));
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: VS */
    public static void m71015VS() {
        try {
            String strM70953i = C15554ai.m70953i("ksadsdk_perf", "install_permission_times_per_day", "");
            if (TextUtils.isEmpty(strM70953i)) {
                C15554ai.m70951h("ksadsdk_perf", "install_permission_times_per_day", m71018VV() + "_1");
                return;
            }
            String[] strArrSplit = strM70953i.split("_");
            if (strArrSplit[0].equals(m71018VV())) {
                C15554ai.m70951h("ksadsdk_perf", "install_permission_times_per_day", m71018VV() + "_" + (Integer.parseInt(strArrSplit[1]) + 1));
                return;
            }
            C15554ai.m70951h("ksadsdk_perf", "install_permission_times_per_day", m71018VV() + "_1");
        } catch (Exception e) {
            C14994c.m68256w("PackageInstallHelper", Log.getStackTraceString(e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: VT */
    public static void m71016VT() {
        try {
            C15554ai.m70894a("ksadsdk_perf", "install_permission_times", C15554ai.m70920b("ksadsdk_perf", "install_permission_times", 0) + 1);
        } catch (Exception e) {
            C14994c.m68256w("PackageInstallHelper", Log.getStackTraceString(e));
        }
    }

    /* JADX INFO: renamed from: VU */
    private static int m71017VU() {
        try {
            return C15554ai.m70920b("ksadsdk_perf", "install_permission_times", 0);
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: VV */
    private static String m71018VV() {
        return new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());
    }
}
