package org.extra.relinker.elf;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: org.extra.relinker.elf.k */
/* JADX INFO: loaded from: classes8.dex */
public class C25667k extends AbstractC25661e {
    public C25667k(C25665i c25665i, AbstractC25660d abstractC25660d, long j) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(abstractC25660d.f78501a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j2 = abstractC25660d.f78503c + (j * ((long) abstractC25660d.f78505e));
        this.f78510a = c25665i.m86677e(byteBufferAllocate, j2);
        this.f78511b = c25665i.m86675c(byteBufferAllocate, 8 + j2);
        this.f78512c = c25665i.m86675c(byteBufferAllocate, 16 + j2);
        this.f78513d = c25665i.m86675c(byteBufferAllocate, j2 + 40);
    }
}
