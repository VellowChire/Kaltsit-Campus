package com.meizu.cloud.pushsdk.p1186c.p1193g;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.g.l */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16619l extends Closeable, Flushable {
    /* JADX INFO: renamed from: a */
    void mo72698a(C16609b c16609b, long j) throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable, com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16620m
    void close() throws IOException;

    void flush() throws IOException;
}
