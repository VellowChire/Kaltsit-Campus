package com.byazt.p492kw;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.kw.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1074, 120})
public abstract class AbstractC8743mj implements InterfaceC8739jq {

    /* JADX INFO: renamed from: vf */
    public final InterfaceC8739jq f38798vf;

    public AbstractC8743mj(InterfaceC8739jq interfaceC8739jq) {
        if (interfaceC8739jq == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f38798vf = interfaceC8739jq;
    }

    @Override // com.byazt.p492kw.InterfaceC8739jq
    /* JADX INFO: renamed from: a_ */
    public void mo26979a_(C8746t c8746t, long j) throws IOException {
        this.f38798vf.mo26979a_(c8746t, j);
    }

    @Override // com.byazt.p492kw.InterfaceC8739jq, java.io.Flushable
    public void flush() throws IOException {
        this.f38798vf.flush();
    }

    @Override // com.byazt.p492kw.InterfaceC8739jq
    /* JADX INFO: renamed from: vf */
    public C8732c mo40572vf() {
        return this.f38798vf.mo40572vf();
    }

    @Override // com.byazt.p492kw.InterfaceC8739jq, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f38798vf.close();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f38798vf.toString() + ")";
    }
}
