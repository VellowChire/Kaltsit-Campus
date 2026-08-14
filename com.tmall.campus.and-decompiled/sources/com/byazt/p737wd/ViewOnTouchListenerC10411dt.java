package com.byazt.p737wd;

import android.view.MotionEvent;
import android.view.View;
import com.byazt.p395gq.C8046dt;
import com.byazt.p446is.InterfaceC8421y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11201y;

/* JADX INFO: renamed from: com.byazt.wd.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 849, 71})
public class ViewOnTouchListenerC10411dt implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public float f47340a;

    /* JADX INFO: renamed from: dt */
    public float f47341dt;

    /* JADX INFO: renamed from: fo */
    public int f47342fo;

    /* JADX INFO: renamed from: g */
    public InterfaceC8421y f47343g;

    /* JADX INFO: renamed from: i */
    public boolean f47344i = true;

    /* JADX INFO: renamed from: mj */
    public float f47345mj;

    /* JADX INFO: renamed from: t */
    public float f47346t;

    /* JADX INFO: renamed from: vf */
    public float f47347vf;

    /* JADX INFO: renamed from: w */
    public float f47348w;

    /* JADX INFO: renamed from: y */
    public boolean f47349y;

    /* JADX INFO: renamed from: z */
    public boolean f47350z;

    public ViewOnTouchListenerC10411dt(InterfaceC8421y interfaceC8421y, int i, boolean z) {
        this.f47343g = interfaceC8421y;
        this.f47342fo = i;
        this.f47350z = z;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        InterfaceC8421y interfaceC8421y;
        InterfaceC8421y interfaceC8421y2;
        InterfaceC8421y interfaceC8421y3;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f47347vf = motionEvent.getX();
            this.f47340a = motionEvent.getY();
            this.f47348w = motionEvent.getY();
            this.f47344i = true;
        } else if (action != 1) {
            if (action == 2) {
                float y = motionEvent.getY();
                this.f47345mj = y;
                if (Math.abs(y - this.f47348w) > 10.0f) {
                    this.f47349y = true;
                }
                this.f47341dt = motionEvent.getX();
                this.f47346t = motionEvent.getY();
                if (Math.abs(this.f47341dt - this.f47347vf) > 8.0f || Math.abs(this.f47346t - this.f47340a) > 8.0f) {
                    this.f47344i = false;
                }
            }
        } else {
            if (!this.f47349y && !this.f47344i) {
                return false;
            }
            if (!this.f47350z && (interfaceC8421y3 = this.f47343g) != null) {
                interfaceC8421y3.mo38487vf();
            } else {
                int iM54951a = C11201y.m54951a(C8046dt.getContext(), Math.abs(this.f47345mj - this.f47348w));
                if (this.f47345mj - this.f47348w < 0.0f && iM54951a > this.f47342fo && (interfaceC8421y2 = this.f47343g) != null) {
                    interfaceC8421y2.mo38487vf();
                } else if (this.f47344i && (interfaceC8421y = this.f47343g) != null) {
                    interfaceC8421y.mo38487vf();
                }
            }
        }
        return true;
    }
}
