package com.smartdigimkt.p1385p3;

import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: renamed from: com.smartdigimkt.p3.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C18470e implements Closeable {

    /* JADX INFO: renamed from: a */
    public final InputStream[] f68271a;

    public C18470e(InputStream[] inputStreamArr) {
        this.f68271a = inputStreamArr;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        for (InputStream inputStream : this.f68271a) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
            }
        }
    }
}
