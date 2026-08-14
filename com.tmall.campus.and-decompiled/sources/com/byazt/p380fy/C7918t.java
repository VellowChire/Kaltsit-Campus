package com.byazt.p380fy;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.byazt.aka.C7006w;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p515mb.C8894a;
import com.byazt.p534mz.C9039a;
import com.byazt.p534mz.C9040vf;
import com.byazt.p540nf.InterfaceC9133dt;
import com.byazt.p551nt.C9224cz;
import com.byazt.p551nt.C9226e;
import com.byazt.p551nt.C9238n;
import com.byazt.p551nt.C9248ww;
import com.byazt.p559ob.C9274vf;
import com.byazt.p567om.C9313a;
import com.byazt.p575oy.C9420y;
import com.byazt.p644rz.InterfaceC9855a;
import com.byazt.p670ta.C10096vf;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.C10171vf;
import com.byazt.p689tx.InterfaceC10175a;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p791yk.C10921t;
import com.byazt.p791yk.C10923w;
import com.byazt.p795yr.C10954vf;
import com.byazt.p817zn.C11144vf;
import com.byazt.p824zu.InterfaceC11205vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fy.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 19, 15})
public class C7918t {

    /* JADX INFO: renamed from: a */
    public static long f33973a = 0;

    /* JADX INFO: renamed from: dt */
    public static volatile boolean f33974dt = false;

    /* JADX INFO: renamed from: mj */
    public static long f33976mj = 0;

    /* JADX INFO: renamed from: t */
    public static boolean f33977t = false;

    /* JADX INFO: renamed from: y */
    public static long f33980y;

    /* JADX INFO: renamed from: i */
    public static AtomicBoolean f33975i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: vf */
    public static Runnable f33978vf = new Runnable() { // from class: com.byazt.fy.t.3
        @Override // java.lang.Runnable
        public void run() {
            C8651a.m40009vf("TMe", "--==-- queueSize: " + ((ThreadPoolExecutor) C8653i.m40033w()).getQueue().size());
            C8653i.m40031vf(C7918t.f33978vf, 5000L);
        }
    };

    /* JADX INFO: renamed from: w */
    public static final ComponentCallbacks f33979w = new ComponentCallbacks() { // from class: com.byazt.fy.t.4
        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(@NonNull Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            C10954vf.m53508vf().m53516a();
        }
    };

    /* JADX INFO: renamed from: com.byazt.fy.t$a */
    public interface a {

        /* JADX INFO: renamed from: vf */
        public static final String f33985vf = C9238n.m43555vf() + ".openadsdk.permission.TT_PANGOLIN";
    }

    /* JADX INFO: renamed from: vf */
    public static long m35102vf() {
        return f33973a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m35086a() {
        return f33977t;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m35100t() {
        return f33974dt;
    }

    /* JADX INFO: renamed from: h */
    private static void m35091h() {
        InterfaceC11205vf interfaceC11205vfM36881fj;
        if (!f33977t || (interfaceC11205vfM36881fj = C8157vf.m36867l().m36881fj()) == null) {
            return;
        }
        interfaceC11205vfM36881fj.mo26927vf();
        C8157vf.m36867l().m36916vf((InterfaceC11205vf) null);
    }

    /* JADX INFO: renamed from: vf */
    private static void m35111vf(boolean z) {
        f33977t = z;
        m35091h();
    }

    /* JADX INFO: renamed from: vf */
    public static void m35108vf(@NonNull C10171vf c10171vf, Context context, JSONObject jSONObject) {
        m35104vf(context);
        C7006w.m26945vf(jSONObject, "s-init_context");
        m35109vf(c10171vf, jSONObject);
        C7006w.m26945vf(jSONObject, "s-global_info_end");
        m35084a(context, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m35084a(final Context context, final JSONObject jSONObject) {
        C8651a.m40003dt("TTMediationSDK_SDK_Init", "msdk_init v1.............");
        m35111vf(true);
        f33973a = SystemClock.elapsedRealtime();
        m35098qa();
        C7917dt.m35072vf(context.getApplicationContext());
        C7006w.m26945vf(jSONObject, "s-prepare");
        m35110vf(jSONObject);
        C7006w.m26945vf(jSONObject, "s-local_cfg");
        if (C8155a.m36855a().m41511t()) {
            C8653i.m40030vf(new Runnable() { // from class: com.byazt.fy.t.1
                @Override // java.lang.Runnable
                public void run() {
                    C7918t.m35099t(context, jSONObject);
                    C7006w.m26945vf(jSONObject, "s-adlog2");
                    C10921t.m53276vf(C8155a.getContext());
                }
            });
        } else {
            m35099t(context, jSONObject);
        }
        f33974dt = true;
        C7006w.m26945vf(jSONObject, "s-adlog");
        C8155a.m36855a().m41530vf(true, jSONObject, new InterfaceC10175a() { // from class: com.byazt.fy.t.2
            @Override // com.byazt.p689tx.InterfaceC10175a
            /* JADX INFO: renamed from: vf */
            public void mo35115vf() {
                C8155a.m36855a().m41524vf((InterfaceC10175a) null);
                C8653i.m40019dt(new Runnable() { // from class: com.byazt.fy.t.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C9248ww.m43632vf(C9248ww.m43627a() + 1);
                        C10921t.m53276vf(C8155a.getContext());
                        C7918t.m35083a(context, C7918t.f33973a);
                        C7918t.m35096lg();
                    }
                });
                C7918t.m35093jq();
            }
        });
        m35085a(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static void m35099t(Context context, JSONObject jSONObject) {
        C10921t.m53279vf(context, jSONObject);
        C10921t.m53275vf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m35083a(Context context, long j) {
        if (!C7917dt.m35074vf()) {
            C8651a.m40009vf("TMe", "-----==---- 延时上报sdk_init");
            C7917dt.m35069vf(j);
        } else {
            C8651a.m40009vf("TMe", "-----==---- 正常上报sdk_init");
            C7917dt.m35064a(j);
        }
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: vf */
    private static void m35109vf(C10171vf c10171vf, JSONObject jSONObject) {
        C8157vf.m36867l().m36917vf(c10171vf.m49593h());
        C8157vf.m36867l().m36914vf(System.currentTimeMillis());
        C7006w.m26945vf(jSONObject, "s-global_info_1");
        C8157vf.m36867l().m36907t(c10171vf.m49600vf());
        C8157vf.m36867l().m36928w(c10171vf.m49589a());
        C8157vf.m36867l().m36909t(c10171vf.m49597lg());
        C8157vf.m36867l().m36890i(c10171vf.m49601w().m49565t());
        C8157vf.m36867l().m36929w(c10171vf.m49601w().m49561dt());
        C8157vf.m36867l().m36913vf(c10171vf.m49601w().m49560a());
        C8157vf.m36867l().m36924vf(c10171vf.m49601w().m49563i());
        C8157vf.m36867l().m36925vf(c10171vf.m49601w().m49567w());
        C8157vf.m36867l().m36879dt(c10171vf.m49601w().m49566vf());
        C8157vf.m36867l().m36878dt(c10171vf.m49590dt());
        C8157vf.m36867l().m36873a(c10171vf.m49594i());
        C8157vf.m36867l().m36889i(c10171vf.m49601w().m49564mj());
        C8157vf.m36867l().m36921vf(c10171vf.m49601w().m49568y());
        C8157vf.m36867l().m36915vf(c10171vf.m49592g(), true);
        C8157vf.m36867l().m36895mj(c10171vf.m49601w().m49562g());
        C8157vf.m36867l().m36872a(c10171vf.m49591fo());
        C8157vf.m36867l().m36908t(c10171vf.m49595ju());
        C8157vf.m36867l().m36896mj(c10171vf.m49603z());
        C7006w.m26945vf(jSONObject, "s-global_info_2");
        C8157vf.m36867l().m36922vf(c10171vf.m49596l());
        C7006w.m26945vf(jSONObject, "s-global_info_3");
        C8157vf.m36867l().m36934y(c10171vf.m49598mj().m49648a());
        C8157vf.m36867l().m36933y(c10171vf.m49598mj().m49651vf());
        C8157vf.m36867l().m36884g(c10171vf.m49598mj().m49650t());
        C8157vf.m36867l().m36882fo(c10171vf.m49598mj().m49649dt());
        if (c10171vf.m49595ju() != null) {
            try {
                C8157vf.m36867l().m36920vf((List<String>) c10171vf.m49595ju().get(MediationConstant.GM_EXTRA_KEY_PRIME_RIT_LIST));
            } catch (Throwable unused) {
            }
        }
        if (c10171vf.m49602y() != null) {
            C8157vf.m36867l().m36871a(c10171vf.m49602y().m49515vf());
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m35107vf(SparseArray<Object> sparseArray) {
        for (InterfaceC9133dt interfaceC9133dt : C9313a.m43996vf().m43999t()) {
            if (interfaceC9133dt != null) {
                try {
                    interfaceC9133dt.setPrivacyConfig(C8157vf.m36867l().m36875cp(), sparseArray);
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    public static String m35088dt() {
        try {
            InterfaceC9133dt interfaceC9133dtM44000vf = C9313a.m43996vf().m44000vf(MediationConstant.ADN_PANGLE);
            if (interfaceC9133dtM44000vf != null) {
                return interfaceC9133dtM44000vf.getNetworkSdkPluginVersion();
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m35104vf(Context context) {
        if (context != null) {
            C8155a.m36857vf(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lg */
    public static void m35096lg() {
        Application applicationM36859vf = C8155a.vf.m36859vf();
        if (applicationM36859vf == null) {
            C8651a.m40009vf(MediationConstant.TAG, "lowMemoryListener注册失败, app = null");
            return;
        }
        C8651a.m40009vf(MediationConstant.TAG, "lowMemoryListener注册成功");
        ComponentCallbacks componentCallbacks = f33979w;
        applicationM36859vf.unregisterComponentCallbacks(componentCallbacks);
        applicationM36859vf.registerComponentCallbacks(componentCallbacks);
    }

    /* JADX INFO: renamed from: qa */
    private static void m35098qa() {
        C8651a.m40009vf(MediationConstant.TAG, "AppStateListener开始注册");
        C11144vf c11144vfM44932t = C9420y.m44864qa().m44932t();
        if (c11144vfM44932t != null) {
            C8651a.m40009vf(MediationConstant.TAG, "AppStateListener注册成功");
            f33976mj = SystemClock.elapsedRealtime();
            c11144vfM44932t.m54668vf(new C11144vf.a() { // from class: com.byazt.fy.t.5
                @Override // com.byazt.p817zn.C11144vf.a
                public void onAppExit() {
                }

                @Override // com.byazt.p817zn.C11144vf.a
                public void onAppStart() {
                }

                @Override // com.byazt.p817zn.C11144vf.a
                public void onAppForeground() {
                    int iM49112i = C10096vf.m49112i();
                    C8651a.m40009vf(MediationConstant.TAG, "--==-- AppStateListener on foreground, ".concat(String.valueOf(iM49112i)));
                    long unused = C7918t.f33976mj = SystemClock.elapsedRealtime();
                    if (iM49112i != 2) {
                        C9274vf.m43823t();
                    }
                }

                @Override // com.byazt.p817zn.C11144vf.a
                public void onAppBackground() {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    long j = C10096vf.m49112i() != 2 ? C7918t.f33976mj > 0 ? jElapsedRealtime - C7918t.f33976mj : 0L : 0L;
                    C10923w.m53288a(j);
                    C8157vf.m36867l().m36870a(j);
                    C8651a.m40009vf(MediationConstant.TAG, "--==-- AppStateListener on background: " + j + ", " + C10096vf.m49112i());
                    if (jElapsedRealtime - C7918t.f33980y >= C3774b.f5560a) {
                        if (C10921t.m53271a()) {
                            long unused = C7918t.f33980y = jElapsedRealtime;
                            if (!C9226e.m43507vf(C8155a.getContext())) {
                                C7918t.m35087cz();
                                return;
                            } else {
                                C10921t.m53274t();
                                return;
                            }
                        }
                        return;
                    }
                    C8651a.m40000a(MediationConstant.TAG, "badkground too frequently ms: " + (jElapsedRealtime - C7918t.f33980y));
                }
            });
        }
        if (C8157vf.m36867l().m36887h()) {
            try {
                C8155a.getContext().registerReceiver(new vf(), new IntentFilter("com.bytedance.msdk.sdkinit.EventMultiFlushReceiver"), a.f33985vf, null);
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cz */
    public static void m35087cz() {
        if (C8155a.getContext() != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(C9238n.m43555vf());
                intent.setAction("com.bytedance.msdk.sdkinit.EventMultiFlushReceiver");
                intent.putExtra("b_msg_id", 1);
                C8155a.getContext().sendBroadcast(intent, a.f33985vf);
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.fy.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 19, 77})
    public static class vf extends BroadcastReceiver {
        private vf() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || C9420y.m44864qa().m44899gn()) {
                return;
            }
            C8651a.m40009vf(MediationConstant.TAG, "--==-- event multi receiver");
            if (intent.getIntExtra("b_msg_id", -1) == 1) {
                try {
                    if (C9226e.m43507vf(context)) {
                        C10921t.m53274t();
                    } else {
                        C8651a.m40009vf(MediationConstant.TAG, "--==-- event multi receiver not in main proc");
                    }
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m35092i() {
        Context context;
        if (f33975i.get()) {
            return;
        }
        C8651a.m40000a("TNCManager_GroMore", "初始化TNC initTTAdNetTNC：supportTNC：" + C8155a.m36855a().m41476f());
        if (C8155a.m36855a().m41476f() && (context = C8155a.getContext()) != null) {
            try {
                C9039a.m42502vf().m42503a().m53997vf(context, true, (InterfaceC9855a) new C9040vf(context));
            } catch (Exception unused) {
            }
            f33975i.set(true);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m35112w() {
        C8155a.m36855a().m41510t(1);
        if (!f33975i.get()) {
            m35092i();
        }
        Context context = C8155a.getContext();
        if (context == null) {
            return;
        }
        try {
            C8651a.m40000a("TNCManager_GroMore", "尝试刷新TNC tryRefreshTNCConfig");
            C9039a.m42502vf().m42503a().m53996vf(context, false);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m35110vf(JSONObject jSONObject) {
        try {
            C8155a.m36855a().mo41529vf(true, jSONObject);
        } catch (Throwable th) {
            C8651a.m40003dt(MediationConstant.TAG, "InitHelper-->initSetting->loadData Exception=" + th.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m35085a(JSONObject jSONObject) {
        C8894a.m41370vf(C8155a.m36855a()).m41394vf(0, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: jq */
    public static void m35093jq() {
        if (C8155a.m36855a().m41460ab()) {
            m35101tn();
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.byazt.fy.t.6
                @Override // java.lang.Runnable
                public void run() {
                    C7918t.m35101tn();
                }
            }, 2000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tn */
    public static void m35101tn() {
        if (C8155a.m36855a().m41494m()) {
            Map<String, String> mapM41489k = C8155a.m36855a().m41489k();
            C10923w.m53328vf((AbstractC10288t) null, (C10105a) null, C9224cz.m43495vf(), 1);
            C10923w.m53335vf(C9224cz.m43496vf(mapM41489k));
        }
    }
}
