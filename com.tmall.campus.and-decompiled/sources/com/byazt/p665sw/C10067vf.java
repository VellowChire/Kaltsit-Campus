package com.byazt.p665sw;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.sw.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1209, 16})
public final class C10067vf {

    /* JADX INFO: renamed from: a */
    public static volatile C10067vf f45490a;

    /* JADX INFO: renamed from: vf */
    public volatile InterfaceC10066a f45491vf;

    private C10067vf() {
    }

    /* JADX INFO: renamed from: vf */
    public static C10067vf m49037vf() {
        if (f45490a == null) {
            synchronized (C10067vf.class) {
                try {
                    if (f45490a == null) {
                        f45490a = new C10067vf();
                    }
                } finally {
                }
            }
        }
        return f45490a;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC10066a m49038a() {
        return this.f45491vf;
    }
}
