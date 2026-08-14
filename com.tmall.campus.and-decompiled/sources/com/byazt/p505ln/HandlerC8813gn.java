package com.byazt.p505ln;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.byazt.ln.gn */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 1750})
public class HandlerC8813gn extends Handler {

    /* JADX INFO: renamed from: vf */
    public WeakReference<InterfaceC9804fj.vf> f39081vf;

    public HandlerC8813gn(InterfaceC9804fj.vf vfVar) {
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        if (vfVar != null) {
            this.f39081vf = new WeakReference<>(vfVar);
        }
    }

    public HandlerC8813gn(Looper looper, InterfaceC9804fj.vf vfVar) {
        super(looper);
        if (vfVar != null) {
            this.f39081vf = new WeakReference<>(vfVar);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        InterfaceC9804fj.vf vfVar;
        WeakReference<InterfaceC9804fj.vf> weakReference = this.f39081vf;
        if (weakReference == null || (vfVar = weakReference.get()) == null || message == null) {
            return;
        }
        vfVar.handleMsg(message);
    }
}
