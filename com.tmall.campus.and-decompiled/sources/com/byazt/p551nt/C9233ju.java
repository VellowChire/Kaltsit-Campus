package com.byazt.p551nt;

import com.byazt.p399gv.C8071mj;
import com.byazt.p483kk.C8651a;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9824t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.nt.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 819, 3})
public class C9233ju {

    /* JADX INFO: renamed from: vf */
    public static boolean f41037vf = true;

    /* JADX INFO: renamed from: vf */
    public static byte[] m43529vf(byte[] bArr, int i) {
        InterfaceC9824t interfaceC9824t = (InterfaceC9824t) C9619dt.getService("embed_applog");
        if (interfaceC9824t != null) {
            return interfaceC9824t.encrypt(bArr, i);
        }
        return new byte[0];
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m43528vf() {
        C8651a.m40000a("TMe", "applogSOLoadSuccess = " + f41037vf);
        return f41037vf;
    }

    static {
        try {
            C8071mj.m36180vf("tobEmbedEncrypt");
        } catch (UnsatisfiedLinkError unused) {
            f41037vf = false;
        }
    }
}
