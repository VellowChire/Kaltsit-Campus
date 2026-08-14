package com.amap.api.col.p0933l;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.amap.api.col.3l.je */
/* JADX INFO: compiled from: AbstractBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4051je {

    /* JADX INFO: renamed from: a */
    public C4053jg f7498a;

    /* JADX INFO: renamed from: b */
    public ByteBuffer f7499b;

    public AbstractC4051je(int i) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        this.f7499b = byteBufferAllocate;
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        this.f7498a = new C4053jg(this.f7499b);
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC4051je m5162a() {
        this.f7498a.m5441a(this.f7499b);
        return this;
    }
}
