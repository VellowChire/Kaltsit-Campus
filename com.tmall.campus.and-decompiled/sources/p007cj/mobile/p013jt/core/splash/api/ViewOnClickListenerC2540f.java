package p007cj.mobile.p013jt.core.splash.api;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import p007cj.mobile.p013jt.common.track.event.C2288b;
import p007cj.mobile.p013jt.common.utils.C2361z0;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a;

/* JADX INFO: renamed from: cj.mobile.jt.core.splash.api.f */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC2540f implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2541g f3903a;

    public ViewOnClickListenerC2540f(C2541g c2541g) {
        this.f3903a = c2541g;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Rect rectM1561a;
        C2541g c2541g = this.f3903a;
        InterfaceC2571a interfaceC2571a = c2541g.f3598f;
        Rect rectM1561a2 = null;
        if (interfaceC2571a == null || interfaceC2571a.getHotRegionView() == null) {
            rectM1561a = null;
        } else {
            rectM1561a = new Rect();
            c2541g.f3598f.getHotRegionView().getGlobalVisibleRect(rectM1561a);
        }
        InterfaceC2571a interfaceC2571a2 = c2541g.f3598f;
        if (interfaceC2571a2 != null && interfaceC2571a2.getShakeView() != null) {
            rectM1561a2 = new Rect();
            c2541g.f3598f.getShakeView().getGlobalVisibleRect(rectM1561a2);
        }
        if (rectM1561a != null || rectM1561a2 != null) {
            C2468g0 c2468g0 = c2541g.f3595c;
            if (c2468g0 != null) {
                float f = (float) c2468g0.f3686c.f3752a;
                rectM1561a2 = C2361z0.m1561a(rectM1561a2, f);
                rectM1561a = C2361z0.m1561a(rectM1561a, f);
            }
            Rect[] rectArr = {rectM1561a2, rectM1561a};
            C2288b c2288b = c2541g.f3593a;
            Point point = new Point(c2288b.f3214m, c2288b.f3215n);
            for (int i = 0; i < 2; i++) {
                Rect rect = rectArr[i];
                if (rect == null || !rect.contains(point.x, point.y)) {
                }
            }
            return;
        }
        this.f3903a.f3905j.mo1654g();
    }
}
