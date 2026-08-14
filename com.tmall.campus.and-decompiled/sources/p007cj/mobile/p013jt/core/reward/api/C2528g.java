package p007cj.mobile.p013jt.core.reward.api;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import p007cj.mobile.p013jt.common.lifecycle.C2167f;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2343q0;
import p007cj.mobile.p013jt.core.C2411b;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.interfaces.AbstractC2437m;
import p007cj.mobile.p013jt.core.interfaces.AbstractC2438n;
import p007cj.mobile.p013jt.core.interfaces.C2428d;
import p007cj.mobile.p013jt.core.interfaces.C2436l;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.p014ui.widget.C2590g0;
import p007cj.mobile.p013jt.core.p014ui.widget.C2622u0;

/* JADX INFO: renamed from: cj.mobile.jt.core.reward.api.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2528g extends AbstractC2437m {

    /* JADX INFO: renamed from: q */
    public int f3869q;

    /* JADX INFO: renamed from: r */
    public Activity f3870r;

    public C2528g(C2468g0 c2468g0, int i, JuTuiAdSlot juTuiAdSlot) {
        super(c2468g0, i, juTuiAdSlot);
        this.f3869q = 0;
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2437m
    /* JADX INFO: renamed from: a */
    public final void mo1640a() {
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
    public final void mo1646a(C2411b c2411b, InterfaceC2426b interfaceC2426b) {
        Context context = c2411b.f3525a;
        this.f3579c = interfaceC2426b;
        m1649b();
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2437m
    /* JADX INFO: renamed from: a */
    public final void mo1647a(C2436l c2436l) {
        this.f3579c = c2436l;
        m1649b();
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2437m
    /* JADX INFO: renamed from: a */
    public final void mo1643a(Activity activity, String str) {
        if (activity == null) {
            C2168a.m1338b("Activity is null");
            AdErrorCode adErrorCode = AdErrorCode.RENDER_INVALID_CONTEXT;
            InterfaceC2426b interfaceC2426b = this.f3579c;
            if (interfaceC2426b != null) {
                interfaceC2426b.onShowError(new AdError.Builder().fromAdErrorCode(adErrorCode).build());
                return;
            }
            return;
        }
        if (this.f3582f) {
            C2168a.m1338b("Ad had exposed");
            AdErrorCode adErrorCode2 = AdErrorCode.RENDER_HAD_EXPOSED;
            InterfaceC2426b interfaceC2426b2 = this.f3579c;
            if (interfaceC2426b2 != null) {
                interfaceC2426b2.onShowError(new AdError.Builder().fromAdErrorCode(adErrorCode2).build());
                return;
            }
            return;
        }
        if (this.f3578b == null) {
            this.f3578b = new C2527f(this, this.f3577a, this.f3579c, this.f3581e);
        }
        C2527f c2527f = (C2527f) this.f3578b;
        if (c2527f.f3600h == null) {
            C2168a.m1338b("Ad view is null");
            AdErrorCode adErrorCode3 = AdErrorCode.TEMPLATE_UNKNOWN;
            InterfaceC2426b interfaceC2426b3 = this.f3579c;
            if (interfaceC2426b3 != null) {
                interfaceC2426b3.onShowError(new AdError.Builder().fromAdErrorCode(adErrorCode3).build());
                return;
            }
            return;
        }
        this.f3869q = activity.getWindowManager().getDefaultDisplay().getRotation();
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(activity.getPackageName(), "cj.mobile.jt.core.ui.JuTuiVideoActivity"));
        intent.putExtra("uniqueId", str);
        activity.startActivity(intent);
        C2167f.m1329a().f3055i = new C2525d(c2527f, str);
        C2343q0.m1543a(this.f3577a.f3684a, 3);
        if (this.f3586j != null) {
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
        }
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2437m
    /* JADX INFO: renamed from: a */
    public final void mo1641a(float f, float f2, float f3) {
        super.mo1641a(f, f2, f3);
        AbstractC2438n abstractC2438n = this.f3578b;
        if (abstractC2438n instanceof C2527f) {
            C2590g0 c2590g0 = (C2590g0) ((C2527f) abstractC2438n).f3598f;
            c2590g0.f4068o = true;
            C2622u0 c2622u0 = c2590g0.f4060g;
            if (c2622u0 == null || c2622u0.getVisibility() != 0) {
                return;
            }
            c2590g0.f4060g.setVisibility(8);
        }
    }
}
