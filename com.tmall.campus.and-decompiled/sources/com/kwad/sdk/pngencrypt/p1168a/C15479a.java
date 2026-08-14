package com.kwad.sdk.pngencrypt.p1168a;

import java.io.Closeable;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15479a {
    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }
}
