package com.byazt.p370fm;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.byazt.p271az.C7069dg;
import com.byazt.p271az.C7072e;
import com.byazt.p281bi.C7239a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, 1476})
public class SiteGestureView extends View {

    /* JADX INFO: renamed from: a */
    public C7069dg f33417a;

    /* JADX INFO: renamed from: dt */
    public float f33418dt;

    /* JADX INFO: renamed from: i */
    public float f33419i;

    /* JADX INFO: renamed from: mj */
    public long f33420mj;

    /* JADX INFO: renamed from: t */
    public float f33421t;

    /* JADX INFO: renamed from: vf */
    public C7821cp f33422vf;

    /* JADX INFO: renamed from: w */
    public float f33423w;

    public SiteGestureView(Context context, C7069dg c7069dg, C7821cp c7821cp) {
        super(context);
        this.f33417a = c7069dg;
        this.f33422vf = c7821cp;
        setTag(2097610717, "click");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f33421t = C11112ab.m54235dt(getContext(), motionEvent.getX());
            this.f33418dt = C11112ab.m54235dt(getContext(), motionEvent.getY());
            this.f33419i = motionEvent.getRawX();
            this.f33423w = motionEvent.getRawY();
            this.f33420mj = System.currentTimeMillis();
            this.f33422vf.m34503vf(motionEvent);
            if (this.f33417a.m27751a() == -1) {
                C8826qa.m41136vf("xdy", "nt ad");
                return false;
            }
            if (!this.f33422vf.m34502t()) {
                C8826qa.m41136vf("xdy", "un ad");
                return false;
            }
        } else {
            if (action == 1) {
                this.f33422vf.m34500a();
                float fM54235dt = C11112ab.m54235dt(getContext(), motionEvent.getX());
                float fM54235dt2 = C11112ab.m54235dt(getContext(), motionEvent.getY());
                if (this.f33417a.m27753t() == 0.0d) {
                    C8826qa.m41136vf("xdy", "nh g");
                    m34454a(-1, motionEvent);
                    return true;
                }
                float f = fM54235dt - this.f33421t;
                float f2 = fM54235dt2 - this.f33418dt;
                float fAbs = Math.abs(f);
                float fAbs2 = Math.abs(f2);
                if (fAbs <= 3.0f && fAbs2 <= 3.0f) {
                    C8826qa.m41136vf("xdy", "c ad");
                    this.f33422vf.m34503vf(motionEvent);
                    return true;
                }
                double dM27753t = this.f33417a.m27753t();
                int iM27752dt = this.f33417a.m27752dt();
                if (fAbs > fAbs2) {
                    if (fAbs > dM27753t) {
                        long j = iM27752dt;
                        if (C7239a.m29909vf(j, 2L) && f < 0.0f) {
                            return m34455vf(2, motionEvent);
                        }
                        if (C7239a.m29909vf(j, 4L) && f > 0.0f) {
                            return m34455vf(4, motionEvent);
                        }
                    }
                } else if (fAbs2 > dM27753t) {
                    long j2 = iM27752dt;
                    if (C7239a.m29909vf(j2, 8L) && f2 < 0.0f) {
                        return m34455vf(8, motionEvent);
                    }
                    if (C7239a.m29909vf(j2, 16L) && f2 > 0.0f) {
                        return m34455vf(16, motionEvent);
                    }
                }
                return false;
            }
            if (action == 3) {
                C8826qa.m41136vf("xdy", "gesture cancel");
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m34455vf(int i, MotionEvent motionEvent) {
        if (this.f33417a.m27754vf() == 1 && this.f33422vf.m34507vf()) {
            C8826qa.m41136vf("xdy", i + " ad");
            this.f33422vf.m34503vf(motionEvent);
            return false;
        }
        C8826qa.m41136vf("xdy", i + " site");
        m34454a(i, motionEvent);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m34454a(int i, MotionEvent motionEvent) {
        int[] iArrM54287vf = C11112ab.m54287vf(this);
        C7072e c7072eM27821vf = new C7072e.vf().m27818vf("express_gesture_view").m27805dt(this.f33419i).m27810t(this.f33423w).m27801a(motionEvent.getRawX()).m27814vf(motionEvent.getRawY()).m27803a(this.f33420mj).m27811t(getWidth()).m27806dt(getHeight()).m27815vf(iArrM54287vf == null ? 0 : iArrM54287vf[0]).m27802a(iArrM54287vf != null ? iArrM54287vf[1] : 0).m27820vf(true).m27816vf(System.currentTimeMillis()).m27821vf();
        this.f33417a.m27755vf(i);
        this.f33422vf.m34504vf(this, 1, c7072eM27821vf, this.f33417a);
    }
}
