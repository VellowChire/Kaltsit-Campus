package com.byazt.odb;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.odb.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2471, 16})
public class C9276vf {

    /* JADX INFO: renamed from: vf */
    public static volatile C9276vf f41185vf;

    /* JADX INFO: renamed from: a */
    public int f41186a;

    private C9276vf() {
    }

    /* JADX INFO: renamed from: vf */
    public static C9276vf m43836vf() {
        if (f41185vf == null) {
            synchronized (C9276vf.class) {
                try {
                    if (f41185vf == null) {
                        f41185vf = new C9276vf();
                    }
                } finally {
                }
            }
        }
        return f41185vf;
    }

    /* JADX INFO: renamed from: a */
    public int m43837a() {
        return this.f41186a;
    }

    /* JADX INFO: renamed from: vf */
    public void m43838vf(int i) {
        if (i <= 0) {
            return;
        }
        this.f41186a = i;
    }
}
