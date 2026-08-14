package com.byazt.p802yz;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import com.byazt.p369fl.C7795t;
import com.byazt.p369fl.HandlerC7792g;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p815zl.InterfaceC11097z;

/* JADX INFO: renamed from: com.byazt.yz.fo */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 434, 88})
public class C11029fo extends AbstractC11027a implements HandlerC7792g.vf {

    /* JADX INFO: renamed from: l */
    public Handler f50528l;

    /* JADX INFO: renamed from: z */
    public int f50529z;

    public C11029fo(Context context) {
        super(context);
        this.f50529z = 500;
        this.f50528l = new HandlerC7792g(Looper.getMainLooper(), this);
    }

    @Override // com.byazt.p802yz.AbstractC11027a
    /* JADX INFO: renamed from: vf */
    public boolean mo36952vf(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        MotionEvent motionEvent = (MotionEvent) objArr[0];
        Object obj = this.f50513i.get("delay");
        if (obj == null) {
            this.f50529z = 500;
        } else {
            this.f50529z = C7795t.m34322vf(String.valueOf(obj), 500);
        }
        return m53833vf(this.f50509a, motionEvent);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m53833vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f50528l.sendEmptyMessageDelayed(1101, this.f50529z);
            return false;
        }
        if (action != 1 && action != 3) {
            return false;
        }
        this.f50528l.removeMessages(1101);
        return false;
    }

    @Override // com.byazt.p369fl.HandlerC7792g.vf
    /* JADX INFO: renamed from: vf */
    public void mo34317vf(Message message) {
        if (message.what != 1101) {
            return;
        }
        InterfaceC11097z interfaceC11097z = this.f50516vf;
        if (interfaceC11097z != null) {
            interfaceC11097z.mo54112vf(this.f50509a, this.f50517w, this.f50515t.m54126a(), this.f50515t);
        }
        Handler handler = this.f50528l;
        if (handler != null) {
            handler.removeMessages(1101);
        }
    }
}
