package com.byazt.p324dh;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.dh.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2189, 16})
public class C7506vf {

    /* JADX INFO: renamed from: dt */
    public static volatile C7506vf f31832dt = null;

    /* JADX INFO: renamed from: t */
    public static int f31833t = 3000;

    /* JADX INFO: renamed from: a */
    public volatile Handler f31834a = null;

    /* JADX INFO: renamed from: i */
    public Looper f31835i;

    /* JADX INFO: renamed from: vf */
    public volatile HandlerThread f31836vf;

    /* JADX INFO: renamed from: vf */
    public static C7506vf m32105vf(InterfaceC7877i interfaceC7877i) {
        if (f31832dt == null) {
            synchronized (C7506vf.class) {
                try {
                    if (f31832dt == null) {
                        f31832dt = new C7506vf(interfaceC7877i);
                    }
                } finally {
                }
            }
        }
        return f31832dt;
    }

    private C7506vf(InterfaceC7877i interfaceC7877i) {
        this.f31836vf = null;
        this.f31835i = null;
        if (interfaceC7877i == null || interfaceC7877i.mo34785dt() == null || interfaceC7877i.mo34785dt().mo34769lg() == null) {
            this.f31836vf = new HandlerThread("csj_ad_log", 10);
            this.f31836vf.start();
        } else {
            this.f31835i = interfaceC7877i.mo34785dt().mo34769lg();
        }
    }

    /* JADX INFO: renamed from: vf */
    public Handler m32107vf() {
        if (this.f31835i != null) {
            if (this.f31834a == null) {
                synchronized (C7506vf.class) {
                    try {
                        if (this.f31834a == null) {
                            this.f31834a = new Handler(this.f31835i);
                        }
                    } finally {
                    }
                }
            }
        } else if (this.f31836vf == null || !this.f31836vf.isAlive()) {
            synchronized (C7506vf.class) {
                try {
                    if (this.f31836vf == null || !this.f31836vf.isAlive()) {
                        this.f31836vf = new HandlerThread("csj_init_handle", -1);
                        this.f31836vf.start();
                        this.f31834a = new Handler(this.f31836vf.getLooper());
                    }
                } finally {
                }
            }
        } else if (this.f31834a == null) {
            synchronized (C7506vf.class) {
                try {
                    if (this.f31834a == null) {
                        this.f31834a = new Handler(this.f31836vf.getLooper());
                    }
                } finally {
                }
            }
        }
        return this.f31834a;
    }

    /* JADX INFO: renamed from: a */
    public int m32106a() {
        if (f31833t <= 0) {
            f31833t = 3000;
        }
        return f31833t;
    }
}
