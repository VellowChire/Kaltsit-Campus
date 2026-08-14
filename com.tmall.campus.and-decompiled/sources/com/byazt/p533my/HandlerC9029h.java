package com.byazt.p533my;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.byazt.my.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1396, 417})
public class HandlerC9029h extends Handler {

    /* JADX INFO: renamed from: vf */
    public WeakReference<vf> f40148vf;

    /* JADX INFO: renamed from: com.byazt.my.h$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo30772vf(Message message);
    }

    public HandlerC9029h(Looper looper, vf vfVar) {
        super(looper);
        this.f40148vf = new WeakReference<>(vfVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        vf vfVar = this.f40148vf.get();
        if (vfVar == null || message == null) {
            return;
        }
        vfVar.mo30772vf(message);
    }
}
