package com.byazt.p352eo;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.byazt.p575oy.InterfaceC9401ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ygc.C10905vf;

/* JADX INFO: renamed from: com.byazt.eo.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 732, 15})
public class BinderC7663t extends InterfaceC9401ju.vf {

    /* JADX INFO: renamed from: a */
    public Handler f32672a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: vf */
    public C10905vf f32673vf;

    public BinderC7663t(C10905vf c10905vf) {
        this.f32673vf = c10905vf;
    }

    /* JADX INFO: renamed from: mj */
    private void m33265mj() {
        this.f32673vf = null;
        this.f32672a = null;
    }

    /* JADX INFO: renamed from: y */
    private Handler m33267y() {
        Handler handler = this.f32672a;
        if (handler != null) {
            return handler;
        }
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.f32672a = handler2;
        return handler2;
    }

    @Override // com.byazt.p575oy.InterfaceC9401ju
    /* JADX INFO: renamed from: vf */
    public void mo33272vf() throws RemoteException {
        m33265mj();
    }

    @Override // com.byazt.p575oy.InterfaceC9401ju
    /* JADX INFO: renamed from: vf */
    public void mo33273vf(final Bundle bundle) throws RemoteException {
        m33267y().post(new Runnable() { // from class: com.byazt.eo.t.1
            @Override // java.lang.Runnable
            public void run() {
                C10905vf c10905vf = BinderC7663t.this.f32673vf;
                if (c10905vf != null) {
                    c10905vf.mo32158vf(bundle);
                }
            }
        });
    }

    @Override // com.byazt.p575oy.InterfaceC9401ju
    /* JADX INFO: renamed from: a */
    public void mo33268a() throws RemoteException {
        m33267y().post(new Runnable() { // from class: com.byazt.eo.t.2
            @Override // java.lang.Runnable
            public void run() {
                C10905vf c10905vf = BinderC7663t.this.f32673vf;
                if (c10905vf != null) {
                    c10905vf.mo32157vf();
                }
            }
        });
    }

    @Override // com.byazt.p575oy.InterfaceC9401ju
    /* JADX INFO: renamed from: t */
    public void mo33271t() throws RemoteException {
        m33267y().post(new Runnable() { // from class: com.byazt.eo.t.3
            @Override // java.lang.Runnable
            public void run() {
                C10905vf c10905vf = BinderC7663t.this.f32673vf;
                if (c10905vf != null) {
                    c10905vf.mo32154a();
                }
            }
        });
    }

    @Override // com.byazt.p575oy.InterfaceC9401ju
    /* JADX INFO: renamed from: dt */
    public void mo33269dt() throws RemoteException {
        m33267y().post(new Runnable() { // from class: com.byazt.eo.t.4
            @Override // java.lang.Runnable
            public void run() {
                C10905vf c10905vf = BinderC7663t.this.f32673vf;
                if (c10905vf != null) {
                    c10905vf.mo32156t();
                }
            }
        });
    }

    @Override // com.byazt.p575oy.InterfaceC9401ju
    /* JADX INFO: renamed from: i */
    public void mo33270i() throws RemoteException {
        m33267y().post(new Runnable() { // from class: com.byazt.eo.t.5
            @Override // java.lang.Runnable
            public void run() {
                C10905vf c10905vf = BinderC7663t.this.f32673vf;
                if (c10905vf != null) {
                    c10905vf.mo32155dt();
                }
            }
        });
    }
}
