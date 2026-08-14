package org.extra.relinker.elf;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: org.extra.relinker.elf.m */
/* JADX INFO: loaded from: classes8.dex */
public class C25669m extends AbstractC25662f {
    public C25669m(C25665i c25665i, AbstractC25660d abstractC25660d, int i) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(abstractC25660d.f78501a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f78514a = c25665i.m86677e(byteBufferAllocate, abstractC25660d.f78504d + ((long) (i * abstractC25660d.f78507g)) + 44);
    }
}
