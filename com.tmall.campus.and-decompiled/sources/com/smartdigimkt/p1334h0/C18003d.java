package com.smartdigimkt.p1334h0;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.smartdigimkt.h0.d */
/* JADX INFO: loaded from: classes6.dex */
public class C18003d {

    /* JADX INFO: renamed from: a */
    public int f66567a;

    /* JADX INFO: renamed from: b */
    public final C18001b f66568b = new C18001b();

    /* JADX INFO: renamed from: c */
    public ByteBuffer f66569c;

    /* JADX INFO: renamed from: d */
    public long f66570d;

    /* JADX INFO: renamed from: e */
    public final int f66571e;

    public C18003d(int i) {
        this.f66571e = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m77008a() {
        this.f66567a = 0;
        ByteBuffer byteBuffer = this.f66569c;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m77009b(int i) {
        return (this.f66567a & i) == i;
    }

    /* JADX INFO: renamed from: a */
    public final ByteBuffer m77007a(int i) {
        int i2 = this.f66571e;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.f66569c;
        throw new IllegalStateException("Buffer too small (" + (byteBuffer == null ? 0 : byteBuffer.capacity()) + " < " + i + ")");
    }
}
