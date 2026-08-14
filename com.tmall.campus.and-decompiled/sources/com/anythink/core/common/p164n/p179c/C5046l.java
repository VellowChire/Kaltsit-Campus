package com.anythink.core.common.p164n.p179c;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: com.anythink.core.common.n.c.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C5046l implements InterfaceC5057w {

    /* JADX INFO: renamed from: a */
    private static final byte f16607a = 1;

    /* JADX INFO: renamed from: b */
    private static final byte f16608b = 2;

    /* JADX INFO: renamed from: c */
    private static final byte f16609c = 3;

    /* JADX INFO: renamed from: d */
    private static final byte f16610d = 4;

    /* JADX INFO: renamed from: e */
    private static final byte f16611e = 0;

    /* JADX INFO: renamed from: f */
    private static final byte f16612f = 1;

    /* JADX INFO: renamed from: g */
    private static final byte f16613g = 2;

    /* JADX INFO: renamed from: h */
    private static final byte f16614h = 3;

    /* JADX INFO: renamed from: j */
    private final InterfaceC5039e f16616j;

    /* JADX INFO: renamed from: k */
    private final Inflater f16617k;

    /* JADX INFO: renamed from: l */
    private final C5047m f16618l;

    /* JADX INFO: renamed from: i */
    private int f16615i = 0;

    /* JADX INFO: renamed from: m */
    private final CRC32 f16619m = new CRC32();

    public C5046l(InterfaceC5057w interfaceC5057w) {
        if (interfaceC5057w == null) {
            throw new IllegalArgumentException("source == null");
        }
        Inflater inflater = new Inflater(true);
        this.f16617k = inflater;
        InterfaceC5039e interfaceC5039eM13228a = C5048n.m13228a(interfaceC5057w);
        this.f16616j = interfaceC5039eM13228a;
        this.f16618l = new C5047m(interfaceC5039eM13228a, inflater);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
    /* JADX INFO: renamed from: a_ */
    public final long mo11903a_(C5037c c5037c, long j) throws IOException {
        long j2;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return 0L;
        }
        if (this.f16615i == 0) {
            this.f16616j.mo13077a(10L);
            byte bM13092c = this.f16616j.mo13094c().m13092c(3L);
            boolean z = ((bM13092c >> 1) & 1) == 1;
            if (z) {
                m13221a(this.f16616j.mo13094c(), 0L, 10L);
            }
            m13222a("ID1ID2", 8075, this.f16616j.mo13126l());
            this.f16616j.mo13117i(8L);
            if (((bM13092c >> 2) & 1) == 1) {
                this.f16616j.mo13077a(2L);
                if (z) {
                    m13221a(this.f16616j.mo13094c(), 0L, 2L);
                }
                long jMo13133o = this.f16616j.mo13094c().mo13133o();
                this.f16616j.mo13077a(jMo13133o);
                if (z) {
                    j2 = jMo13133o;
                    m13221a(this.f16616j.mo13094c(), 0L, jMo13133o);
                } else {
                    j2 = jMo13133o;
                }
                this.f16616j.mo13117i(j2);
            }
            if (((bM13092c >> 3) & 1) == 1) {
                long jMo13060a = this.f16616j.mo13060a((byte) 0);
                if (jMo13060a == -1) {
                    throw new EOFException();
                }
                if (z) {
                    m13221a(this.f16616j.mo13094c(), 0L, jMo13060a + 1);
                }
                this.f16616j.mo13117i(jMo13060a + 1);
            }
            if (((bM13092c >> 4) & 1) == 1) {
                long jMo13060a2 = this.f16616j.mo13060a((byte) 0);
                if (jMo13060a2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    m13221a(this.f16616j.mo13094c(), 0L, jMo13060a2 + 1);
                }
                this.f16616j.mo13117i(jMo13060a2 + 1);
            }
            if (z) {
                m13222a("FHCRC", this.f16616j.mo13133o(), (short) this.f16619m.getValue());
                this.f16619m.reset();
            }
            this.f16615i = 1;
        }
        if (this.f16615i == 1) {
            long j3 = c5037c.f16580c;
            long jMo11903a_ = this.f16618l.mo11903a_(c5037c, j);
            if (jMo11903a_ != -1) {
                m13221a(c5037c, j3, jMo11903a_);
                return jMo11903a_;
            }
            this.f16615i = 2;
        }
        if (this.f16615i == 2) {
            m13222a("CRC", this.f16616j.mo13134p(), (int) this.f16619m.getValue());
            m13222a("ISIZE", this.f16616j.mo13134p(), (int) this.f16617k.getBytesWritten());
            this.f16615i = 3;
            if (!this.f16616j.mo13111g()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    /* JADX INFO: renamed from: b */
    private void m13223b() throws IOException {
        this.f16616j.mo13077a(10L);
        byte bM13092c = this.f16616j.mo13094c().m13092c(3L);
        boolean z = ((bM13092c >> 1) & 1) == 1;
        if (z) {
            m13221a(this.f16616j.mo13094c(), 0L, 10L);
        }
        m13222a("ID1ID2", 8075, this.f16616j.mo13126l());
        this.f16616j.mo13117i(8L);
        if (((bM13092c >> 2) & 1) == 1) {
            this.f16616j.mo13077a(2L);
            if (z) {
                m13221a(this.f16616j.mo13094c(), 0L, 2L);
            }
            long jM13264a = C5059y.m13264a(this.f16616j.mo13094c().mo13126l());
            this.f16616j.mo13077a(jM13264a);
            if (z) {
                m13221a(this.f16616j.mo13094c(), 0L, jM13264a);
            }
            this.f16616j.mo13117i(jM13264a);
        }
        if (((bM13092c >> 3) & 1) == 1) {
            long jMo13060a = this.f16616j.mo13060a((byte) 0);
            if (jMo13060a == -1) {
                throw new EOFException();
            }
            if (z) {
                m13221a(this.f16616j.mo13094c(), 0L, jMo13060a + 1);
            }
            this.f16616j.mo13117i(jMo13060a + 1);
        }
        if (((bM13092c >> 4) & 1) == 1) {
            long jMo13060a2 = this.f16616j.mo13060a((byte) 0);
            if (jMo13060a2 == -1) {
                throw new EOFException();
            }
            if (z) {
                m13221a(this.f16616j.mo13094c(), 0L, jMo13060a2 + 1);
            }
            this.f16616j.mo13117i(jMo13060a2 + 1);
        }
        if (z) {
            m13222a("FHCRC", this.f16616j.mo13133o(), (short) this.f16619m.getValue());
            this.f16619m.reset();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m13224c() throws IOException {
        m13222a("CRC", this.f16616j.mo13134p(), (int) this.f16619m.getValue());
        m13222a("ISIZE", this.f16616j.mo13134p(), (int) this.f16617k.getBytesWritten());
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
    /* JADX INFO: renamed from: a */
    public final C5058x mo11902a() {
        return this.f16616j.mo11902a();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f16618l.close();
    }

    /* JADX INFO: renamed from: a */
    private void m13221a(C5037c c5037c, long j, long j2) {
        C5053s c5053s = c5037c.f16579b;
        while (true) {
            int i = c5053s.f16650e;
            int i2 = c5053s.f16649d;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            c5053s = c5053s.f16653h;
        }
        while (j2 > 0) {
            int i3 = (int) (((long) c5053s.f16649d) + j);
            int iMin = (int) Math.min(c5053s.f16650e - i3, j2);
            this.f16619m.update(c5053s.f16648c, i3, iMin);
            j2 -= (long) iMin;
            c5053s = c5053s.f16653h;
            j = 0;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m13222a(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }
}
