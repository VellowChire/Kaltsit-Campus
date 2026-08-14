package com.byazt.p612qq;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.qq.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 730, 63})
public abstract class AbstractRunnableC9647a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final String f43287a;

    /* JADX INFO: renamed from: t */
    public abstract void mo37576t();

    public AbstractRunnableC9647a(String str, Object... objArr) {
        this.f43287a = C9649t.m46150vf(str, objArr);
    }

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName("csj_" + this.f43287a);
        try {
            mo37576t();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
