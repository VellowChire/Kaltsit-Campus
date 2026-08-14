package com.kwad.framework.filedownloader.p1067e;

import java.io.Closeable;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.e.a */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC14283a extends Closeable {
    /* JADX INFO: renamed from: Du */
    void mo65848Du();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void seek(long j);

    void setLength(long j);

    void write(byte[] bArr, int i, int i2);
}
