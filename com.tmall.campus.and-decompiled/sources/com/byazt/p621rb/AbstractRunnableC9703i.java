package com.byazt.p621rb;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.rb.i */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1921, 73})
public abstract class AbstractRunnableC9703i implements Runnable {

    /* JADX INFO: renamed from: a */
    public final String f43591a;

    /* JADX INFO: renamed from: a */
    public abstract void mo35677a();

    public AbstractRunnableC9703i(String str, Object... objArr) {
        this.f43591a = C9701fo.m46532vf(str, objArr);
    }

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName("csj_" + this.f43591a);
        try {
            mo35677a();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
