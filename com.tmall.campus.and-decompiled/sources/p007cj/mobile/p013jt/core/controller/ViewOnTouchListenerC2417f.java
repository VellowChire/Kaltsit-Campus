package p007cj.mobile.p013jt.core.controller;

import android.view.MotionEvent;
import android.view.View;
import p007cj.mobile.p013jt.common.track.event.C2288b;

/* JADX INFO: renamed from: cj.mobile.jt.core.controller.f */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC2417f implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public int f3534a;

    /* JADX INFO: renamed from: b */
    public int f3535b;

    /* JADX INFO: renamed from: c */
    public int f3536c;

    /* JADX INFO: renamed from: d */
    public int f3537d;

    /* JADX INFO: renamed from: e */
    public boolean f3538e = false;

    /* JADX INFO: renamed from: f */
    public final C2288b f3539f;

    /* JADX INFO: renamed from: g */
    public final View f3540g;

    public ViewOnTouchListenerC2417f(View view, C2288b c2288b) {
        this.f3539f = c2288b;
        this.f3540g = view;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C2288b c2288b;
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f3534a = rawX;
            this.f3535b = rawY;
            this.f3536c = x;
            this.f3537d = y;
            this.f3538e = true;
            System.currentTimeMillis();
            return false;
        }
        if (action != 1 || !this.f3538e || (c2288b = this.f3539f) == null) {
            return false;
        }
        c2288b.m1459b();
        C2288b c2288b2 = this.f3539f;
        c2288b2.f3216o = 3;
        c2288b2.f3208g = this.f3534a;
        c2288b2.f3209h = this.f3535b;
        c2288b2.f3210i = rawX;
        c2288b2.f3211j = rawY;
        c2288b2.f3212k = this.f3536c;
        c2288b2.f3213l = this.f3537d;
        c2288b2.f3214m = x;
        c2288b2.f3215n = y;
        System.currentTimeMillis();
        this.f3539f.getClass();
        View view2 = this.f3540g;
        if (view2 == null) {
            return false;
        }
        this.f3539f.f3189d = view2.getWidth();
        this.f3539f.f3190e = this.f3540g.getHeight();
        return false;
    }
}
