package com.kwad.sdk.core.p1113e.p1114a;

import java.io.Closeable;

/* JADX INFO: renamed from: com.kwad.sdk.core.e.a.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C15023h {
    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }
}
