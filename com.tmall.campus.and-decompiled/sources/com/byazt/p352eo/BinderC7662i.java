package com.byazt.p352eo;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.InterfaceC9410qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p746wm.C10474vf;

/* JADX INFO: renamed from: com.byazt.eo.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 732, 73})
public class BinderC7662i extends InterfaceC9410qa.vf {

    /* JADX INFO: renamed from: a */
    public Handler f32653a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: vf */
    public C10474vf f32654vf;

    public BinderC7662i(C10474vf c10474vf) {
        this.f32654vf = c10474vf;
    }

    /* JADX INFO: renamed from: y */
    private void m33255y() {
        this.f32654vf = null;
        this.f32653a = null;
    }

    /* JADX INFO: renamed from: g */
    private Handler m33253g() {
        Handler handler = this.f32653a;
        if (handler != null) {
            return handler;
        }
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.f32653a = handler2;
        return handler2;
    }

    @Override // com.byazt.p575oy.InterfaceC9410qa
    /* JADX INFO: renamed from: vf */
    public void mo33260vf() throws RemoteException {
        m33255y();
    }

    @Override // com.byazt.p575oy.InterfaceC9410qa
    /* JADX INFO: renamed from: vf */
    public void mo33261vf(final Bundle bundle) throws RemoteException {
        m33253g().post(new Runnable() { // from class: com.byazt.eo.i.1
            @Override // java.lang.Runnable
            public void run() {
                C10474vf c10474vf = BinderC7662i.this.f32654vf;
                if (c10474vf != null) {
                    c10474vf.mo32172vf(bundle);
                }
            }
        });
    }

    @Override // com.byazt.p575oy.InterfaceC9410qa
    /* JADX INFO: renamed from: a */
    public void mo33256a() throws RemoteException {
        m33253g().post(new Runnable() { // from class: com.byazt.eo.i.2
            @Override // java.lang.Runnable
            public void run() {
                C10474vf c10474vf = BinderC7662i.this.f32654vf;
                if (c10474vf != null) {
                    c10474vf.mo32171vf();
                }
            }
        });
    }

    @Override // com.byazt.p575oy.InterfaceC9410qa
    /* JADX INFO: renamed from: t */
    public void mo33259t() throws RemoteException {
        m33253g().post(new Runnable() { // from class: com.byazt.eo.i.3
            @Override // java.lang.Runnable
            public void run() {
                C10474vf c10474vf = BinderC7662i.this.f32654vf;
                if (c10474vf != null) {
                    c10474vf.mo32167a();
                }
            }
        });
    }

    @Override // com.byazt.p575oy.InterfaceC9410qa
    /* JADX INFO: renamed from: dt */
    public void mo33257dt() throws RemoteException {
        m33253g().post(new Runnable() { // from class: com.byazt.eo.i.4
            @Override // java.lang.Runnable
            public void run() {
                C10474vf c10474vf = BinderC7662i.this.f32654vf;
                if (c10474vf != null) {
                    c10474vf.mo32170t();
                }
            }
        });
    }

    @Override // com.byazt.p575oy.InterfaceC9410qa
    /* JADX INFO: renamed from: i */
    public void mo33258i() throws RemoteException {
        m33253g().post(new Runnable() { // from class: com.byazt.eo.i.5
            @Override // java.lang.Runnable
            public void run() {
                C10474vf c10474vf = BinderC7662i.this.f32654vf;
                if (c10474vf != null) {
                    c10474vf.mo32168dt();
                }
            }
        });
    }

    @Override // com.byazt.p575oy.InterfaceC9410qa
    /* JADX INFO: renamed from: w */
    public void mo33264w() throws RemoteException {
        m33253g().post(new Runnable() { // from class: com.byazt.eo.i.6
            @Override // java.lang.Runnable
            public void run() {
                C10474vf c10474vf = BinderC7662i.this.f32654vf;
                if (c10474vf != null) {
                    c10474vf.mo32169i();
                }
            }
        });
    }

    @Override // com.byazt.p575oy.InterfaceC9410qa
    /* JADX INFO: renamed from: vf */
    public void mo33263vf(final boolean z, final int i, final String str, final int i2, final String str2) throws RemoteException {
        m33253g().post(new Runnable() { // from class: com.byazt.eo.i.7
            @Override // java.lang.Runnable
            public void run() {
                C10474vf c10474vf = BinderC7662i.this.f32654vf;
                if (c10474vf != null) {
                    c10474vf.mo32174vf(z, i, str, i2, str2);
                }
            }
        });
    }

    @Override // com.byazt.p575oy.InterfaceC9410qa
    /* JADX INFO: renamed from: vf */
    public void mo33262vf(final boolean z, final int i, final Bundle bundle) {
        m33253g().post(new Runnable() { // from class: com.byazt.eo.i.8
            @Override // java.lang.Runnable
            public void run() {
                C10474vf c10474vf = BinderC7662i.this.f32654vf;
                if (c10474vf != null) {
                    try {
                        c10474vf.mo32173vf(z, i, bundle);
                    } catch (AbstractMethodError unused) {
                        C8826qa.m41125dt("RewardVideoListenerImpl", "onRewardArrived 未实现！");
                    }
                }
            }
        });
    }
}
