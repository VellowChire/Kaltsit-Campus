package com.byazt.p271az;

import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: renamed from: com.byazt.az.yf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 1709})
public class C7126yf {

    /* JADX INFO: renamed from: a */
    public int f29780a;

    /* JADX INFO: renamed from: t */
    public int f29781t;

    /* JADX INFO: renamed from: vf */
    public int f29782vf;

    /* JADX INFO: renamed from: vf */
    public int m29105vf() {
        return this.f29782vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m29106vf(int i) {
        if (i != 1 && i != 2) {
            i = 0;
        }
        this.f29782vf = i;
    }

    /* JADX INFO: renamed from: a */
    public int m29101a() {
        return this.f29780a;
    }

    /* JADX INFO: renamed from: a */
    public void m29102a(int i) {
        if (i <= 0 || i >= m29100dt()) {
            int i2 = this.f29782vf;
            if (i2 == 1) {
                this.f29780a = 90;
                return;
            } else {
                if (i2 == 2) {
                    this.f29780a = 150;
                    return;
                }
                return;
            }
        }
        this.f29780a = i;
    }

    /* JADX INFO: renamed from: t */
    public int m29103t() {
        return this.f29781t;
    }

    /* JADX INFO: renamed from: t */
    public void m29104t(int i) {
        if (i <= 0 || i >= m29100dt()) {
            int i2 = this.f29782vf;
            if (i2 == 1) {
                this.f29781t = 90;
                return;
            } else {
                if (i2 == 2) {
                    this.f29781t = 150;
                    return;
                }
                return;
            }
        }
        this.f29781t = i;
    }

    /* JADX INFO: renamed from: dt */
    private int m29100dt() {
        return C11112ab.m54235dt(C9390c.getContext(), C11112ab.m54244i(C9390c.getContext()));
    }
}
