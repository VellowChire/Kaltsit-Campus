package com.byazt.p543ni;

import com.byazt.bdp.C7165mj;
import com.byazt.bdp.C7166t;
import com.byazt.p262an.C7022g;
import com.byazt.p262an.C7023i;
import com.byazt.p262an.C7029y;
import com.byazt.p262an.C7030z;
import com.byazt.p262an.InterfaceC7026t;
import com.byazt.p430ib.AbstractC8243gn;
import com.byazt.p430ib.C8246jq;
import com.byazt.p430ib.C8250mg;
import com.byazt.p430ib.C8254p;
import com.byazt.p430ib.C8260tn;
import com.byazt.p430ib.C8263ww;
import com.byazt.p492kw.C8732c;
import com.byazt.p492kw.C8736g;
import com.byazt.p492kw.C8741l;
import com.byazt.p492kw.C8746t;
import com.byazt.p492kw.InterfaceC8734dt;
import com.byazt.p492kw.InterfaceC8738i;
import com.byazt.p492kw.InterfaceC8739jq;
import com.byazt.p492kw.InterfaceC8747tn;
import com.byazt.p612qq.AbstractC9650vf;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.mxchip.nordicscanner.ScanResult;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import mtopsdk.network.impl.ResponseProtocolType;
import org.json.HTTP;

/* JADX INFO: renamed from: com.byazt.ni.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, ScanResult.TX_POWER_NOT_PRESENT, 16})
public final class C9142vf implements InterfaceC7026t {

    /* JADX INFO: renamed from: a */
    public final C7165mj f40535a;

    /* JADX INFO: renamed from: dt */
    public final InterfaceC8734dt f40536dt;

    /* JADX INFO: renamed from: t */
    public final InterfaceC8738i f40538t;

    /* JADX INFO: renamed from: vf */
    public final C8254p f40539vf;

    /* JADX INFO: renamed from: i */
    public int f40537i = 0;

    /* JADX INFO: renamed from: w */
    public long f40540w = 262144;

    public C9142vf(C8254p c8254p, C7165mj c7165mj, InterfaceC8738i interfaceC8738i, InterfaceC8734dt interfaceC8734dt) {
        this.f40539vf = c8254p;
        this.f40535a = c7165mj;
        this.f40538t = interfaceC8738i;
        this.f40536dt = interfaceC8734dt;
    }

    @Override // com.byazt.p262an.InterfaceC7026t
    /* JADX INFO: renamed from: vf */
    public InterfaceC8739jq mo27019vf(C8263ww c8263ww, long j) {
        if ("chunked".equalsIgnoreCase(c8263ww.m37662vf("Transfer-Encoding"))) {
            return m42915i();
        }
        if (j != -1) {
            return m42916vf(j);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // com.byazt.p262an.InterfaceC7026t
    /* JADX INFO: renamed from: t */
    public void mo27016t() {
        C7166t c7166tM29314a = this.f40535a.m29314a();
        if (c7166tM29314a != null) {
            c7166tM29314a.m29331a();
        }
    }

    @Override // com.byazt.p262an.InterfaceC7026t
    /* JADX INFO: renamed from: vf */
    public void mo27021vf(C8263ww c8263ww) throws IOException {
        m42918vf(c8263ww.m37660t(), C7022g.m26993vf(c8263ww, this.f40535a.m29314a().mo29336vf().m37519a().type()));
    }

    @Override // com.byazt.p262an.InterfaceC7026t
    /* JADX INFO: renamed from: vf */
    public AbstractC8243gn mo27017vf(C8250mg c8250mg) throws IOException {
        String strM37490vf = c8250mg.m37490vf("Content-Type");
        if (!C7023i.m26997t(c8250mg)) {
            return new C7029y(strM37490vf, 0L, C8741l.m40578vf(m42913a(0L)));
        }
        if ("chunked".equalsIgnoreCase(c8250mg.m37490vf("Transfer-Encoding"))) {
            return new C7029y(strM37490vf, -1L, C8741l.m40578vf(m42917vf(c8250mg.m37489vf().m37661vf())));
        }
        long jM27001vf = C7023i.m27001vf(c8250mg);
        if (jM27001vf != -1) {
            return new C7029y(strM37490vf, jM27001vf, C8741l.m40578vf(m42913a(jM27001vf)));
        }
        return new C7029y(strM37490vf, -1L, C8741l.m40578vf(m42920w()));
    }

    @Override // com.byazt.p262an.InterfaceC7026t
    /* JADX INFO: renamed from: vf */
    public void mo27020vf() throws IOException {
        this.f40536dt.flush();
    }

    @Override // com.byazt.p262an.InterfaceC7026t
    /* JADX INFO: renamed from: a */
    public void mo27015a() throws IOException {
        this.f40536dt.flush();
    }

    /* JADX INFO: renamed from: vf */
    public void m42918vf(C8246jq c8246jq, String str) throws IOException {
        if (this.f40537i != 0) {
            throw new IllegalStateException("state: " + this.f40537i);
        }
        this.f40536dt.mo40533a(str).mo40533a(HTTP.CRLF);
        int iM37455vf = c8246jq.m37455vf();
        for (int i2 = 0; i2 < iM37455vf; i2++) {
            this.f40536dt.mo40533a(c8246jq.m37456vf(i2)).mo40533a(ResponseProtocolType.COMMENT).mo40533a(c8246jq.m37452a(i2)).mo40533a(HTTP.CRLF);
        }
        this.f40536dt.mo40533a(HTTP.CRLF);
        this.f40537i = 1;
    }

    @Override // com.byazt.p262an.InterfaceC7026t
    /* JADX INFO: renamed from: vf */
    public C8250mg.vf mo27018vf(boolean z) throws IOException {
        int i2 = this.f40537i;
        if (i2 != 1 && i2 != 3) {
            throw new IllegalStateException("state: " + this.f40537i);
        }
        try {
            C7030z c7030zM27031vf = C7030z.m27031vf(m42912mj());
            C8250mg.vf vfVarM37505vf = new C8250mg.vf().m37503vf(c7030zM27031vf.f28532vf).m37500vf(c7030zM27031vf.f28530a).m37508vf(c7030zM27031vf.f28531t).m37505vf(m42914dt());
            if (z && c7030zM27031vf.f28530a == 100) {
                return null;
            }
            this.f40537i = 4;
            return vfVarM37505vf;
        } catch (EOFException e) {
            IOException iOException = new IOException("unexpected end of stream on " + this.f40535a);
            iOException.initCause(e);
            throw iOException;
        }
    }

    /* JADX INFO: renamed from: mj */
    private String m42912mj() throws IOException {
        String strMo40553i = this.f40538t.mo40553i(this.f40540w);
        this.f40540w -= (long) strMo40553i.length();
        return strMo40553i;
    }

    /* JADX INFO: renamed from: dt */
    public C8246jq m42914dt() throws IOException {
        C8246jq.vf vfVar = new C8246jq.vf();
        while (true) {
            String strM42912mj = m42912mj();
            if (strM42912mj.length() != 0) {
                AbstractC9650vf.f43308vf.mo37560vf(vfVar, strM42912mj);
            } else {
                return vfVar.m37464vf();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC8739jq m42915i() {
        if (this.f40537i != 1) {
            throw new IllegalStateException("state: " + this.f40537i);
        }
        this.f40537i = 2;
        return new a();
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC8739jq m42916vf(long j) {
        if (this.f40537i != 1) {
            throw new IllegalStateException("state: " + this.f40537i);
        }
        this.f40537i = 2;
        return new dt(j);
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC8747tn m42913a(long j) throws IOException {
        if (this.f40537i != 4) {
            throw new IllegalStateException("state: " + this.f40537i);
        }
        this.f40537i = 5;
        return new i(j);
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC8747tn m42917vf(C8260tn c8260tn) throws IOException {
        if (this.f40537i != 4) {
            throw new IllegalStateException("state: " + this.f40537i);
        }
        this.f40537i = 5;
        return new t(c8260tn);
    }

    /* JADX INFO: renamed from: w */
    public InterfaceC8747tn m42920w() throws IOException {
        if (this.f40537i != 4) {
            throw new IllegalStateException("state: " + this.f40537i);
        }
        C7165mj c7165mj = this.f40535a;
        if (c7165mj == null) {
            throw new IllegalStateException("streamAllocation == null");
        }
        this.f40537i = 5;
        c7165mj.m29315dt();
        return new w();
    }

    /* JADX INFO: renamed from: vf */
    public void m42919vf(C8736g c8736g) {
        C8732c c8732cM40547vf = c8736g.m40547vf();
        c8736g.m40548vf(C8732c.f38766t);
        c8732cM40547vf.mo40516w();
        c8732cM40547vf.mo40509i();
    }

    /* JADX INFO: renamed from: com.byazt.ni.vf$dt */
    @InterfaceC10114vf(m49241vf = {0, 1, ScanResult.TX_POWER_NOT_PRESENT, 1292})
    public final class dt implements InterfaceC8739jq {

        /* JADX INFO: renamed from: a */
        public final C8736g f40544a;

        /* JADX INFO: renamed from: dt */
        public long f40545dt;

        /* JADX INFO: renamed from: t */
        public boolean f40546t;

        public dt(long j) {
            this.f40544a = new C8736g(C9142vf.this.f40536dt.mo40572vf());
            this.f40545dt = j;
        }

        @Override // com.byazt.p492kw.InterfaceC8739jq
        /* JADX INFO: renamed from: vf */
        public C8732c mo40572vf() {
            return this.f40544a;
        }

        @Override // com.byazt.p492kw.InterfaceC8739jq
        /* JADX INFO: renamed from: a_ */
        public void mo26979a_(C8746t c8746t, long j) throws IOException {
            if (this.f40546t) {
                throw new IllegalStateException("closed");
            }
            C9649t.m46156vf(c8746t.m40604a(), 0L, j);
            if (j > this.f40545dt) {
                throw new ProtocolException("expected " + this.f40545dt + " bytes but received " + j);
            }
            C9142vf.this.f40536dt.mo26979a_(c8746t, j);
            this.f40545dt -= j;
        }

        @Override // com.byazt.p492kw.InterfaceC8739jq, java.io.Flushable
        public void flush() throws IOException {
            if (this.f40546t) {
                return;
            }
            C9142vf.this.f40536dt.flush();
        }

        @Override // com.byazt.p492kw.InterfaceC8739jq, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f40546t) {
                return;
            }
            this.f40546t = true;
            if (this.f40545dt > 0) {
                throw new ProtocolException("unexpected end of stream");
            }
            C9142vf.this.m42919vf(this.f40544a);
            C9142vf.this.f40537i = 3;
        }
    }

    /* JADX INFO: renamed from: com.byazt.ni.vf$a */
    @InterfaceC10114vf(m49241vf = {0, 1, ScanResult.TX_POWER_NOT_PRESENT, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA})
    public final class a implements InterfaceC8739jq {

        /* JADX INFO: renamed from: a */
        public final C8736g f40541a;

        /* JADX INFO: renamed from: t */
        public boolean f40542t;

        public a() {
            this.f40541a = new C8736g(C9142vf.this.f40536dt.mo40572vf());
        }

        @Override // com.byazt.p492kw.InterfaceC8739jq
        /* JADX INFO: renamed from: vf */
        public C8732c mo40572vf() {
            return this.f40541a;
        }

        @Override // com.byazt.p492kw.InterfaceC8739jq
        /* JADX INFO: renamed from: a_ */
        public void mo26979a_(C8746t c8746t, long j) throws IOException {
            if (this.f40542t) {
                throw new IllegalStateException("closed");
            }
            if (j == 0) {
                return;
            }
            C9142vf.this.f40536dt.mo40542z(j);
            C9142vf.this.f40536dt.mo40533a(HTTP.CRLF);
            C9142vf.this.f40536dt.mo26979a_(c8746t, j);
            C9142vf.this.f40536dt.mo40533a(HTTP.CRLF);
        }

        @Override // com.byazt.p492kw.InterfaceC8739jq, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (this.f40542t) {
                return;
            }
            C9142vf.this.f40536dt.flush();
        }

        @Override // com.byazt.p492kw.InterfaceC8739jq, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (this.f40542t) {
                return;
            }
            this.f40542t = true;
            C9142vf.this.f40536dt.mo40533a("0\r\n\r\n");
            C9142vf.this.m42919vf(this.f40541a);
            C9142vf.this.f40537i = 3;
        }
    }

    /* JADX INFO: renamed from: com.byazt.ni.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, ScanResult.TX_POWER_NOT_PRESENT, 303})
    public abstract class vf implements InterfaceC8747tn {

        /* JADX INFO: renamed from: a */
        public boolean f40554a;

        /* JADX INFO: renamed from: t */
        public long f40556t;

        /* JADX INFO: renamed from: vf */
        public final C8736g f40557vf;

        private vf() {
            this.f40557vf = new C8736g(C9142vf.this.f40538t.mo35051vf());
            this.f40556t = 0L;
        }

        @Override // com.byazt.p492kw.InterfaceC8747tn
        /* JADX INFO: renamed from: vf */
        public C8732c mo35051vf() {
            return this.f40557vf;
        }

        @Override // com.byazt.p492kw.InterfaceC8747tn
        /* JADX INFO: renamed from: vf */
        public long mo35050vf(C8746t c8746t, long j) throws IOException {
            try {
                long jMo35050vf = C9142vf.this.f40538t.mo35050vf(c8746t, j);
                if (jMo35050vf > 0) {
                    this.f40556t += jMo35050vf;
                }
                return jMo35050vf;
            } catch (IOException e) {
                m42922vf(false, e);
                throw e;
            }
        }

        /* JADX INFO: renamed from: vf */
        public final void m42922vf(boolean z, IOException iOException) throws IOException {
            C9142vf c9142vf = C9142vf.this;
            int i = c9142vf.f40537i;
            if (i == 6) {
                return;
            }
            if (i != 5) {
                throw new IllegalStateException("state: " + C9142vf.this.f40537i);
            }
            c9142vf.m42919vf(this.f40557vf);
            C9142vf c9142vf2 = C9142vf.this;
            c9142vf2.f40537i = 6;
            C7165mj c7165mj = c9142vf2.f40535a;
            if (c7165mj != null) {
                c7165mj.m29323vf(!z, c9142vf2, this.f40556t, iOException);
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.ni.vf$i */
    @InterfaceC10114vf(m49241vf = {0, 1, ScanResult.TX_POWER_NOT_PRESENT, 128})
    public class i extends vf {

        /* JADX INFO: renamed from: w */
        public long f40549w;

        public i(long j) throws IOException {
            super();
            this.f40549w = j;
            if (j == 0) {
                m42922vf(true, (IOException) null);
            }
        }

        @Override // com.byazt.p543ni.C9142vf.vf, com.byazt.p492kw.InterfaceC8747tn
        /* JADX INFO: renamed from: vf */
        public long mo35050vf(C8746t c8746t, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
            if (this.f40554a) {
                throw new IllegalStateException("closed");
            }
            long j2 = this.f40549w;
            if (j2 == 0) {
                return -1L;
            }
            long jMo35050vf = super.mo35050vf(c8746t, Math.min(j2, j));
            if (jMo35050vf == -1) {
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m42922vf(false, (IOException) protocolException);
                throw protocolException;
            }
            long j3 = this.f40549w - jMo35050vf;
            this.f40549w = j3;
            if (j3 == 0) {
                m42922vf(true, (IOException) null);
            }
            return jMo35050vf;
        }

        @Override // com.byazt.p492kw.InterfaceC8747tn, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f40554a) {
                return;
            }
            if (this.f40549w != 0 && !C9649t.m46159vf(this, 100, TimeUnit.MILLISECONDS)) {
                m42922vf(false, (IOException) null);
            }
            this.f40554a = true;
        }
    }

    /* JADX INFO: renamed from: com.byazt.ni.vf$t */
    @InterfaceC10114vf(m49241vf = {0, 1, ScanResult.TX_POWER_NOT_PRESENT, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE})
    public class t extends vf {

        /* JADX INFO: renamed from: mj */
        public long f40551mj;

        /* JADX INFO: renamed from: w */
        public final C8260tn f40552w;

        /* JADX INFO: renamed from: y */
        public boolean f40553y;

        public t(C8260tn c8260tn) {
            super();
            this.f40551mj = -1L;
            this.f40553y = true;
            this.f40552w = c8260tn;
        }

        @Override // com.byazt.p543ni.C9142vf.vf, com.byazt.p492kw.InterfaceC8747tn
        /* JADX INFO: renamed from: vf */
        public long mo35050vf(C8746t c8746t, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
            if (this.f40554a) {
                throw new IllegalStateException("closed");
            }
            if (!this.f40553y) {
                return -1L;
            }
            long j2 = this.f40551mj;
            if (j2 == 0 || j2 == -1) {
                m42921a();
                if (!this.f40553y) {
                    return -1L;
                }
            }
            long jMo35050vf = super.mo35050vf(c8746t, Math.min(j, this.f40551mj));
            if (jMo35050vf == -1) {
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m42922vf(false, (IOException) protocolException);
                throw protocolException;
            }
            this.f40551mj -= jMo35050vf;
            return jMo35050vf;
        }

        /* JADX INFO: renamed from: a */
        private void m42921a() throws IOException {
            if (this.f40551mj != -1) {
                C9142vf.this.f40538t.mo40558qa();
            }
            try {
                this.f40551mj = C9142vf.this.f40538t.mo40555ju();
                String strTrim = C9142vf.this.f40538t.mo40558qa().trim();
                if (this.f40551mj < 0 || !(strTrim.isEmpty() || strTrim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f40551mj + strTrim + "\"");
                }
                if (this.f40551mj == 0) {
                    this.f40553y = false;
                    C7023i.m27004vf(C9142vf.this.f40539vf.m37552w(), this.f40552w, C9142vf.this.m42914dt());
                    m42922vf(true, (IOException) null);
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // com.byazt.p492kw.InterfaceC8747tn, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f40554a) {
                return;
            }
            if (this.f40553y && !C9649t.m46159vf(this, 100, TimeUnit.MILLISECONDS)) {
                m42922vf(false, (IOException) null);
            }
            this.f40554a = true;
        }
    }

    /* JADX INFO: renamed from: com.byazt.ni.vf$w */
    @InterfaceC10114vf(m49241vf = {0, 1, ScanResult.TX_POWER_NOT_PRESENT, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID})
    public class w extends vf {

        /* JADX INFO: renamed from: w */
        public boolean f40559w;

        public w() {
            super();
        }

        @Override // com.byazt.p543ni.C9142vf.vf, com.byazt.p492kw.InterfaceC8747tn
        /* JADX INFO: renamed from: vf */
        public long mo35050vf(C8746t c8746t, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
            if (this.f40554a) {
                throw new IllegalStateException("closed");
            }
            if (this.f40559w) {
                return -1L;
            }
            long jMo35050vf = super.mo35050vf(c8746t, j);
            if (jMo35050vf != -1) {
                return jMo35050vf;
            }
            this.f40559w = true;
            m42922vf(true, (IOException) null);
            return -1L;
        }

        @Override // com.byazt.p492kw.InterfaceC8747tn, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f40554a) {
                return;
            }
            if (!this.f40559w) {
                m42922vf(false, (IOException) null);
            }
            this.f40554a = true;
        }
    }
}
