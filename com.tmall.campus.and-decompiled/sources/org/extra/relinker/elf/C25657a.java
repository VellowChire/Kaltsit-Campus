package org.extra.relinker.elf;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: org.extra.relinker.elf.a */
/* JADX INFO: loaded from: classes8.dex */
public class C25657a extends AbstractC25659c {
    public C25657a(C25665i c25665i, AbstractC25660d abstractC25660d, long j, int i) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(abstractC25660d.f78501a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j2 = j + ((long) (i * 8));
        this.f78499a = c25665i.m86677e(byteBufferAllocate, j2);
        this.f78500b = c25665i.m86677e(byteBufferAllocate, j2 + 4);
    }
}
