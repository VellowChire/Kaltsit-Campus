package p007cj.mobile.p013jt.core.interstitial.api;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.IBinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import p007cj.mobile.p013jt.common.lifecycle.C2167f;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.track.C2283b;
import p007cj.mobile.p013jt.common.track.event.C2288b;
import p007cj.mobile.p013jt.common.utils.C2308e;
import p007cj.mobile.p013jt.common.utils.C2343q0;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.interfaces.AbstractC2437m;
import p007cj.mobile.p013jt.core.interfaces.AbstractC2438n;
import p007cj.mobile.p013jt.core.interfaces.C2428d;
import p007cj.mobile.p013jt.core.interfaces.C2436l;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.p014ui.C2550a;
import p007cj.mobile.p013jt.core.p014ui.C2551b;
import p007cj.mobile.p013jt.core.p014ui.widget.C2630y0;
import p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a;
import p007cj.mobile.p013jt.core.utils.C2640h;

/* JADX INFO: renamed from: cj.mobile.jt.core.interstitial.api.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2450h extends AbstractC2437m {
    public C2450h(C2468g0 c2468g0, int i, JuTuiAdSlot juTuiAdSlot) {
        super(c2468g0, i, juTuiAdSlot);
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2437m
    /* JADX INFO: renamed from: a */
    public final void mo1647a(C2436l c2436l) {
        this.f3579c = c2436l;
        m1649b();
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2437m
    /* JADX INFO: renamed from: g */
    public final void mo1654g() {
        AbstractC2438n abstractC2438n;
        C2288b c2288b;
        boolean zM1652e = m1652e();
        AbstractC2438n abstractC2438n2 = this.f3578b;
        if (abstractC2438n2 != null && (c2288b = abstractC2438n2.f3593a) != null) {
            c2288b.f3217p = zM1652e ? 1 : 0;
        }
        if (abstractC2438n2 != null && this.f3577a != null) {
            C2308e.m1472a(JuTuiAdSdk.getAppContext(), this.f3577a, this.f3578b.f3593a, new C2443a(this, zM1652e));
        }
        if (this.f3579c == null || this.f3583g) {
            return;
        }
        if (zM1652e) {
            this.f3579c.onAdClicked();
        }
        this.f3583g = true;
        C2640h c2640h = this.f3586j;
        if (c2640h != null) {
            c2640h.f4208c = true;
        }
        C2468g0 c2468g0 = this.f3577a;
        if (c2468g0 == null || (abstractC2438n = this.f3578b) == null) {
            return;
        }
        C2283b.m1456a(c2468g0.f3687d.f3778f, abstractC2438n.f3593a);
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2437m
    /* JADX INFO: renamed from: i */
    public final void mo1656i() {
        super.mo1656i();
        if (this.f3579c != null) {
            this.f3579c = null;
        }
        AbstractC2438n abstractC2438n = this.f3578b;
        if (abstractC2438n != null) {
            abstractC2438n.mo1657a();
        }
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2437m
    /* JADX INFO: renamed from: a */
    public final void mo1642a(Activity activity) {
        AbstractC2438n abstractC2438n;
        InterfaceC2426b interfaceC2426b;
        if (activity != null && !activity.isFinishing()) {
            if (activity.isDestroyed()) {
                C2168a.m1338b("Activity is destroyed when showing interstitial ad");
                InterfaceC2426b interfaceC2426b2 = this.f3579c;
                if (interfaceC2426b2 != null) {
                    interfaceC2426b2.onShowError(new AdError.Builder().fromAdErrorCode(AdErrorCode.RENDER_INVALID_CONTAINER).build());
                    return;
                }
                return;
            }
            if (this.f3578b == null) {
                this.f3578b = new C2449g(this, this.f3577a, this.f3579c, this.f3581e);
            }
            AbstractC2438n abstractC2438n2 = this.f3578b;
            if (abstractC2438n2.f3600h == null && (interfaceC2426b = this.f3579c) != null) {
                interfaceC2426b.onShowError(new AdError.Builder().fromAdErrorCode(AdErrorCode.TEMPLATE_UNKNOWN).build());
                return;
            }
            C2449g c2449g = (C2449g) abstractC2438n2;
            if (activity.isFinishing()) {
                InterfaceC2426b interfaceC2426b3 = c2449g.f3594b;
                if (interfaceC2426b3 != null) {
                    interfaceC2426b3.onShowError(new AdError.Builder().fromAdErrorCode(AdErrorCode.RENDER_INVALID_CONTEXT).build());
                }
            } else if (activity.isDestroyed()) {
                InterfaceC2426b interfaceC2426b4 = c2449g.f3594b;
                if (interfaceC2426b4 != null) {
                    interfaceC2426b4.onShowError(new AdError.Builder().fromAdErrorCode(AdErrorCode.RENDER_INVALID_CONTEXT).build());
                }
            } else if (activity.getWindow() == null) {
                InterfaceC2426b interfaceC2426b5 = c2449g.f3594b;
                if (interfaceC2426b5 != null) {
                    interfaceC2426b5.onShowError(new AdError.Builder().fromAdErrorCode(AdErrorCode.RENDER_WINDOW_TOKEN).build());
                }
            } else {
                View decorView = activity.getWindow().getDecorView();
                if (decorView != null && decorView.getWindowToken() != null) {
                    if (c2449g.f3598f.getRoot() != null && c2449g.f3598f.getRoot().getParent() != null) {
                        ((ViewGroup) c2449g.f3598f.getRoot().getParent()).removeView(c2449g.f3598f.getRoot());
                    }
                    C2551b c2551b = new C2551b(c2449g.f3598f.getRoot());
                    c2449g.f3616i = c2551b;
                    c2551b.f3935f = new C2447e(c2449g);
                    View decorView2 = activity.getWindow().getDecorView();
                    if (!c2551b.f3932c && c2551b.f3933d != null) {
                        c2551b.f3932c = true;
                        IBinder windowToken = decorView2.getWindowToken();
                        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                        layoutParams.flags = 201327104;
                        layoutParams.type = 1000;
                        layoutParams.token = windowToken;
                        layoutParams.format = -3;
                        layoutParams.gravity = 17;
                        View view = c2551b.f3933d;
                        if (view != null && c2551b.f3931b != null) {
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                            layoutParams2.gravity = 17;
                            C2550a c2550a = new C2550a(c2551b, view.getContext());
                            c2550a.addView(view, layoutParams2);
                            c2550a.setClipChildren(false);
                            c2550a.setClipToPadding(false);
                            c2550a.setBackgroundColor(Color.parseColor("#80000000"));
                            c2550a.invalidate();
                            c2551b.f3934e = c2550a;
                        }
                        layoutParams.x = 0;
                        layoutParams.y = 0;
                        try {
                            Context context = c2551b.f3931b;
                            if (context != null) {
                                layoutParams.packageName = context.getPackageName();
                            }
                            c2551b.f3934e.setFitsSystemWindows(true);
                            c2551b.f3930a.addView(c2551b.f3934e, layoutParams);
                        } catch (Exception e) {
                            e.printStackTrace();
                            c2551b.f3932c = false;
                        }
                    }
                    C2551b c2551b2 = c2449g.f3616i;
                    View view2 = c2551b2.f3933d;
                    if (view2 != null) {
                        view2.setOnTouchListener(c2449g.f3596d);
                        c2449g.f3616i.f3933d.setOnClickListener(new ViewOnClickListenerC2448f(c2449g));
                    } else {
                        c2551b2.f3934e.setOnTouchListener(c2449g.f3596d);
                        c2449g.f3616i.f3934e.setOnClickListener(new ViewOnClickListenerC2448f(c2449g));
                    }
                    c2449g.f3617j.m1655h();
                    C2450h c2450h = c2449g.f3617j;
                    c2450h.m1644a(((C2449g) c2450h.f3578b).f3600h);
                } else {
                    C2168a.m1338b("Window token is null, Activity may not have gained focus yet");
                    InterfaceC2426b interfaceC2426b6 = c2449g.f3594b;
                    if (interfaceC2426b6 != null) {
                        interfaceC2426b6.onShowError(new AdError.Builder().fromAdErrorCode(AdErrorCode.RENDER_WINDOW_TOKEN).build());
                    }
                }
            }
            C2343q0.m1543a(this.f3577a.f3684a, 3);
            if (this.f3586j == null || (abstractC2438n = this.f3578b) == null) {
                return;
            }
            InterfaceC2571a interfaceC2571a = abstractC2438n.f3598f;
            if ((interfaceC2571a != null ? interfaceC2571a.getShakeView() : null) != null) {
                C2167f c2167fM1329a = C2167f.m1329a();
                C2428d c2428d = this.f3591o;
                if (c2428d != null) {
                    if (!c2167fM1329a.f3050d.contains(c2428d)) {
                        c2167fM1329a.f3050d.add(c2428d);
                    }
                } else {
                    c2167fM1329a.getClass();
                }
                this.f3586j.m1811a(this.f3577a, this.f3592p);
                InterfaceC2571a interfaceC2571a2 = this.f3578b.f3598f;
                C2630y0 shakeView = interfaceC2571a2 != null ? interfaceC2571a2.getShakeView() : null;
                if (shakeView.getVisibility() == 0) {
                    return;
                }
                shakeView.setVisibility(0);
                shakeView.m1804c();
                return;
            }
            return;
        }
        C2168a.m1338b("Activity is invalid when showing interstitial ad");
        InterfaceC2426b interfaceC2426b7 = this.f3579c;
        if (interfaceC2426b7 != null) {
            interfaceC2426b7.onShowError(new AdError.Builder().fromAdErrorCode(AdErrorCode.RENDER_INVALID_CONTAINER).build());
        }
    }
}
