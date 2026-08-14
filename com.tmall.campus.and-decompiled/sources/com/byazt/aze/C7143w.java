package com.byazt.aze;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.Closeable;

/* JADX INFO: renamed from: com.byazt.aze.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 431, 80})
public final class C7143w {
    /* JADX INFO: renamed from: vf */
    public static void m29216vf(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }
}
