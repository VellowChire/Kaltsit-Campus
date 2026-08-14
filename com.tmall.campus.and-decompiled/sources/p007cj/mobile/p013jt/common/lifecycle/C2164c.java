package p007cj.mobile.p013jt.common.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2301b1;
import p007cj.mobile.p013jt.common.utils.C2324j0;
import p007cj.mobile.p013jt.common.utils.RunnableC2321i0;
import p007cj.mobile.p013jt.core.controller.ViewOnTouchListenerC2417f;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b;
import p007cj.mobile.p013jt.core.modle.InterfaceC2507z;
import p007cj.mobile.p013jt.core.p014ui.widget.C2590g0;
import p007cj.mobile.p013jt.core.p014ui.widget.C2607n;
import p007cj.mobile.p013jt.core.p014ui.widget.C2617s;
import p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a;
import p007cj.mobile.p013jt.core.reward.api.C2525d;
import p007cj.mobile.p013jt.core.reward.api.C2527f;
import p007cj.mobile.p013jt.core.reward.api.C2528g;
import p007cj.mobile.p013jt.core.reward.api.ViewOnClickListenerC2526e;

/* JADX INFO: renamed from: cj.mobile.jt.common.lifecycle.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2164c implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2167f f3042a;

    public C2164c(C2167f c2167f) {
        this.f3042a = c2167f;
    }

    /* JADX INFO: renamed from: a */
    public final void m1327a(Activity activity) {
        long jElapsedRealtime;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        C2167f c2167f = this.f3042a;
        synchronized (c2167f.f3053g) {
            try {
                if (c2167f.f3052f.isEmpty()) {
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                } else {
                    for (int size = c2167f.f3052f.size() - 1; size >= 0; size--) {
                        C2165d c2165d = (C2165d) c2167f.f3052f.get(size);
                        if (c2165d != null && "onStopped".equals(c2165d.f3043a)) {
                            jElapsedRealtime = c2165d.f3044b;
                        }
                    }
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                }
            } finally {
            }
        }
        long j = jElapsedRealtime2 - jElapsedRealtime;
        C2167f.m1331a(this.f3042a, "handleNormalResume sessionTime -->" + j);
        InterfaceC2166e interfaceC2166e = this.f3042a.f3051e;
        if (interfaceC2166e != null) {
            C2590g0 c2590g0 = (C2590g0) interfaceC2166e;
            if ((activity == null || activity.equals(c2590g0.f4066m)) && c2590g0.f4068o) {
                c2590g0.f4068o = false;
                long j2 = c2590g0.f4067n + j;
                c2590g0.f4067n = j2;
                int iMax = (int) Math.max(0L, ((long) c2590g0.f4065l) - j2);
                C2617s c2617s = c2590g0.f4062i;
                if (c2617s.f4156u != null) {
                    c2617s.f4149n = iMax;
                    c2617s.invalidate();
                }
                int i = iMax / 1000;
                int i2 = i + 1;
                if (i == 0) {
                    C2607n c2607n = c2590g0.f4061h;
                    FrameLayout frameLayout = c2607n.f4099c;
                    if (frameLayout != null) {
                        frameLayout.setVisibility(8);
                    }
                    FrameLayout frameLayout2 = c2607n.f4107k;
                    if (frameLayout2 != null) {
                        frameLayout2.setVisibility(8);
                    }
                    FrameLayout frameLayout3 = c2607n.f4101e;
                    if (frameLayout3 != null) {
                        frameLayout3.setVisibility(8);
                    }
                    FrameLayout frameLayout4 = c2607n.f4100d;
                    if (frameLayout4 != null) {
                        frameLayout4.setVisibility(0);
                    }
                    TextView textView = c2607n.f4102f;
                    if (textView != null) {
                        textView.setText("返回继续体验");
                    }
                    TextView textView2 = c2607n.f4105i;
                    if (textView2 != null) {
                        textView2.setVisibility(8);
                    }
                    InterfaceC2507z interfaceC2507z = c2590g0.f4063j.f3663g;
                    if (interfaceC2507z != null) {
                        interfaceC2507z.mo1662a(1);
                    }
                } else {
                    C2607n c2607n2 = c2590g0.f4061h;
                    FrameLayout frameLayout5 = c2607n2.f4099c;
                    if (frameLayout5 != null) {
                        frameLayout5.setVisibility(8);
                    }
                    FrameLayout frameLayout6 = c2607n2.f4107k;
                    if (frameLayout6 != null) {
                        frameLayout6.setVisibility(8);
                    }
                    FrameLayout frameLayout7 = c2607n2.f4100d;
                    if (frameLayout7 != null) {
                        frameLayout7.setVisibility(8);
                    }
                    FrameLayout frameLayout8 = c2607n2.f4101e;
                    if (frameLayout8 != null) {
                        frameLayout8.setVisibility(0);
                    }
                    TextView textView3 = c2607n2.f4102f;
                    if (textView3 != null) {
                        textView3.setText("返回继续体验");
                    }
                    TextView textView4 = c2607n2.f4105i;
                    if (textView4 != null) {
                        textView4.setVisibility(0);
                    }
                    C2607n c2607n3 = c2590g0.f4061h;
                    TextView textView5 = c2607n3.f4105i;
                    if (textView5 != null) {
                        textView5.setText(String.format("仅剩%d秒，即可成功领取奖励", Integer.valueOf(i2)));
                    }
                    TextView textView6 = c2607n3.f4104h;
                    if (textView6 != null) {
                        textView6.setText(String.valueOf(i2));
                    }
                }
                C2168a.m1335a("Session time calculated - duration: " + j + "ms, monitorTime: " + c2590g0.f4065l + "ms, preDuration: " + c2590g0.f4067n + "ms");
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        C2525d c2525d = this.f3042a.f3055i;
        if (c2525d != null) {
            C2527f c2527f = c2525d.f3866b;
            String str = c2525d.f3865a;
            c2527f.getClass();
            if (activity.getComponentName().getClassName().equals("cj.mobile.jt.core.ui.JuTuiVideoActivity") && str.equals(activity.getIntent().getStringExtra("uniqueId"))) {
                c2527f.f3868i.f3870r = activity;
                InterfaceC2571a interfaceC2571a = c2527f.f3598f;
                if (interfaceC2571a != null && interfaceC2571a.getRoot() != null) {
                    ViewParent parent = c2527f.f3598f.getRoot().getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(c2527f.f3598f.getRoot());
                    }
                    c2527f.f3868i.f3870r.setContentView(c2527f.f3598f.getRoot());
                    InterfaceC2571a interfaceC2571a2 = c2527f.f3598f;
                    if (interfaceC2571a2 instanceof C2590g0) {
                        ((C2590g0) interfaceC2571a2).setTargetActivity(c2527f.f3868i.f3870r);
                    }
                }
                View hotRegionView = c2527f.f3598f.getHotRegionView();
                if (hotRegionView != null) {
                    ViewOnTouchListenerC2417f viewOnTouchListenerC2417f = c2527f.f3596d;
                    if (viewOnTouchListenerC2417f != null) {
                        hotRegionView.setOnTouchListener(viewOnTouchListenerC2417f);
                    }
                    hotRegionView.setOnClickListener(new ViewOnClickListenerC2526e(c2527f));
                }
                InterfaceC2571a interfaceC2571a3 = c2527f.f3598f;
                if (interfaceC2571a3 instanceof C2590g0) {
                    View biuBiuView = ((C2590g0) interfaceC2571a3).getBiuBiuView();
                    if (biuBiuView != null) {
                        ViewOnTouchListenerC2417f viewOnTouchListenerC2417f2 = c2527f.f3596d;
                        if (viewOnTouchListenerC2417f2 != null) {
                            biuBiuView.setOnTouchListener(viewOnTouchListenerC2417f2);
                        }
                        biuBiuView.setOnClickListener(new ViewOnClickListenerC2526e(c2527f));
                    }
                    View rewardView = ((C2590g0) c2527f.f3598f).getRewardView();
                    if (rewardView != null) {
                        ViewOnTouchListenerC2417f viewOnTouchListenerC2417f3 = c2527f.f3596d;
                        if (viewOnTouchListenerC2417f3 != null) {
                            rewardView.setOnTouchListener(viewOnTouchListenerC2417f3);
                        }
                        rewardView.setOnClickListener(new ViewOnClickListenerC2526e(c2527f));
                    }
                }
                try {
                    C2528g c2528g = c2527f.f3868i;
                    Activity activity2 = c2528g.f3870r;
                    int i = c2528g.f3869q;
                    if (i == 0) {
                        activity2.setRequestedOrientation(1);
                    } else if (i == 1) {
                        activity2.setRequestedOrientation(0);
                    } else if (i == 2) {
                        activity2.setRequestedOrientation(9);
                    } else if (i != 3) {
                        activity2.setRequestedOrientation(1);
                    } else {
                        activity2.setRequestedOrientation(8);
                    }
                    activity.getWindow().setFlags(1024, 1024);
                } catch (Exception unused) {
                    C2168a.m1338b("Failed to set activity orientation");
                    Activity activity3 = c2527f.f3868i.f3870r;
                    if (activity3 != null) {
                        activity3.finish();
                    }
                }
                c2527f.f3868i.m1655h();
                C2528g c2528g2 = c2527f.f3868i;
                c2528g2.m1644a(((C2527f) c2528g2.f3578b).f3600h);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        C2324j0 c2324j0M1511a = C2324j0.m1511a();
        synchronized (c2324j0M1511a.f3289b) {
            try {
                List list = (List) c2324j0M1511a.f3289b.remove(activity);
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        RunnableC2321i0 runnableC2321i0 = (RunnableC2321i0) ((WeakReference) it.next()).get();
                        if (runnableC2321i0 != null) {
                            runnableC2321i0.f3279d = true;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C2525d c2525d = this.f3042a.f3055i;
        if (c2525d != null) {
            C2527f c2527f = c2525d.f3866b;
            c2527f.getClass();
            try {
                C2168a.m1335a("handleActivityDestroyed " + activity);
                if (activity == c2527f.f3868i.f3870r) {
                    C2167f.m1329a().f3055i = null;
                    InterfaceC2426b interfaceC2426b = c2527f.f3594b;
                    if (interfaceC2426b != null) {
                        interfaceC2426b.onAdDismissed();
                    }
                    c2527f.f3868i.mo1656i();
                    c2527f.f3868i.f3870r = null;
                }
            } catch (Throwable unused) {
                C2168a.m1338b("Error handling activity destroyed");
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        C2167f.m1331a(this.f3042a, "onActivityPaused " + activity);
        C2167f.m1330a(this.f3042a, new C2165d("onPaused", SystemClock.elapsedRealtime()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        C2167f.m1331a(this.f3042a, "onActivityResumed " + activity + "; " + this.f3042a.f3047a.get());
        synchronized (this.f3042a.f3053g) {
            try {
                if (this.f3042a.f3052f.isEmpty()) {
                    this.f3042a.f3047a.incrementAndGet();
                    C2163b c2163b = this.f3042a.f3049c;
                    if (c2163b != null) {
                        c2163b.mo1326b();
                    }
                    C2167f.m1330a(this.f3042a, new C2165d("onResumed", SystemClock.elapsedRealtime()));
                    return;
                }
                C2165d c2165d = (C2165d) this.f3042a.f3052f.get(r1.size() - 1);
                if (c2165d == null) {
                    return;
                }
                if ("onPaused".equals(c2165d.f3043a)) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - c2165d.f3044b;
                    C2167f.m1331a(this.f3042a, "handleResumeFromPause backgroundTime -->" + jElapsedRealtime);
                    this.f3042a.getClass();
                } else {
                    m1327a(activity);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        C2163b c2163b;
        int andIncrement = this.f3042a.f3047a.getAndIncrement();
        C2167f.m1331a(this.f3042a, "onActivityStarted " + activity + "; " + andIncrement);
        if (andIncrement == 0 && (c2163b = this.f3042a.f3049c) != null) {
            c2163b.mo1326b();
        }
        C2167f.m1330a(this.f3042a, new C2165d("onStarted", SystemClock.elapsedRealtime()));
        this.f3042a.f3054h.add(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        InterfaceC2166e interfaceC2166e;
        C2163b c2163b;
        this.f3042a.f3054h.remove(activity);
        if (this.f3042a.f3052f.isEmpty()) {
            return;
        }
        int iDecrementAndGet = this.f3042a.f3047a.decrementAndGet();
        C2167f.m1331a(this.f3042a, "onActivityStopped " + activity + "; " + iDecrementAndGet);
        if (iDecrementAndGet <= 0 && (c2163b = this.f3042a.f3049c) != null) {
            c2163b.mo1325a();
            this.f3042a.f3047a.set(0);
        }
        boolean zM1467a = C2301b1.m1467a(activity);
        synchronized (this.f3042a.f3053g) {
            try {
                C2167f.m1331a(this.f3042a, "lifecycleEvents no event?  " + this.f3042a.f3052f.isEmpty());
                if (!this.f3042a.f3052f.isEmpty()) {
                    C2165d c2165d = (C2165d) this.f3042a.f3052f.get(r0.size() - 1);
                    if (c2165d != null) {
                        long jElapsedRealtime = SystemClock.elapsedRealtime() - c2165d.f3044b;
                        if ("onPaused".equals(c2165d.f3043a)) {
                            m1328a(activity, jElapsedRealtime, zM1467a);
                        } else if ("onResumed".equals(c2165d.f3043a) && (interfaceC2166e = this.f3042a.f3051e) != null) {
                            C2168a.m1335a("Session ended - duration: " + jElapsedRealtime + "ms, monitorTime: " + ((C2590g0) interfaceC2166e).f4065l + "ms");
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f3042a.f3047a.get() == 0) {
            this.f3042a.f3052f.clear();
        }
        C2167f.m1330a(this.f3042a, new C2165d("onStopped", SystemClock.elapsedRealtime(), zM1467a));
    }

    /* JADX INFO: renamed from: a */
    public final void m1328a(Activity activity, long j, boolean z) {
        InterfaceC2166e interfaceC2166e;
        C2167f.m1331a(this.f3042a, "handleStoppedFromPause duration " + j + " ; isScreenOn " + z);
        if (j >= 1000) {
            this.f3042a.getClass();
            if (!z || (interfaceC2166e = this.f3042a.f3051e) == null) {
                return;
            }
            C2168a.m1335a("Session ended - duration: " + j + "ms, monitorTime: " + ((C2590g0) interfaceC2166e).f4065l + "ms");
            return;
        }
        this.f3042a.getClass();
    }
}
