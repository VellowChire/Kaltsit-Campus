package com.byazt.p271az;

import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: renamed from: com.byazt.az.dh */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 2189})
public class C7070dh {

    /* JADX INFO: renamed from: a */
    public int f28906a;

    /* JADX INFO: renamed from: dt */
    public int f28907dt = 1;

    /* JADX INFO: renamed from: i */
    public int f28908i = 0;

    /* JADX INFO: renamed from: t */
    public int f28909t;

    /* JADX INFO: renamed from: vf */
    public int f28910vf;

    /* JADX INFO: renamed from: vf */
    public int m27767vf() {
        return this.f28910vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m27768vf(int i) {
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            this.f28910vf = 2;
        } else {
            this.f28910vf = i;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m27759a() {
        return this.f28906a;
    }

    /* JADX INFO: renamed from: a */
    public void m27760a(int i) {
        if (i <= 0 || i >= m27756mj()) {
            this.f28906a = 16;
        } else {
            this.f28906a = i;
        }
    }

    /* JADX INFO: renamed from: t */
    public int m27765t() {
        return this.f28909t;
    }

    /* JADX INFO: renamed from: t */
    public void m27766t(int i) {
        if (i <= 0 || i >= m27758w()) {
            int i2 = this.f28910vf;
            if (i2 == 3 || i2 == 4) {
                this.f28909t = 30;
                return;
            } else {
                this.f28909t = 16;
                return;
            }
        }
        this.f28909t = i;
    }

    /* JADX INFO: renamed from: w */
    private int m27758w() {
        return C11112ab.m54235dt(C9390c.getContext(), C11112ab.m54244i(C9390c.getContext()));
    }

    /* JADX INFO: renamed from: mj */
    private int m27756mj() {
        return C11112ab.m54235dt(C9390c.getContext(), C11112ab.m54234dt(C9390c.getContext()));
    }

    /* JADX INFO: renamed from: dt */
    public int m27761dt() {
        return this.f28907dt == 2 ? 2 : 1;
    }

    /* JADX INFO: renamed from: dt */
    public void m27762dt(int i) {
        this.f28907dt = i;
    }

    /* JADX INFO: renamed from: i */
    public int m27763i() {
        return this.f28908i;
    }

    /* JADX INFO: renamed from: i */
    public void m27764i(int i) {
        this.f28908i = i;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m27757vf(C7088k c7088k) {
        return (c7088k == null || c7088k.m28148ci() == null || c7088k.m28148ci().m27763i() != 1) ? false : true;
    }
}
