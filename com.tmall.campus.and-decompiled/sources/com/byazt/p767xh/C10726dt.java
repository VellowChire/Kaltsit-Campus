package com.byazt.p767xh;

import com.byazt.p319dc.C7477vf;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9816n;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xjb.C10735vf;
import com.byazt.xlh.InterfaceC10749i;
import com.byazt.xlh.InterfaceC10750mj;
import com.byazt.xlh.InterfaceC10751t;

/* JADX INFO: renamed from: com.byazt.xh.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 118, 71})
public class C10726dt {
    /* JADX INFO: renamed from: vf */
    public static boolean m52710vf() {
        return (C7477vf.m31869vf().m31870a() & 2) == 2;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m52706a() {
        return (C7477vf.m31869vf().m31870a() & 4) == 4;
    }

    /* JADX INFO: renamed from: vf */
    private static InterfaceC9827vf m52708vf(String str) {
        return C10735vf.m52729vf().m52730vf(str);
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10751t m52709vf(String str, String str2) {
        return ((InterfaceC9816n) C9619dt.getService("storage_service")).getGlobalStorage(m52708vf(str), str2);
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC10749i m52705a(String str, String str2) {
        return ((InterfaceC9816n) C9619dt.getService("storage_service")).getLayerIsolateStore(m52708vf(str), str2);
    }

    /* JADX INFO: renamed from: t */
    public static InterfaceC10750mj m52707t(String str, String str2) {
        return ((InterfaceC9816n) C9619dt.getService("storage_service")).getVersionIsolateStore(m52708vf(str), str2);
    }
}
