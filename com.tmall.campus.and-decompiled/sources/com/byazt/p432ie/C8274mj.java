package com.byazt.p432ie;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p756ww.InterfaceC10579w;

/* JADX INFO: renamed from: com.byazt.ie.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 894, 120})
public class C8274mj {

    /* JADX INFO: renamed from: vf */
    public static volatile C8274mj f36378vf;

    /* JADX INFO: renamed from: a */
    public InterfaceC10579w f36379a = null;

    private C8274mj() {
    }

    /* JADX INFO: renamed from: vf */
    public static C8274mj m37776vf() {
        if (f36378vf == null) {
            synchronized (C8274mj.class) {
                try {
                    if (f36378vf == null) {
                        f36378vf = new C8274mj();
                    }
                } finally {
                }
            }
        }
        return f36378vf;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC10579w m37777a() {
        return this.f36379a;
    }
}
