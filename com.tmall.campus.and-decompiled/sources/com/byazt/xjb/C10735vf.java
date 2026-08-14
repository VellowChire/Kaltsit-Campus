package com.byazt.xjb;

import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.xjb.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1186, 16})
public class C10735vf {

    /* JADX INFO: renamed from: vf */
    public static C10735vf f49145vf;

    /* JADX INFO: renamed from: vf */
    public static C10735vf m52729vf() {
        if (f49145vf == null) {
            synchronized (C10735vf.class) {
                try {
                    if (f49145vf == null) {
                        f49145vf = new C10735vf();
                    }
                } finally {
                }
            }
        }
        return f49145vf;
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC9827vf m52730vf(String str) {
        return C9619dt.getAppContext(str);
    }

    /* JADX INFO: renamed from: a */
    public static String m52725a() {
        return C9420y.m44864qa().m44925ot();
    }

    /* JADX INFO: renamed from: t */
    public static String m52728t() {
        return C9420y.m44864qa().m44925ot();
    }

    /* JADX INFO: renamed from: dt */
    public static String m52726dt() {
        return C9420y.m44864qa().m44925ot();
    }

    /* JADX INFO: renamed from: i */
    public static InterfaceC9827vf m52727i() {
        return C9619dt.getAppContext(m52726dt());
    }
}
