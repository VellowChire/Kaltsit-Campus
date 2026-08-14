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
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.yz.g */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 434, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C11030g extends AbstractC11027a implements HandlerC7792g.vf {

    /* JADX INFO: renamed from: ju */
    public Handler f50530ju;

    /* JADX INFO: renamed from: l */
    public boolean f50531l;

    /* JADX INFO: renamed from: z */
    public int f50532z;

    public C11030g(Context context) {
        super(context);
        this.f50532z = 500;
        this.f50530ju = new HandlerC7792g(Looper.getMainLooper(), this);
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
            this.f50532z = 500;
        } else {
            this.f50532z = C7795t.m34322vf(String.valueOf(obj), 500);
        }
        return m53834vf(this.f50509a, motionEvent);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m53834vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, MotionEvent motionEvent) {
        InterfaceC11097z interfaceC11097z;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f50530ju.sendEmptyMessageDelayed(1102, this.f50532z);
        } else {
            if (action == 1) {
                if (this.f50531l && (interfaceC11097z = this.f50516vf) != null) {
                    interfaceC11097z.mo54112vf(this.f50509a, this.f50517w, this.f50515t.m54126a(), this.f50515t);
                    this.f50531l = false;
                    Handler handler = this.f50530ju;
                    if (handler != null) {
                        handler.removeMessages(1102);
                    }
                    return true;
                }
                Handler handler2 = this.f50530ju;
                if (handler2 != null) {
                    handler2.removeMessages(1102);
                }
                this.f50531l = false;
                return false;
            }
            if (action == 3) {
                Handler handler3 = this.f50530ju;
                if (handler3 != null) {
                    handler3.removeMessages(1102);
                }
                this.f50531l = false;
            }
        }
        return true;
    }

    @Override // com.byazt.p369fl.HandlerC7792g.vf
    /* JADX INFO: renamed from: vf */
    public void mo34317vf(Message message) {
        if (message.what != 1102) {
            return;
        }
        this.f50531l = true;
        Handler handler = this.f50530ju;
        if (handler != null) {
            handler.removeMessages(1102);
        }
    }
}
