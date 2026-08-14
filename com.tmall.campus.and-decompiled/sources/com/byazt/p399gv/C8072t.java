package com.byazt.p399gv;

import com.byakv.p250z.TTEncryptUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.gv.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 35, 15})
public class C8072t {
    /* JADX INFO: renamed from: vf */
    public static byte[] m36184vf(byte[] bArr, int i) {
        if (bArr != null && i > 0) {
            try {
                if (bArr.length == i) {
                    return TTEncryptUtils.m26483vf(bArr, i);
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        return null;
    }
}
