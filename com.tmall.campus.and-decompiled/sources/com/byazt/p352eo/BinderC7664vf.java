package com.byazt.p352eo;

import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.byazt.p575oy.InterfaceC9422z;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11124i;

/* JADX INFO: renamed from: com.byazt.eo.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 732, 16})
public class BinderC7664vf extends InterfaceC9422z.vf {

    /* JADX INFO: renamed from: a */
    public C11124i.vf f32680a;

    /* JADX INFO: renamed from: vf */
    public Handler f32681vf = new Handler(Looper.getMainLooper());

    public BinderC7664vf(C11124i.vf vfVar) {
        this.f32680a = vfVar;
    }

    @Override // com.byazt.p575oy.InterfaceC9422z
    /* JADX INFO: renamed from: vf */
    public void mo33278vf() throws RemoteException {
        m33275vf(new Runnable() { // from class: com.byazt.eo.vf.1
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC7664vf.this.f32680a != null) {
                    BinderC7664vf.this.f32680a.mo29387vf();
                }
            }
        });
    }

    @Override // com.byazt.p575oy.InterfaceC9422z
    /* JADX INFO: renamed from: a */
    public void mo33276a() throws RemoteException {
        m33275vf(new Runnable() { // from class: com.byazt.eo.vf.2
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC7664vf.this.f32680a != null) {
                    BinderC7664vf.this.f32680a.mo29385a();
                }
            }
        });
    }

    @Override // com.byazt.p575oy.InterfaceC9422z
    /* JADX INFO: renamed from: t */
    public void mo33277t() throws RemoteException {
        m33275vf(new Runnable() { // from class: com.byazt.eo.vf.3
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC7664vf.this.f32680a != null) {
                    BinderC7664vf.this.f32680a.mo29386t();
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private void m33275vf(Runnable runnable) {
        this.f32681vf.post(runnable);
    }
}
