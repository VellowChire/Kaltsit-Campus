package com.byazt.sto;

import android.content.Context;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.byazt.p271az.C7072e;
import com.byazt.p271az.C7076fo;
import com.byazt.p575oy.C9390c;
import com.byazt.p636rr.C9836vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p698uh.AbstractC10217vf;
import com.byazt.p698uh.C10214a;
import com.byazt.p698uh.C10215dt;
import com.byazt.p763xd.C10666g;
import com.byazt.p817zn.C11117e;

/* JADX INFO: renamed from: com.byazt.sto.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 614, 71})
public abstract class AbstractViewOnClickListenerC10009dt implements View.OnClickListener, View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public static float f45080a = 0.0f;

    /* JADX INFO: renamed from: dt */
    public static float f45081dt = 0.0f;

    /* JADX INFO: renamed from: g */
    public static int f45082g = 8;

    /* JADX INFO: renamed from: i */
    public static long f45083i;

    /* JADX INFO: renamed from: t */
    public static float f45084t;

    /* JADX INFO: renamed from: vf */
    public static float f45085vf;

    /* JADX INFO: renamed from: w */
    public final Context f45087w;

    /* JADX INFO: renamed from: mj */
    public C7076fo f45086mj = new C7076fo();

    /* JADX INFO: renamed from: y */
    public final C10215dt f45088y = new C10215dt();

    /* JADX INFO: renamed from: dt */
    public void mo34527dt() {
    }

    /* JADX INFO: renamed from: i */
    public void mo34528i(int i) {
    }

    /* JADX INFO: renamed from: t */
    public void mo34529t() {
    }

    /* JADX INFO: renamed from: vf */
    public abstract void mo30494vf(View view, C7076fo c7076fo);

    /* JADX INFO: renamed from: vf */
    public void mo34531vf(C7072e c7072e) {
    }

    static {
        try {
            if (ViewConfiguration.get(C9390c.getContext()) != null) {
                f45082g = ViewConfiguration.get(C9390c.getContext()).getScaledTouchSlop();
            }
        } catch (Exception unused) {
        }
    }

    public AbstractViewOnClickListenerC10009dt(Context context) {
        if (context == null) {
            this.f45087w = C9390c.getContext();
        } else {
            this.f45087w = context;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (C10666g.m52113vf()) {
            mo30494vf(view, this.f45086mj);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(final View view, MotionEvent motionEvent) {
        int i;
        this.f45086mj.m27884t(motionEvent.getDeviceId());
        this.f45086mj.m27855a(motionEvent.getToolType(0));
        this.f45086mj.m27864dt(motionEvent.getSource());
        int actionMasked = motionEvent.getActionMasked();
        int i2 = 1;
        if (actionMasked == 0) {
            this.f45086mj.m27872i((int) motionEvent.getRawX());
            this.f45086mj.m27898w((int) motionEvent.getRawY());
            this.f45086mj.m27889vf(motionEvent.getRawX());
            this.f45086mj.m27854a(motionEvent.getRawY());
            this.f45086mj.m27891vf(System.currentTimeMillis());
            this.f45086mj.m27855a(motionEvent.getToolType(0));
            this.f45086mj.m27884t(motionEvent.getDeviceId());
            this.f45086mj.m27864dt(motionEvent.getSource());
            f45083i = System.currentTimeMillis();
            this.f45086mj.m27859a(true);
            C11117e.m54329vf(motionEvent);
            i = 0;
        } else if (actionMasked != 1) {
            i = 2;
            if (actionMasked == 2) {
                f45084t += Math.abs(motionEvent.getX() - f45085vf);
                f45081dt += Math.abs(motionEvent.getY() - f45080a);
                f45085vf = motionEvent.getX();
                f45080a = motionEvent.getY();
                long jCurrentTimeMillis = System.currentTimeMillis() - f45083i;
                this.f45086mj.m27883t(motionEvent.getRawX());
                this.f45086mj.m27863dt(motionEvent.getRawY());
                if (Math.abs(this.f45086mj.m27887tn() - this.f45086mj.m27900z()) >= f45082g || Math.abs(this.f45086mj.m27860c() - this.f45086mj.m27875l()) >= f45082g) {
                    this.f45086mj.m27859a(false);
                }
                if (jCurrentTimeMillis > 200) {
                    float f = f45084t;
                    int i3 = f45082g;
                    if (f > i3 || f45080a > i3) {
                    }
                }
            } else if (actionMasked != 3) {
                i2 = -1;
            } else {
                if (C9836vf.m47256vf(view) && C9836vf.m47254a(view)) {
                    view.post(new Runnable() { // from class: com.byazt.sto.dt.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (view.isShown()) {
                                AbstractViewOnClickListenerC10009dt abstractViewOnClickListenerC10009dt = AbstractViewOnClickListenerC10009dt.this;
                                abstractViewOnClickListenerC10009dt.mo30494vf(view, abstractViewOnClickListenerC10009dt.f45086mj);
                            }
                        }
                    });
                    return true;
                }
                i2 = 4;
            }
            i = i2;
        } else {
            this.f45086mj.m27883t(motionEvent.getRawX());
            this.f45086mj.m27863dt(motionEvent.getRawY());
            if (Math.abs(this.f45086mj.m27887tn() - this.f45086mj.m27900z()) >= f45082g || Math.abs(this.f45086mj.m27860c() - this.f45086mj.m27875l()) >= f45082g) {
                this.f45086mj.m27859a(false);
            }
            this.f45086mj.m27856a(System.currentTimeMillis());
            Context context = this.f45087w;
            if (context == null) {
                context = C9390c.getContext();
            }
            C10214a c10214a = (C10214a) m48344vf(C10214a.class);
            if (c10214a != null) {
                c10214a.m49877vf(this.f45086mj);
            }
            if (C9836vf.m47256vf(view)) {
                if (C9836vf.m47257vf(view, this.f45086mj.m27887tn(), this.f45086mj.m27860c(), this.f45086mj.m27900z(), this.f45086mj.m27875l())) {
                    return false;
                }
                if (C9836vf.m47254a(view)) {
                    mo30494vf(view, this.f45086mj);
                }
                return true;
            }
            if (c10214a != null) {
                Point point = new Point((int) this.f45086mj.m27887tn(), (int) this.f45086mj.m27860c());
                if (view != null && !c10214a.m49862vf(view, context) && c10214a.m49863vf((View) view.getParent(), point)) {
                    return true;
                }
            }
            i = 3;
        }
        this.f45086mj.m27874ju().put(motionEvent.getActionMasked(), new vf(i, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public <T extends AbstractC10217vf> T m48344vf(Class<T> cls) {
        return (T) this.f45088y.m49867vf(cls);
    }

    /* JADX INFO: renamed from: com.byazt.sto.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 614, 111})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public double f45091a;

        /* JADX INFO: renamed from: dt */
        public long f45092dt;

        /* JADX INFO: renamed from: t */
        public double f45093t;

        /* JADX INFO: renamed from: vf */
        public int f45094vf;

        public vf(int i, double d, double d2, long j) {
            this.f45094vf = i;
            this.f45091a = d;
            this.f45093t = d2;
            this.f45092dt = j;
        }
    }
}
