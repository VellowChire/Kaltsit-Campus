package com.byazt.p577p;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.p.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 751, 63})
public class C9428a {
    /* JADX INFO: renamed from: vf */
    public static final void m45040vf(C9429dt c9429dt, int i) throws IOException {
        int iM45041a = c9429dt.m45041a();
        if (iM45041a == i) {
            return;
        }
        throw new IOException("Expected chunk of type 0x" + Integer.toHexString(i) + ", read 0x" + Integer.toHexString(iM45041a) + ".");
    }
}
