package com.byazt.p737wd;

import android.view.MotionEvent;
import android.view.View;
import com.byazt.p395gq.C8046dt;
import com.byazt.p446is.InterfaceC8421y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11201y;

/* JADX INFO: renamed from: com.byazt.wd.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 849, 15})
public class ViewOnTouchListenerC10414t implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public float f47372a;

    /* JADX INFO: renamed from: dt */
    public float f47373dt;

    /* JADX INFO: renamed from: g */
    public boolean f47374g;

    /* JADX INFO: renamed from: i */
    public boolean f47375i;

    /* JADX INFO: renamed from: mj */
    public int f47376mj;

    /* JADX INFO: renamed from: t */
    public float f47377t;

    /* JADX INFO: renamed from: vf */
    public float f47378vf;

    /* JADX INFO: renamed from: w */
    public InterfaceC8421y f47379w;

    /* JADX INFO: renamed from: y */
    public boolean f47380y;

    public ViewOnTouchListenerC10414t(InterfaceC8421y interfaceC8421y) {
        this(interfaceC8421y, 5);
    }

    public ViewOnTouchListenerC10414t(InterfaceC8421y interfaceC8421y, int i) {
        this.f47376mj = 5;
        this.f47380y = true;
        this.f47379w = interfaceC8421y;
        if (i > 0) {
            this.f47376mj = i;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        InterfaceC8421y interfaceC8421y;
        InterfaceC8421y interfaceC8421y2;
        InterfaceC8421y interfaceC8421y3;
        if (this.f47374g) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f47378vf = motionEvent.getX();
            this.f47372a = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                this.f47373dt = motionEvent.getX();
                this.f47377t = motionEvent.getY();
                if (Math.abs(this.f47373dt - this.f47378vf) > 10.0f) {
                    this.f47375i = true;
                }
                if (Math.abs(this.f47373dt - this.f47378vf) > 8.0f || Math.abs(this.f47377t - this.f47372a) > 8.0f) {
                    this.f47380y = false;
                }
                int iM54951a = C11201y.m54951a(C8046dt.getContext(), Math.abs(this.f47373dt - this.f47378vf));
                if (this.f47373dt > this.f47378vf && iM54951a > this.f47376mj && (interfaceC8421y3 = this.f47379w) != null) {
                    interfaceC8421y3.mo38487vf();
                    this.f47374g = true;
                }
            }
        } else {
            if (!this.f47375i && !this.f47380y) {
                return false;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int iM54951a2 = C11201y.m54951a(C8046dt.getContext(), Math.abs(this.f47373dt - this.f47378vf));
            if (this.f47373dt > this.f47378vf && iM54951a2 > this.f47376mj && (interfaceC8421y2 = this.f47379w) != null) {
                interfaceC8421y2.mo38487vf();
                this.f47374g = true;
            }
            float fAbs = Math.abs(x - this.f47378vf);
            float fAbs2 = Math.abs(y - this.f47372a);
            if ((fAbs < 8.0f || fAbs2 < 8.0f) && (interfaceC8421y = this.f47379w) != null) {
                interfaceC8421y.mo38483a();
                this.f47374g = true;
            }
        }
        return true;
    }
}
