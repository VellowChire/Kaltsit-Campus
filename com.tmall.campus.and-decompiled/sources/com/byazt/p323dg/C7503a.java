package com.byazt.p323dg;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.Closeable;

/* JADX INFO: renamed from: com.byazt.dg.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 960, 63})
public class C7503a {
    /* JADX INFO: renamed from: vf */
    public static void m32099vf(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }
}
