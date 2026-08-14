package com.anythink.core.common.p164n.p179c;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: renamed from: com.anythink.core.common.n.c.v */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5056v extends Closeable, Flushable {
    /* JADX INFO: renamed from: a */
    C5058x mo12194a();

    /* JADX INFO: renamed from: a */
    void mo11955a(C5037c c5037c, long j);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();
}
