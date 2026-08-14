package com.byazt.p802yz;

import android.content.Context;
import android.view.MotionEvent;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p815zl.InterfaceC11088h;
import com.byazt.p815zl.InterfaceC11097z;

/* JADX INFO: renamed from: com.byazt.yz.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 434, 73})
public class C11031i extends AbstractC11027a {

    /* JADX INFO: renamed from: h */
    public InterfaceC11088h f50533h;

    /* JADX INFO: renamed from: ju */
    public boolean f50534ju;

    /* JADX INFO: renamed from: l */
    public float f50535l;

    /* JADX INFO: renamed from: z */
    public float f50536z;

    public C11031i(Context context) {
        super(context);
    }

    @Override // com.byazt.p802yz.AbstractC11027a
    /* JADX INFO: renamed from: vf */
    public boolean mo36952vf(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        MotionEvent motionEvent = (MotionEvent) objArr[0];
        InterfaceC11088h interfaceC11088h = this.f50533h;
        if (interfaceC11088h != null) {
            return interfaceC11088h.mo45205vf(this.f50509a, motionEvent, this.f50516vf, this);
        }
        return m53836vf(this.f50509a, motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m53836vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f50536z = motionEvent.getRawX();
            this.f50535l = motionEvent.getRawY();
        } else if (action == 1) {
            if (this.f50534ju) {
                this.f50534ju = false;
                this.f50536z = 0.0f;
                this.f50535l = 0.0f;
                return false;
            }
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            if (Math.abs(rawX - this.f50536z) >= 15.0f || Math.abs(rawY - this.f50535l) >= 15.0f) {
                this.f50534ju = false;
                return false;
            }
            InterfaceC11097z interfaceC11097z = this.f50516vf;
            if (interfaceC11097z != null) {
                interfaceC11097z.mo54112vf(abstractViewOnTouchListenerC8137t, this.f50517w, this.f50515t.m54126a(), this.f50515t);
                this.f50536z = 0.0f;
                this.f50535l = 0.0f;
                return true;
            }
        } else if (action == 2) {
            float rawX2 = motionEvent.getRawX();
            float rawY2 = motionEvent.getRawY();
            if (Math.abs(rawX2 - this.f50536z) >= 15.0f || Math.abs(rawY2 - this.f50535l) >= 15.0f) {
                this.f50534ju = true;
            }
        } else if (action == 3) {
            this.f50534ju = false;
            float rawX3 = motionEvent.getRawX();
            if (motionEvent.getRawY() != 0.0f || rawX3 != 0.0f) {
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public void m53835vf(InterfaceC11088h interfaceC11088h) {
        this.f50533h = interfaceC11088h;
    }
}
