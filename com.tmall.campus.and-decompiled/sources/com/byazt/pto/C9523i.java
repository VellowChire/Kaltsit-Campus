package com.byazt.pto;

import android.os.Looper;
import com.byazt.p376ft.InterfaceC7874dt;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p755wv.C10558a;

/* JADX INFO: renamed from: com.byazt.pto.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 240, 73})
public class C9523i {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7877i f42757a;

    /* JADX INFO: renamed from: t */
    public final C10558a f42758t;

    /* JADX INFO: renamed from: vf */
    public volatile HandlerThreadC9522dt f42759vf;

    /* JADX INFO: renamed from: t */
    public void mo45632t() {
    }

    public C9523i(InterfaceC7877i interfaceC7877i, C10558a c10558a) {
        this.f42757a = interfaceC7877i;
        this.f42758t = c10558a;
    }

    /* JADX INFO: renamed from: i */
    public HandlerThreadC9522dt m45630i() {
        if (this.f42759vf == null) {
            synchronized (this) {
                try {
                    if (this.f42759vf == null) {
                        this.f42759vf = new HandlerThreadC9522dt();
                    }
                } finally {
                }
            }
        }
        return this.f42759vf;
    }

    /* JADX INFO: renamed from: w */
    public void m45633w() {
        InterfaceC7874dt interfaceC7874dtMo34785dt = this.f42757a.mo34785dt();
        if (interfaceC7874dtMo34785dt == null || interfaceC7874dtMo34785dt.mo34769lg() == null) {
            HandlerThreadC9522dt handlerThreadC9522dtM45630i = m45630i();
            handlerThreadC9522dtM45630i.m45629vf(this);
            handlerThreadC9522dtM45630i.start();
            return;
        }
        mo45632t();
    }

    /* JADX INFO: renamed from: mj */
    public Looper m45631mj() {
        InterfaceC7874dt interfaceC7874dtMo34785dt = this.f42757a.mo34785dt();
        if (interfaceC7874dtMo34785dt == null || interfaceC7874dtMo34785dt.mo34769lg() == null) {
            return m45630i().getLooper();
        }
        return interfaceC7874dtMo34785dt.mo34769lg();
    }
}
