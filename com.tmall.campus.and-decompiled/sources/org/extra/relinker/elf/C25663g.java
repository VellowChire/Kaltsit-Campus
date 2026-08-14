package org.extra.relinker.elf;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: org.extra.relinker.elf.g */
/* JADX INFO: loaded from: classes8.dex */
public class C25663g extends AbstractC25660d {

    /* JADX INFO: renamed from: j */
    public final C25665i f78515j;

    public C25663g(boolean z, C25665i c25665i) {
        this.f78501a = z;
        this.f78515j = c25665i;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(z ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f78502b = c25665i.m86673b(byteBufferAllocate, 16L);
        this.f78503c = c25665i.m86677e(byteBufferAllocate, 28L);
        this.f78504d = c25665i.m86677e(byteBufferAllocate, 32L);
        this.f78505e = c25665i.m86673b(byteBufferAllocate, 42L);
        this.f78506f = c25665i.m86673b(byteBufferAllocate, 44L);
        this.f78507g = c25665i.m86673b(byteBufferAllocate, 46L);
        this.f78508h = c25665i.m86673b(byteBufferAllocate, 48L);
        this.f78509i = c25665i.m86673b(byteBufferAllocate, 50L);
    }

    @Override // org.extra.relinker.elf.AbstractC25660d
    /* JADX INFO: renamed from: a */
    public AbstractC25662f mo86668a(int i) {
        return new C25668l(this.f78515j, this, i);
    }

    @Override // org.extra.relinker.elf.AbstractC25660d
    /* JADX INFO: renamed from: a */
    public AbstractC25661e mo86667a(long j) {
        return new C25666j(this.f78515j, this, j);
    }

    @Override // org.extra.relinker.elf.AbstractC25660d
    /* JADX INFO: renamed from: a */
    public AbstractC25659c mo86666a(long j, int i) {
        return new C25657a(this.f78515j, this, j, i);
    }
}
