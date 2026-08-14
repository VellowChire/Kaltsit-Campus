package com.anythink.core.common.p164n.p166b.p167a.p172e;

import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p172e.C4972d;
import com.anythink.core.common.p164n.p179c.C5037c;
import com.anythink.core.common.p164n.p179c.C5040f;
import com.anythink.core.common.p164n.p179c.C5058x;
import com.anythink.core.common.p164n.p179c.InterfaceC5039e;
import com.anythink.core.common.p164n.p179c.InterfaceC5057w;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.h */
/* JADX INFO: loaded from: classes2.dex */
final class C4976h implements Closeable {

    /* JADX INFO: renamed from: a */
    static final Logger f15910a = Logger.getLogger(C4973e.class.getName());

    /* JADX INFO: renamed from: b */
    final C4972d.a f15911b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC5039e f15912c;

    /* JADX INFO: renamed from: d */
    private final a f15913d;

    /* JADX INFO: renamed from: e */
    private final boolean f15914e;

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.h$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo12280a();

        /* JADX INFO: renamed from: a */
        void mo12281a(int i, long j);

        /* JADX INFO: renamed from: a */
        void mo12282a(int i, EnumC4970b enumC4970b);

        /* JADX INFO: renamed from: a */
        void mo12283a(int i, C5040f c5040f);

        /* JADX INFO: renamed from: a */
        void mo12284a(int i, List<C4971c> list);

        /* JADX INFO: renamed from: a */
        void mo12285a(C4981m c4981m);

        /* JADX INFO: renamed from: a */
        void mo12286a(boolean z, int i, int i2);

        /* JADX INFO: renamed from: a */
        void mo12287a(boolean z, int i, InterfaceC5039e interfaceC5039e, int i2);

        /* JADX INFO: renamed from: a */
        void mo12288a(boolean z, int i, List<C4971c> list);

        /* JADX INFO: renamed from: b */
        void mo12289b();

        /* JADX INFO: renamed from: d */
        void mo12290d();
    }

    public C4976h(InterfaceC5039e interfaceC5039e, boolean z) {
        this.f15912c = interfaceC5039e;
        this.f15914e = z;
        a aVar = new a(interfaceC5039e);
        this.f15913d = aVar;
        this.f15911b = new C4972d.a(aVar, (byte) 0);
    }

    /* JADX INFO: renamed from: a */
    public final void m12306a(b bVar) throws IOException {
        if (this.f15914e) {
            if (!m12307a(true, bVar)) {
                throw C4973e.m12229b("Required SETTINGS preface not received", new Object[0]);
            }
            return;
        }
        InterfaceC5039e interfaceC5039e = this.f15912c;
        C5040f c5040f = C4973e.f15795a;
        C5040f c5040fMo13102d = interfaceC5039e.mo13102d(c5040f.mo13199j());
        Logger logger = f15910a;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(C4955c.m12074a("<< CONNECTION %s", c5040fMo13102d.mo13196g()));
        }
        if (!c5040f.equals(c5040fMo13102d)) {
            throw C4973e.m12229b("Expected a connection header but was %s", c5040fMo13102d.mo13181a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final boolean m12307a(boolean z, b bVar) throws IOException {
        try {
            this.f15912c.mo13077a(9L);
            int iM12294a = m12294a(this.f15912c);
            if (iM12294a < 0 || iM12294a > 16384) {
                throw C4973e.m12229b("FRAME_SIZE_ERROR: %s", Integer.valueOf(iM12294a));
            }
            byte bMo13121k = (byte) (this.f15912c.mo13121k() & 255);
            if (z && bMo13121k != 4) {
                throw C4973e.m12229b("Expected a SETTINGS frame but was %s", Byte.valueOf(bMo13121k));
            }
            byte bMo13121k2 = (byte) (this.f15912c.mo13121k() & 255);
            int iMo13127m = this.f15912c.mo13127m() & Integer.MAX_VALUE;
            Logger logger = f15910a;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(C4973e.m12228a(true, iMo13127m, iM12294a, bMo13121k, bMo13121k2));
            }
            switch (bMo13121k) {
                case 0:
                    if (iMo13127m == 0) {
                        throw C4973e.m12229b("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
                    }
                    boolean z2 = (bMo13121k2 & 1) != 0;
                    if ((bMo13121k2 & 32) != 0) {
                        throw C4973e.m12229b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
                    }
                    short sMo13121k = (bMo13121k2 & 8) != 0 ? (short) (this.f15912c.mo13121k() & 255) : (short) 0;
                    bVar.mo12287a(z2, iMo13127m, this.f15912c, m12293a(iM12294a, bMo13121k2, sMo13121k));
                    this.f15912c.mo13117i(sMo13121k);
                    return true;
                case 1:
                    if (iMo13127m == 0) {
                        throw C4973e.m12229b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
                    }
                    boolean z3 = (bMo13121k2 & 1) != 0;
                    short sMo13121k2 = (bMo13121k2 & 8) != 0 ? (short) (this.f15912c.mo13121k() & 255) : (short) 0;
                    if ((bMo13121k2 & 32) != 0) {
                        m12296a();
                        iM12294a -= 5;
                    }
                    bVar.mo12288a(z3, iMo13127m, m12295a(m12293a(iM12294a, bMo13121k2, sMo13121k2), sMo13121k2, bMo13121k2, iMo13127m));
                    return true;
                case 2:
                    if (iM12294a != 5) {
                        throw C4973e.m12229b("TYPE_PRIORITY length: %d != 5", Integer.valueOf(iM12294a));
                    }
                    if (iMo13127m == 0) {
                        throw C4973e.m12229b("TYPE_PRIORITY streamId == 0", new Object[0]);
                    }
                    m12296a();
                    return true;
                case 3:
                    if (iM12294a != 4) {
                        throw C4973e.m12229b("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(iM12294a));
                    }
                    if (iMo13127m == 0) {
                        throw C4973e.m12229b("TYPE_RST_STREAM streamId == 0", new Object[0]);
                    }
                    int iMo13127m2 = this.f15912c.mo13127m();
                    EnumC4970b enumC4970bM12196a = EnumC4970b.m12196a(iMo13127m2);
                    if (enumC4970bM12196a == null) {
                        throw C4973e.m12229b("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(iMo13127m2));
                    }
                    bVar.mo12282a(iMo13127m, enumC4970bM12196a);
                    return true;
                case 4:
                    if (iMo13127m != 0) {
                        throw C4973e.m12229b("TYPE_SETTINGS streamId != 0", new Object[0]);
                    }
                    if ((bMo13121k2 & 1) == 0) {
                        if (iM12294a % 6 != 0) {
                            throw C4973e.m12229b("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(iM12294a));
                        }
                        C4981m c4981m = new C4981m();
                        for (int i = 0; i < iM12294a; i += 6) {
                            int iMo13126l = this.f15912c.mo13126l() & 65535;
                            int iMo13127m3 = this.f15912c.mo13127m();
                            if (iMo13126l == 2) {
                                if (iMo13127m3 != 0 && iMo13127m3 != 1) {
                                    throw C4973e.m12229b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                                }
                            } else if (iMo13126l == 3) {
                                iMo13126l = 4;
                            } else if (iMo13126l != 4) {
                                if (iMo13126l == 5 && (iMo13127m3 < 16384 || iMo13127m3 > 16777215)) {
                                    throw C4973e.m12229b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(iMo13127m3));
                                }
                            } else {
                                if (iMo13127m3 < 0) {
                                    throw C4973e.m12229b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                }
                                iMo13126l = 7;
                            }
                            c4981m.m12370a(iMo13126l, iMo13127m3);
                        }
                        bVar.mo12285a(c4981m);
                    } else if (iM12294a != 0) {
                        throw C4973e.m12229b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                    }
                    return true;
                case 5:
                    if (iMo13127m == 0) {
                        throw C4973e.m12229b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
                    }
                    short sMo13121k3 = (bMo13121k2 & 8) != 0 ? (short) (this.f15912c.mo13121k() & 255) : (short) 0;
                    bVar.mo12284a(this.f15912c.mo13127m() & Integer.MAX_VALUE, m12295a(m12293a(iM12294a - 4, bMo13121k2, sMo13121k3), sMo13121k3, bMo13121k2, iMo13127m));
                    return true;
                case 6:
                    if (iM12294a != 8) {
                        throw C4973e.m12229b("TYPE_PING length != 8: %s", Integer.valueOf(iM12294a));
                    }
                    if (iMo13127m != 0) {
                        throw C4973e.m12229b("TYPE_PING streamId != 0", new Object[0]);
                    }
                    bVar.mo12286a((bMo13121k2 & 1) != 0, this.f15912c.mo13127m(), this.f15912c.mo13127m());
                    return true;
                case 7:
                    if (iM12294a < 8) {
                        throw C4973e.m12229b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(iM12294a));
                    }
                    if (iMo13127m != 0) {
                        throw C4973e.m12229b("TYPE_GOAWAY streamId != 0", new Object[0]);
                    }
                    int iMo13127m4 = this.f15912c.mo13127m();
                    int iMo13127m5 = this.f15912c.mo13127m();
                    int i2 = iM12294a - 8;
                    if (EnumC4970b.m12196a(iMo13127m5) == null) {
                        throw C4973e.m12229b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(iMo13127m5));
                    }
                    C5040f c5040fMo13102d = C5040f.f16591b;
                    if (i2 > 0) {
                        c5040fMo13102d = this.f15912c.mo13102d(i2);
                    }
                    bVar.mo12283a(iMo13127m4, c5040fMo13102d);
                    return true;
                case 8:
                    if (iM12294a != 4) {
                        throw C4973e.m12229b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(iM12294a));
                    }
                    long jMo13127m = ((long) this.f15912c.mo13127m()) & 2147483647L;
                    if (jMo13127m == 0) {
                        throw C4973e.m12229b("windowSizeIncrement was 0", Long.valueOf(jMo13127m));
                    }
                    bVar.mo12281a(iMo13127m, jMo13127m);
                    return true;
                default:
                    this.f15912c.mo13117i(iM12294a);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m12298a(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            throw C4973e.m12229b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        }
        boolean z = (b2 & 1) != 0;
        short sMo13121k = (b2 & 8) != 0 ? (short) (this.f15912c.mo13121k() & 255) : (short) 0;
        if ((b2 & 32) != 0) {
            m12296a();
            i -= 5;
        }
        bVar.mo12288a(z, i2, m12295a(m12293a(i, b2, sMo13121k), sMo13121k, b2, i2));
    }

    /* JADX INFO: renamed from: a */
    private List<C4971c> m12295a(int i, short s, byte b2, int i2) throws IOException {
        a aVar = this.f15913d;
        aVar.f15918d = i;
        aVar.f15915a = i;
        aVar.f15919e = s;
        aVar.f15916b = b2;
        aVar.f15917c = i2;
        this.f15911b.m12216a();
        return this.f15911b.m12217b();
    }

    /* JADX INFO: renamed from: b */
    private void m12300b(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            throw C4973e.m12229b("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
        }
        boolean z = (b2 & 1) != 0;
        if ((b2 & 32) != 0) {
            throw C4973e.m12229b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        short sMo13121k = (b2 & 8) != 0 ? (short) (this.f15912c.mo13121k() & 255) : (short) 0;
        bVar.mo12287a(z, i2, this.f15912c, m12293a(i, b2, sMo13121k));
        this.f15912c.mo13117i(sMo13121k);
    }

    /* JADX INFO: renamed from: a */
    private void m12297a(int i, int i2) throws IOException {
        if (i != 5) {
            throw C4973e.m12229b("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw C4973e.m12229b("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
        m12296a();
    }

    /* JADX INFO: renamed from: a */
    private void m12296a() {
        this.f15912c.mo13127m();
        this.f15912c.mo13121k();
    }

    /* JADX INFO: renamed from: a */
    private void m12299a(b bVar, int i, int i2) throws IOException {
        if (i != 4) {
            throw C4973e.m12229b("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw C4973e.m12229b("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
        int iMo13127m = this.f15912c.mo13127m();
        EnumC4970b enumC4970bM12196a = EnumC4970b.m12196a(iMo13127m);
        if (enumC4970bM12196a == null) {
            throw C4973e.m12229b("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(iMo13127m));
        }
        bVar.mo12282a(i2, enumC4970bM12196a);
    }

    /* JADX INFO: renamed from: c */
    private void m12302c(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 != 0) {
            throw C4973e.m12229b("TYPE_SETTINGS streamId != 0", new Object[0]);
        }
        if ((b2 & 1) != 0) {
            if (i != 0) {
                throw C4973e.m12229b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            }
            return;
        }
        if (i % 6 != 0) {
            throw C4973e.m12229b("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
        }
        C4981m c4981m = new C4981m();
        for (int i3 = 0; i3 < i; i3 += 6) {
            int iMo13126l = this.f15912c.mo13126l() & 65535;
            int iMo13127m = this.f15912c.mo13127m();
            if (iMo13126l == 2) {
                if (iMo13127m != 0 && iMo13127m != 1) {
                    throw C4973e.m12229b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                }
            } else if (iMo13126l == 3) {
                iMo13126l = 4;
            } else if (iMo13126l != 4) {
                if (iMo13126l == 5 && (iMo13127m < 16384 || iMo13127m > 16777215)) {
                    throw C4973e.m12229b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(iMo13127m));
                }
            } else {
                if (iMo13127m < 0) {
                    throw C4973e.m12229b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                }
                iMo13126l = 7;
            }
            c4981m.m12370a(iMo13126l, iMo13127m);
        }
        bVar.mo12285a(c4981m);
    }

    /* JADX INFO: renamed from: d */
    private void m12304d(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            throw C4973e.m12229b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        }
        short sMo13121k = (b2 & 8) != 0 ? (short) (this.f15912c.mo13121k() & 255) : (short) 0;
        bVar.mo12284a(this.f15912c.mo13127m() & Integer.MAX_VALUE, m12295a(m12293a(i - 4, b2, sMo13121k), sMo13121k, b2, i2));
    }

    /* JADX INFO: renamed from: e */
    private void m12305e(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 8) {
            throw C4973e.m12229b("TYPE_PING length != 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw C4973e.m12229b("TYPE_PING streamId != 0", new Object[0]);
        }
        bVar.mo12286a((b2 & 1) != 0, this.f15912c.mo13127m(), this.f15912c.mo13127m());
    }

    /* JADX INFO: renamed from: b */
    private void m12301b(b bVar, int i, int i2) throws IOException {
        if (i < 8) {
            throw C4973e.m12229b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw C4973e.m12229b("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
        int iMo13127m = this.f15912c.mo13127m();
        int iMo13127m2 = this.f15912c.mo13127m();
        int i3 = i - 8;
        if (EnumC4970b.m12196a(iMo13127m2) == null) {
            throw C4973e.m12229b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(iMo13127m2));
        }
        C5040f c5040fMo13102d = C5040f.f16591b;
        if (i3 > 0) {
            c5040fMo13102d = this.f15912c.mo13102d(i3);
        }
        bVar.mo12283a(iMo13127m, c5040fMo13102d);
    }

    /* JADX INFO: renamed from: c */
    private void m12303c(b bVar, int i, int i2) throws IOException {
        if (i != 4) {
            throw C4973e.m12229b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
        }
        long jMo13127m = ((long) this.f15912c.mo13127m()) & 2147483647L;
        if (jMo13127m == 0) {
            throw C4973e.m12229b("windowSizeIncrement was 0", Long.valueOf(jMo13127m));
        }
        bVar.mo12281a(i2, jMo13127m);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f15912c.close();
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.h$a */
    public static final class a implements InterfaceC5057w {

        /* JADX INFO: renamed from: a */
        int f15915a;

        /* JADX INFO: renamed from: b */
        byte f15916b;

        /* JADX INFO: renamed from: c */
        int f15917c;

        /* JADX INFO: renamed from: d */
        int f15918d;

        /* JADX INFO: renamed from: e */
        short f15919e;

        /* JADX INFO: renamed from: f */
        private final InterfaceC5039e f15920f;

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        public a(InterfaceC5039e interfaceC5039e) {
            this.f15920f = interfaceC5039e;
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
        /* JADX INFO: renamed from: a_ */
        public final long mo11903a_(C5037c c5037c, long j) throws IOException {
            int i;
            int iMo13127m;
            do {
                int i2 = this.f15918d;
                if (i2 == 0) {
                    this.f15920f.mo13117i(this.f15919e);
                    this.f15919e = (short) 0;
                    if ((this.f15916b & 4) != 0) {
                        return -1L;
                    }
                    i = this.f15917c;
                    int iM12294a = C4976h.m12294a(this.f15920f);
                    this.f15918d = iM12294a;
                    this.f15915a = iM12294a;
                    byte bMo13121k = (byte) (this.f15920f.mo13121k() & 255);
                    this.f15916b = (byte) (this.f15920f.mo13121k() & 255);
                    Logger logger = C4976h.f15910a;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(C4973e.m12228a(true, this.f15917c, this.f15915a, bMo13121k, this.f15916b));
                    }
                    iMo13127m = this.f15920f.mo13127m() & Integer.MAX_VALUE;
                    this.f15917c = iMo13127m;
                    if (bMo13121k != 9) {
                        throw C4973e.m12229b("%s != TYPE_CONTINUATION", Byte.valueOf(bMo13121k));
                    }
                } else {
                    long jMo11903a_ = this.f15920f.mo11903a_(c5037c, Math.min(j, i2));
                    if (jMo11903a_ == -1) {
                        return -1L;
                    }
                    this.f15918d = (int) (((long) this.f15918d) - jMo11903a_);
                    return jMo11903a_;
                }
            } while (iMo13127m == i);
            throw C4973e.m12229b("TYPE_CONTINUATION streamId changed", new Object[0]);
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
        /* JADX INFO: renamed from: a */
        public final C5058x mo11902a() {
            return this.f15920f.mo11902a();
        }

        /* JADX INFO: renamed from: b */
        private void m12308b() throws IOException {
            int i = this.f15917c;
            int iM12294a = C4976h.m12294a(this.f15920f);
            this.f15918d = iM12294a;
            this.f15915a = iM12294a;
            byte bMo13121k = (byte) (this.f15920f.mo13121k() & 255);
            this.f15916b = (byte) (this.f15920f.mo13121k() & 255);
            Logger logger = C4976h.f15910a;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(C4973e.m12228a(true, this.f15917c, this.f15915a, bMo13121k, this.f15916b));
            }
            int iMo13127m = this.f15920f.mo13127m() & Integer.MAX_VALUE;
            this.f15917c = iMo13127m;
            if (bMo13121k != 9) {
                throw C4973e.m12229b("%s != TYPE_CONTINUATION", Byte.valueOf(bMo13121k));
            }
            if (iMo13127m != i) {
                throw C4973e.m12229b("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m12294a(InterfaceC5039e interfaceC5039e) {
        return (interfaceC5039e.mo13121k() & 255) | ((interfaceC5039e.mo13121k() & 255) << 16) | ((interfaceC5039e.mo13121k() & 255) << 8);
    }

    /* JADX INFO: renamed from: a */
    private static int m12293a(int i, byte b2, short s) throws IOException {
        if ((b2 & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        throw C4973e.m12229b("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
    }
}
