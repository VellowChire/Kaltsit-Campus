package com.byazt.p737wd;

import android.view.MotionEvent;
import android.view.View;
import com.byazt.p395gq.C8046dt;
import com.byazt.p446is.InteractViewContainer;
import com.byazt.p446is.InterfaceC8421y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11201y;

/* JADX INFO: renamed from: com.byazt.wd.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 849, 63})
public class ViewOnTouchListenerC10410a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public float f47334a;

    /* JADX INFO: renamed from: dt */
    public boolean f47335dt;

    /* JADX INFO: renamed from: i */
    public InteractViewContainer f47336i;

    /* JADX INFO: renamed from: t */
    public long f47337t;

    /* JADX INFO: renamed from: vf */
    public float f47338vf;

    /* JADX INFO: renamed from: w */
    public InterfaceC8421y f47339w;

    public ViewOnTouchListenerC10410a(InteractViewContainer interactViewContainer, InterfaceC8421y interfaceC8421y) {
        this.f47336i = interactViewContainer;
        this.f47339w = interfaceC8421y;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f47337t = System.currentTimeMillis();
            this.f47338vf = motionEvent.getX();
            this.f47334a = motionEvent.getY();
            this.f47336i.m38485i();
        } else if (action != 1) {
            if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (Math.abs(x - this.f47338vf) >= C11201y.m54956vf(C8046dt.getContext(), 10.0f) || Math.abs(y - this.f47334a) >= C11201y.m54956vf(C8046dt.getContext(), 10.0f)) {
                    this.f47335dt = true;
                    this.f47336i.m38488w();
                }
            }
        } else {
            if (this.f47335dt) {
                return false;
            }
            if (System.currentTimeMillis() - this.f47337t >= 1500) {
                InterfaceC8421y interfaceC8421y = this.f47339w;
                if (interfaceC8421y != null) {
                    interfaceC8421y.mo38487vf();
                }
            } else {
                this.f47336i.m38488w();
            }
        }
        return true;
    }
}
