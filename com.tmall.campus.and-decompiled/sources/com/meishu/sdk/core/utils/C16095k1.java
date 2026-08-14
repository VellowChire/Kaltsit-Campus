package com.meishu.sdk.core.utils;

import java.io.IOException;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.k1 */
/* JADX INFO: compiled from: SplashLoadImageUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16095k1 {

    /* JADX INFO: renamed from: a */
    public InterfaceC16132x f60217a;

    /* JADX INFO: renamed from: b */
    public final Object f60218b = new Object();

    /* JADX INFO: renamed from: a */
    public static void m71924a(C16095k1 c16095k1, IOException iOException) {
        c16095k1.getClass();
        try {
            synchronized (c16095k1.f60218b) {
                try {
                    InterfaceC16132x interfaceC16132x = c16095k1.f60217a;
                    if (interfaceC16132x != null) {
                        interfaceC16132x.onFailure(iOException);
                        c16095k1.f60217a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
