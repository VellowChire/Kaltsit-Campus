package com.meizu.cloud.pushsdk.p1186c.p1193g;

import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.g.n */
/* JADX INFO: loaded from: classes5.dex */
public class C16621n {

    /* JADX INFO: renamed from: a */
    public static final C16621n f61861a = new C16621n() { // from class: com.meizu.cloud.pushsdk.c.g.n.1
        @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.C16621n
        /* JADX INFO: renamed from: a */
        public void mo72767a() {
        }
    };

    /* JADX INFO: renamed from: b */
    public boolean f61862b;

    /* JADX INFO: renamed from: c */
    public long f61863c;

    /* JADX INFO: renamed from: a */
    public void mo72767a() throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException("thread interrupted");
        }
        if (this.f61862b && this.f61863c - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }
}
