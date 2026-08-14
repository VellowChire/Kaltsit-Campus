package com.byazt.bfn;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.byazt.bfn.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1112, 73})
public class C7183i extends AbstractC7181fo {

    /* JADX INFO: renamed from: vf */
    public long f29996vf;

    public C7183i(InputStream inputStream) {
        super(inputStream);
    }

    @Override // com.byazt.bfn.AbstractC7181fo, java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) throws IOException {
        long jSkip;
        jSkip = super.skip(j);
        this.f29996vf += jSkip;
        return jSkip;
    }

    @Override // com.byazt.bfn.AbstractC7181fo
    /* JADX INFO: renamed from: vf */
    public synchronized void mo29437vf(int i) {
        if (i != -1) {
            this.f29996vf += (long) i;
        }
    }

    /* JADX INFO: renamed from: vf */
    public int m29444vf() {
        long jM29443a = m29443a();
        if (jM29443a <= 2147483647L) {
            return (int) jM29443a;
        }
        throw new ArithmeticException("The byte count " + jM29443a + " is too large to be converted to an int");
    }

    /* JADX INFO: renamed from: a */
    public synchronized long m29443a() {
        return this.f29996vf;
    }
}
