package p007cj.mobile.p013jt.core.interfaces;

import android.view.View;
import android.view.ViewGroup;
import p007cj.mobile.p013jt.common.track.event.C2288b;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.controller.ViewOnTouchListenerC2417f;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a;

/* JADX INFO: renamed from: cj.mobile.jt.core.interfaces.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2438n {

    /* JADX INFO: renamed from: a */
    public final C2288b f3593a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2426b f3594b;

    /* JADX INFO: renamed from: c */
    public final C2468g0 f3595c;

    /* JADX INFO: renamed from: d */
    public ViewOnTouchListenerC2417f f3596d;

    /* JADX INFO: renamed from: e */
    public final JuTuiAdSlot f3597e;

    /* JADX INFO: renamed from: f */
    public InterfaceC2571a f3598f;

    /* JADX INFO: renamed from: g */
    public boolean f3599g = false;

    /* JADX INFO: renamed from: h */
    public View f3600h;

    public AbstractC2438n(C2468g0 c2468g0, InterfaceC2426b interfaceC2426b, JuTuiAdSlot juTuiAdSlot) {
        if (c2468g0 == null) {
            return;
        }
        this.f3595c = c2468g0;
        this.f3594b = interfaceC2426b;
        this.f3593a = new C2288b(3, c2468g0.m1691e());
        this.f3597e = juTuiAdSlot;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo1657a();

    /* JADX INFO: renamed from: a */
    public abstract void mo1658a(ViewGroup viewGroup);
}
