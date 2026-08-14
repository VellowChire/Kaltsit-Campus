package com.byazt.p492kw;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.kw.jq */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8739jq extends Closeable, Flushable {
    /* JADX INFO: renamed from: a_ */
    void mo26979a_(C8746t c8746t, long j) throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    void flush() throws IOException;

    /* JADX INFO: renamed from: vf */
    C8732c mo40572vf();
}
