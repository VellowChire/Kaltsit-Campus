package com.byazt.eye;

import com.byazt.hwu.C8184i;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: com.byazt.eye.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2136, 16})
public class C7722vf {

    /* JADX INFO: renamed from: a */
    public final CountDownLatch f32955a;

    /* JADX INFO: renamed from: vf */
    public Throwable f32956vf;

    /* JADX INFO: renamed from: com.byazt.eye.vf$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo33718vf() throws Throwable;
    }

    private C7722vf(boolean z, vf[] vfVarArr) {
        this.f32955a = new CountDownLatch(vfVarArr.length);
        for (final vf vfVar : vfVarArr) {
            C8184i.m37073vf(new Runnable() { // from class: com.byazt.eye.vf.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        vfVar.mo33718vf();
                    } catch (Throwable th) {
                        C7722vf.this.f32956vf = th;
                    }
                    C7722vf.this.f32955a.countDown();
                }
            }, z);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m33717vf(boolean z, vf... vfVarArr) throws Throwable {
        new C7722vf(z, vfVarArr).m33716vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m33716vf() throws Throwable {
        try {
            this.f32955a.await();
            Throwable th = this.f32956vf;
            if (th != null) {
                throw th;
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
