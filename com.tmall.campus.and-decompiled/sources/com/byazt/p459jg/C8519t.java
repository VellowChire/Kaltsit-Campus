package com.byazt.p459jg;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.byazt.jg.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1090, 15})
public class C8519t implements InterfaceC8521w {

    /* JADX INFO: renamed from: vf */
    public final ByteBuffer f37498vf;

    public C8519t(ByteBuffer byteBuffer) {
        this.f37498vf = byteBuffer;
        byteBuffer.position(0);
    }

    @Override // com.byazt.p459jg.InterfaceC8521w
    /* JADX INFO: renamed from: vf */
    public long mo39033vf(long j) throws IOException {
        ByteBuffer byteBuffer = this.f37498vf;
        byteBuffer.position((int) (((long) byteBuffer.position()) + j));
        return j;
    }

    @Override // com.byazt.p459jg.InterfaceC8521w
    /* JADX INFO: renamed from: c_ */
    public byte mo39027c_() throws IOException {
        return this.f37498vf.get();
    }

    @Override // com.byazt.p459jg.InterfaceC8521w
    /* JADX INFO: renamed from: d_ */
    public void mo39028d_() throws IOException {
        this.f37498vf.position(0);
    }

    @Override // com.byazt.p459jg.InterfaceC8521w
    /* JADX INFO: renamed from: t */
    public int mo39031t() {
        return this.f37498vf.position();
    }

    @Override // com.byazt.p459jg.InterfaceC8521w
    /* JADX INFO: renamed from: vf */
    public int mo39032vf(byte[] bArr, int i, int i2) throws IOException {
        this.f37498vf.get(bArr, i, i2);
        return i2;
    }

    @Override // com.byazt.p459jg.InterfaceC8521w
    /* JADX INFO: renamed from: dt */
    public int mo39029dt() throws IOException {
        return this.f37498vf.limit() - this.f37498vf.position();
    }

    @Override // com.byazt.p459jg.InterfaceC8521w
    /* JADX INFO: renamed from: i */
    public InputStream mo39030i() throws IOException {
        return new ByteArrayInputStream(this.f37498vf.array());
    }
}
