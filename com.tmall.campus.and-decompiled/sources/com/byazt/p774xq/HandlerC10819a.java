package com.byazt.p774xq;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.byazt.xq.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1228, 63})
public class HandlerC10819a extends Handler implements InterfaceC10821t {

    /* JADX INFO: renamed from: a */
    public Looper f49316a;

    /* JADX INFO: renamed from: vf */
    public WeakReference<InterfaceC9804fj.vf> f49317vf;

    public HandlerC10819a(Looper looper, InterfaceC9804fj.vf vfVar) {
        super(looper);
        this.f49316a = looper;
        if (vfVar != null) {
            this.f49317vf = new WeakReference<>(vfVar);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        InterfaceC9804fj.vf vfVar;
        WeakReference<InterfaceC9804fj.vf> weakReference = this.f49317vf;
        if (weakReference == null || (vfVar = weakReference.get()) == null || message == null) {
            return;
        }
        vfVar.handleMsg(message);
    }

    @Override // com.byazt.p774xq.InterfaceC10821t
    /* JADX INFO: renamed from: vf */
    public void mo52875vf() {
        removeCallbacksAndMessages(null);
        WeakReference<InterfaceC9804fj.vf> weakReference = this.f49317vf;
        if (weakReference != null) {
            weakReference.clear();
            this.f49317vf = null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m52876vf(InterfaceC9804fj.vf vfVar) {
        this.f49317vf = new WeakReference<>(vfVar);
    }

    /* JADX INFO: renamed from: a */
    public void m52874a() {
        Looper looper = this.f49316a;
        if (looper != null) {
            looper.quit();
            this.f49316a = null;
        }
    }
}
