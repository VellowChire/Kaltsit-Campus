package com.byazt.p737wd;

import android.view.MotionEvent;
import android.view.View;
import com.byazt.p446is.InterfaceC8421y;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.wd.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 849, 80})
public class ViewOnTouchListenerC10416w implements View.OnTouchListener {

    /* JADX INFO: renamed from: t */
    public static int f47393t = 10;

    /* JADX INFO: renamed from: a */
    public float f47394a;

    /* JADX INFO: renamed from: dt */
    public boolean f47395dt;

    /* JADX INFO: renamed from: i */
    public InterfaceC8421y f47396i;

    /* JADX INFO: renamed from: vf */
    public float f47397vf;

    public ViewOnTouchListenerC10416w(InterfaceC8421y interfaceC8421y) {
        this.f47396i = interfaceC8421y;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f47397vf = motionEvent.getX();
            this.f47394a = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (Math.abs(x - this.f47397vf) >= f47393t || Math.abs(y - this.f47394a) >= f47393t) {
                    this.f47395dt = true;
                }
            } else if (action == 3) {
                this.f47395dt = false;
            }
        } else {
            if (this.f47395dt) {
                this.f47395dt = false;
                return false;
            }
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (Math.abs(x2 - this.f47397vf) >= f47393t || Math.abs(y2 - this.f47394a) >= f47393t) {
                this.f47395dt = false;
            } else {
                InterfaceC8421y interfaceC8421y = this.f47396i;
                if (interfaceC8421y != null) {
                    interfaceC8421y.mo38487vf();
                }
            }
        }
        return true;
    }
}
