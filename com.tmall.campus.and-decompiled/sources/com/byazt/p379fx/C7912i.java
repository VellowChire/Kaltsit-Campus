package com.byazt.p379fx;

import com.byazt.p492kw.AbstractC8743mj;
import com.byazt.p492kw.C8746t;
import com.byazt.p492kw.InterfaceC8739jq;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.fx.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 525, 73})
public class C7912i extends AbstractC8743mj {

    /* JADX INFO: renamed from: vf */
    public boolean f33920vf;

    /* JADX INFO: renamed from: vf */
    public void mo35030vf(IOException iOException) {
    }

    public C7912i(InterfaceC8739jq interfaceC8739jq) {
        super(interfaceC8739jq);
    }

    @Override // com.byazt.p492kw.AbstractC8743mj, com.byazt.p492kw.InterfaceC8739jq
    /* JADX INFO: renamed from: a_ */
    public void mo26979a_(C8746t c8746t, long j) throws IOException {
        if (this.f33920vf) {
            c8746t.mo40570y(j);
            return;
        }
        try {
            super.mo26979a_(c8746t, j);
        } catch (IOException e) {
            this.f33920vf = true;
            mo35030vf(e);
        }
    }

    @Override // com.byazt.p492kw.AbstractC8743mj, com.byazt.p492kw.InterfaceC8739jq, java.io.Flushable
    public void flush() throws IOException {
        if (this.f33920vf) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.f33920vf = true;
            mo35030vf(e);
        }
    }

    @Override // com.byazt.p492kw.AbstractC8743mj, com.byazt.p492kw.InterfaceC8739jq, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f33920vf) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.f33920vf = true;
            mo35030vf(e);
        }
    }
}
