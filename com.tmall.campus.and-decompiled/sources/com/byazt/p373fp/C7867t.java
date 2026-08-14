package com.byazt.p373fp;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p537nb.C9101qa;
import com.byazt.p537nb.InterfaceC9095jq;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.fp.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 736, 15})
public class C7867t {

    /* JADX INFO: renamed from: a */
    public float f33687a;

    /* JADX INFO: renamed from: dt */
    public Context f33688dt;

    /* JADX INFO: renamed from: i */
    public boolean f33689i;

    /* JADX INFO: renamed from: t */
    public C9101qa f33690t;

    /* JADX INFO: renamed from: vf */
    public float f33691vf;

    /* JADX INFO: renamed from: w */
    public final int f33692w;

    public C7867t(Context context, C9101qa c9101qa) {
        this.f33688dt = context;
        this.f33690t = c9101qa;
        this.f33692w = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    /* JADX INFO: renamed from: vf */
    public boolean m34689vf(InterfaceC9095jq interfaceC9095jq, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f33691vf = motionEvent.getX();
            this.f33687a = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (Math.abs(x - this.f33691vf) >= this.f33692w || Math.abs(y - this.f33687a) >= this.f33692w) {
                    this.f33689i = true;
                }
            } else if (action == 3) {
                this.f33689i = false;
            }
        } else {
            if (this.f33689i) {
                this.f33689i = false;
                return false;
            }
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (Math.abs(x2 - this.f33691vf) >= this.f33692w || Math.abs(y2 - this.f33687a) >= this.f33692w) {
                this.f33689i = false;
            } else if (interfaceC9095jq != null) {
                interfaceC9095jq.mo27537vf(this.f33690t, abstractViewOnTouchListenerC8137t, abstractViewOnTouchListenerC8137t);
                return true;
            }
        }
        return true;
    }
}
