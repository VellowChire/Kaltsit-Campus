package com.byazt.p352eo;

import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.byazt.p575oy.InterfaceC9402l;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11145w;

/* JADX INFO: renamed from: com.byazt.eo.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 732, 63})
public class BinderC7660a extends InterfaceC9402l.vf {

    /* JADX INFO: renamed from: a */
    public C11145w.vf f32644a;

    /* JADX INFO: renamed from: vf */
    public Handler f32645vf = new Handler(Looper.getMainLooper());

    public BinderC7660a(C11145w.vf vfVar) {
        this.f32644a = vfVar;
    }

    @Override // com.byazt.p575oy.InterfaceC9402l
    /* JADX INFO: renamed from: vf */
    public void mo33250vf() throws RemoteException {
        m33249vf(new Runnable() { // from class: com.byazt.eo.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC7660a.this.f32644a != null) {
                    BinderC7660a.this.f32644a.mo46851vf();
                }
            }
        });
    }

    @Override // com.byazt.p575oy.InterfaceC9402l
    /* JADX INFO: renamed from: vf */
    public void mo33251vf(final String str) throws RemoteException {
        m33249vf(new Runnable() { // from class: com.byazt.eo.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC7660a.this.f32644a != null) {
                    BinderC7660a.this.f32644a.mo46852vf(str);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private void m33249vf(Runnable runnable) {
        if (this.f32645vf == null) {
            this.f32645vf = new Handler(Looper.getMainLooper());
        }
        this.f32645vf.post(runnable);
    }
}
