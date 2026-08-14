package org.extra.relinker.elf;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: org.extra.relinker.elf.h */
/* JADX INFO: loaded from: classes8.dex */
public class C25664h extends AbstractC25660d {

    /* JADX INFO: renamed from: j */
    public final C25665i f78516j;

    public C25664h(boolean z, C25665i c25665i) {
        this.f78501a = z;
        this.f78516j = c25665i;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(z ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f78502b = c25665i.m86673b(byteBufferAllocate, 16L);
        this.f78503c = c25665i.m86675c(byteBufferAllocate, 32L);
        this.f78504d = c25665i.m86675c(byteBufferAllocate, 40L);
        this.f78505e = c25665i.m86673b(byteBufferAllocate, 54L);
        this.f78506f = c25665i.m86673b(byteBufferAllocate, 56L);
        this.f78507g = c25665i.m86673b(byteBufferAllocate, 58L);
        this.f78508h = c25665i.m86673b(byteBufferAllocate, 60L);
        this.f78509i = c25665i.m86673b(byteBufferAllocate, 62L);
    }

    @Override // org.extra.relinker.elf.AbstractC25660d
    /* JADX INFO: renamed from: a */
    public AbstractC25662f mo86668a(int i) {
        return new C25669m(this.f78516j, this, i);
    }

    @Override // org.extra.relinker.elf.AbstractC25660d
    /* JADX INFO: renamed from: a */
    public AbstractC25661e mo86667a(long j) {
        return new C25667k(this.f78516j, this, j);
    }

    @Override // org.extra.relinker.elf.AbstractC25660d
    /* JADX INFO: renamed from: a */
    public AbstractC25659c mo86666a(long j, int i) {
        return new C25658b(this.f78516j, this, j, i);
    }
}
