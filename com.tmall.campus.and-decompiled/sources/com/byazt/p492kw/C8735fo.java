package com.byazt.p492kw;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: com.byazt.kw.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1074, 88})
public final class C8735fo implements InterfaceC8747tn {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8738i f38772a;

    /* JADX INFO: renamed from: dt */
    public final C8751z f38773dt;

    /* JADX INFO: renamed from: t */
    public final Inflater f38775t;

    /* JADX INFO: renamed from: vf */
    public int f38776vf = 0;

    /* JADX INFO: renamed from: i */
    public final CRC32 f38774i = new CRC32();

    public C8735fo(InterfaceC8747tn interfaceC8747tn) {
        if (interfaceC8747tn == null) {
            throw new IllegalArgumentException("source == null");
        }
        Inflater inflater = new Inflater(true);
        this.f38775t = inflater;
        InterfaceC8738i interfaceC8738iM40578vf = C8741l.m40578vf(interfaceC8747tn);
        this.f38772a = interfaceC8738iM40578vf;
        this.f38773dt = new C8751z(interfaceC8738iM40578vf, inflater);
    }

    @Override // com.byazt.p492kw.InterfaceC8747tn
    /* JADX INFO: renamed from: vf */
    public long mo35050vf(C8746t c8746t, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return 0L;
        }
        if (this.f38776vf == 0) {
            m40543a();
            this.f38776vf = 1;
        }
        if (this.f38776vf == 1) {
            long j2 = c8746t.f38803a;
            long jMo35050vf = this.f38773dt.mo35050vf(c8746t, j);
            if (jMo35050vf != -1) {
                m40545vf(c8746t, j2, jMo35050vf);
                return jMo35050vf;
            }
            this.f38776vf = 2;
        }
        if (this.f38776vf == 2) {
            m40544t();
            this.f38776vf = 3;
            if (!this.f38772a.mo40554i()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    /* JADX INFO: renamed from: a */
    private void m40543a() throws IOException {
        this.f38772a.mo40564vf(10L);
        byte bM40603a = this.f38772a.mo40559t().m40603a(3L);
        boolean z = ((bM40603a >> 1) & 1) == 1;
        if (z) {
            m40545vf(this.f38772a.mo40559t(), 0L, 10L);
        }
        m40546vf("ID1ID2", 8075, this.f38772a.mo40552g());
        this.f38772a.mo40570y(8L);
        if (((bM40603a >> 2) & 1) == 1) {
            this.f38772a.mo40564vf(2L);
            if (z) {
                m40545vf(this.f38772a.mo40559t(), 0L, 2L);
            }
            long jMo40571z = this.f38772a.mo40559t().mo40571z();
            this.f38772a.mo40564vf(jMo40571z);
            if (z) {
                m40545vf(this.f38772a.mo40559t(), 0L, jMo40571z);
            }
            this.f38772a.mo40570y(jMo40571z);
        }
        if (((bM40603a >> 3) & 1) == 1) {
            long jMo40561vf = this.f38772a.mo40561vf((byte) 0);
            if (jMo40561vf == -1) {
                throw new EOFException();
            }
            if (z) {
                m40545vf(this.f38772a.mo40559t(), 0L, jMo40561vf + 1);
            }
            this.f38772a.mo40570y(jMo40561vf + 1);
        }
        if (((bM40603a >> 4) & 1) == 1) {
            long jMo40561vf2 = this.f38772a.mo40561vf((byte) 0);
            if (jMo40561vf2 == -1) {
                throw new EOFException();
            }
            if (z) {
                m40545vf(this.f38772a.mo40559t(), 0L, jMo40561vf2 + 1);
            }
            this.f38772a.mo40570y(jMo40561vf2 + 1);
        }
        if (z) {
            m40546vf("FHCRC", this.f38772a.mo40571z(), (short) this.f38774i.getValue());
            this.f38774i.reset();
        }
    }

    /* JADX INFO: renamed from: t */
    private void m40544t() throws IOException {
        m40546vf("CRC", this.f38772a.mo40556l(), (int) this.f38774i.getValue());
        m40546vf("ISIZE", this.f38772a.mo40556l(), (int) this.f38775t.getBytesWritten());
    }

    @Override // com.byazt.p492kw.InterfaceC8747tn
    /* JADX INFO: renamed from: vf */
    public C8732c mo35051vf() {
        return this.f38772a.mo35051vf();
    }

    @Override // com.byazt.p492kw.InterfaceC8747tn, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f38773dt.close();
    }

    /* JADX INFO: renamed from: vf */
    private void m40545vf(C8746t c8746t, long j, long j2) {
        C8742lg c8742lg = c8746t.f38804vf;
        while (true) {
            int i = c8742lg.f38795t;
            int i2 = c8742lg.f38791a;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            c8742lg = c8742lg.f38797w;
        }
        while (j2 > 0) {
            int i3 = (int) (((long) c8742lg.f38791a) + j);
            int iMin = (int) Math.min(c8742lg.f38795t - i3, j2);
            this.f38774i.update(c8742lg.f38796vf, i3, iMin);
            j2 -= (long) iMin;
            c8742lg = c8742lg.f38797w;
            j = 0;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m40546vf(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }
}
