package com.byazt.p459jg;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.byazt.jg.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1090, 73})
public class C8517i implements InterfaceC8521w {

    /* JADX INFO: renamed from: vf */
    public InterfaceC8521w f37497vf;

    public C8517i(InterfaceC8521w interfaceC8521w) {
        this.f37497vf = interfaceC8521w;
    }

    @Override // com.byazt.p459jg.InterfaceC8521w
    /* JADX INFO: renamed from: vf */
    public long mo39033vf(long j) throws IOException {
        return this.f37497vf.mo39033vf(j);
    }

    @Override // com.byazt.p459jg.InterfaceC8521w
    /* JADX INFO: renamed from: c_ */
    public byte mo39027c_() throws IOException {
        return this.f37497vf.mo39027c_();
    }

    @Override // com.byazt.p459jg.InterfaceC8521w
    /* JADX INFO: renamed from: d_ */
    public void mo39028d_() throws IOException {
        this.f37497vf.mo39028d_();
    }

    @Override // com.byazt.p459jg.InterfaceC8521w
    /* JADX INFO: renamed from: t */
    public int mo39031t() {
        return this.f37497vf.mo39031t();
    }

    @Override // com.byazt.p459jg.InterfaceC8521w
    /* JADX INFO: renamed from: vf */
    public int mo39032vf(byte[] bArr, int i, int i2) throws IOException {
        return this.f37497vf.mo39032vf(bArr, i, i2);
    }

    @Override // com.byazt.p459jg.InterfaceC8521w
    /* JADX INFO: renamed from: dt */
    public int mo39029dt() throws IOException {
        return this.f37497vf.mo39029dt();
    }

    @Override // com.byazt.p459jg.InterfaceC8521w
    /* JADX INFO: renamed from: i */
    public InputStream mo39030i() throws IOException {
        mo39028d_();
        return this.f37497vf.mo39030i();
    }
}
