package com.byazt.pto;

import android.os.HandlerThread;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.pto.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 240, 71})
public class HandlerThreadC9522dt extends HandlerThread {

    /* JADX INFO: renamed from: vf */
    public C9523i f42756vf;

    public HandlerThreadC9522dt() {
        super("csj_openlog");
    }

    /* JADX INFO: renamed from: vf */
    public void m45629vf(C9523i c9523i) {
        this.f42756vf = c9523i;
    }

    @Override // android.os.HandlerThread
    public void onLooperPrepared() {
        super.onLooperPrepared();
        C9523i c9523i = this.f42756vf;
        if (c9523i != null) {
            c9523i.mo45632t();
        }
    }
}
