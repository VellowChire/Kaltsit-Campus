package com.byazt.p592pr;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.pr.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 497, 120})
public class C9514mj {

    /* JADX INFO: renamed from: vf */
    public static vf f42554vf;

    /* JADX INFO: renamed from: com.byazt.pr.mj$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo45502vf(String str, String str2, Throwable th);
    }

    /* JADX INFO: renamed from: vf */
    public static void m45499vf(vf vfVar) {
        f42554vf = vfVar;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m45501vf() {
        return f42554vf != null;
    }

    /* JADX INFO: renamed from: vf */
    public static void m45500vf(String str, String str2, Throwable th) {
        if (f42554vf == null) {
            return;
        }
        if (th == null) {
            th = new Throwable();
        }
        f42554vf.mo45502vf(str, str2, th);
    }
}
