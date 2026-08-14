package com.byazt.p459jg;

import com.byazt.p675tg.InterfaceC10114vf;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.byazt.jg.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1090, 71})
public class C8516dt implements InterfaceC8518mj {

    /* JADX INFO: renamed from: vf */
    public ByteBuffer f37496vf;

    public C8516dt() {
        mo39020t(10240);
    }

    /* JADX INFO: renamed from: vf */
    public void m39025vf(byte b) {
        this.f37496vf.put(b);
    }

    /* JADX INFO: renamed from: vf */
    public void m39026vf(byte[] bArr) {
        this.f37496vf.put(bArr);
    }

    /* JADX INFO: renamed from: vf */
    public int m39024vf() {
        return this.f37496vf.position();
    }

    /* JADX INFO: renamed from: dt */
    public void m39023dt(int i) {
        this.f37496vf.position(i + m39024vf());
    }

    /* JADX INFO: renamed from: a */
    public byte[] m39022a() {
        return this.f37496vf.array();
    }

    /* JADX INFO: renamed from: t */
    public void mo39020t(int i) {
        ByteBuffer byteBuffer = this.f37496vf;
        if (byteBuffer == null || i > byteBuffer.capacity()) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
            this.f37496vf = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        }
        this.f37496vf.clear();
    }
}
