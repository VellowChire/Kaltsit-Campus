package com.anythink.core.common.p164n.p166b.p167a.p172e;

import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p172e.C4972d;
import com.anythink.core.common.p164n.p179c.C5037c;
import com.anythink.core.common.p164n.p179c.InterfaceC5038d;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.j */
/* JADX INFO: loaded from: classes2.dex */
final class C4978j implements Closeable {

    /* JADX INFO: renamed from: b */
    private static final Logger f15950b = Logger.getLogger(C4973e.class.getName());

    /* JADX INFO: renamed from: a */
    final C4972d.b f15951a;

    /* JADX INFO: renamed from: c */
    private final InterfaceC5038d f15952c;

    /* JADX INFO: renamed from: d */
    private final boolean f15953d;

    /* JADX INFO: renamed from: e */
    private final C5037c f15954e;

    /* JADX INFO: renamed from: f */
    private int f15955f;

    /* JADX INFO: renamed from: g */
    private boolean f15956g;

    public C4978j(InterfaceC5038d interfaceC5038d, boolean z) {
        this.f15952c = interfaceC5038d;
        this.f15953d = z;
        C5037c c5037c = new C5037c();
        this.f15954e = c5037c;
        this.f15951a = new C4972d.b(c5037c);
        this.f15955f = 16384;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m12346a() {
        try {
            if (this.f15956g) {
                throw new IOException("closed");
            }
            if (this.f15953d) {
                Logger logger = f15950b;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(C4955c.m12074a(">> CONNECTION %s", C4973e.f15795a.mo13196g()));
                }
                this.f15952c.mo13101d(C4973e.f15795a.mo13200k());
                this.f15952c.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m12351a(C4981m c4981m) {
        try {
            if (this.f15956g) {
                throw new IOException("closed");
            }
            this.f15955f = c4981m.m12377c(this.f15955f);
            if (c4981m.m12376c() != -1) {
                this.f15951a.m12224a(c4981m.m12376c());
            }
            m12343a(0, 0, (byte) 4, (byte) 1);
            this.f15952c.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m12347a(int i, int i2, List<C4971c> list) {
        if (this.f15956g) {
            throw new IOException("closed");
        }
        this.f15951a.m12225a(list);
        long jM13080b = this.f15954e.m13080b();
        int iMin = (int) Math.min(this.f15955f - 4, jM13080b);
        long j = iMin;
        m12343a(i, iMin + 4, (byte) 5, jM13080b == j ? (byte) 4 : (byte) 0);
        this.f15952c.mo13115i(i2 & Integer.MAX_VALUE);
        this.f15952c.mo11955a(this.f15954e, j);
        if (jM13080b > j) {
            m12345b(i, jM13080b - j);
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m12355b() {
        if (this.f15956g) {
            throw new IOException("closed");
        }
        this.f15952c.flush();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m12349a(int i, EnumC4970b enumC4970b) {
        if (this.f15956g) {
            throw new IOException("closed");
        }
        if (enumC4970b.f15754l == -1) {
            throw new IllegalArgumentException();
        }
        m12343a(i, 4, (byte) 3, (byte) 0);
        this.f15952c.mo13115i(enumC4970b.f15754l);
        this.f15952c.flush();
    }

    /* JADX INFO: renamed from: c */
    public final int m12357c() {
        return this.f15955f;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m12353a(boolean z, int i, C5037c c5037c, int i2) {
        if (this.f15956g) {
            throw new IOException("closed");
        }
        m12343a(i, i2, (byte) 0, z ? (byte) 1 : (byte) 0);
        if (i2 > 0) {
            this.f15952c.mo11955a(c5037c, i2);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m12342a(int i, byte b, C5037c c5037c, int i2) {
        m12343a(i, i2, (byte) 0, b);
        if (i2 > 0) {
            this.f15952c.mo11955a(c5037c, i2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m12356b(C4981m c4981m) {
        try {
            if (this.f15956g) {
                throw new IOException("closed");
            }
            int i = 0;
            m12343a(0, c4981m.m12374b() * 6, (byte) 4, (byte) 0);
            while (i < 10) {
                if (c4981m.m12373a(i)) {
                    this.f15952c.mo13123k(i == 4 ? 3 : i == 7 ? 4 : i);
                    this.f15952c.mo13115i(c4981m.m12375b(i));
                }
                i++;
            }
            this.f15952c.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m12352a(boolean z, int i, int i2) {
        if (this.f15956g) {
            throw new IOException("closed");
        }
        m12343a(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
        this.f15952c.mo13115i(i);
        this.f15952c.mo13115i(i2);
        this.f15952c.flush();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m12350a(int i, EnumC4970b enumC4970b, byte[] bArr) {
        try {
            if (this.f15956g) {
                throw new IOException("closed");
            }
            if (enumC4970b.f15754l == -1) {
                throw C4973e.m12226a("errorCode.httpCode == -1", new Object[0]);
            }
            m12343a(0, bArr.length + 8, (byte) 7, (byte) 0);
            this.f15952c.mo13115i(i);
            this.f15952c.mo13115i(enumC4970b.f15754l);
            if (bArr.length > 0) {
                this.f15952c.mo13101d(bArr);
            }
            this.f15952c.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m12348a(int i, long j) {
        if (this.f15956g) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw C4973e.m12226a("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
        }
        m12343a(i, 4, (byte) 8, (byte) 0);
        this.f15952c.mo13115i((int) j);
        this.f15952c.flush();
    }

    /* JADX INFO: renamed from: a */
    private void m12343a(int i, int i2, byte b, byte b2) {
        Logger logger = f15950b;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(C4973e.m12228a(false, i, i2, b, b2));
        }
        int i3 = this.f15955f;
        if (i2 > i3) {
            throw C4973e.m12226a("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            throw C4973e.m12226a("reserved bit set: %s", Integer.valueOf(i));
        }
        m12344a(this.f15952c, i2);
        this.f15952c.mo13125l(b & 255);
        this.f15952c.mo13125l(b2 & 255);
        this.f15952c.mo13115i(i & Integer.MAX_VALUE);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f15956g = true;
        this.f15952c.close();
    }

    /* JADX INFO: renamed from: a */
    private static void m12344a(InterfaceC5038d interfaceC5038d, int i) {
        interfaceC5038d.mo13125l((i >>> 16) & 255);
        interfaceC5038d.mo13125l((i >>> 8) & 255);
        interfaceC5038d.mo13125l(i & 255);
    }

    /* JADX INFO: renamed from: b */
    private void m12345b(int i, long j) {
        while (j > 0) {
            int iMin = (int) Math.min(this.f15955f, j);
            long j2 = iMin;
            j -= j2;
            m12343a(i, iMin, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.f15952c.mo11955a(this.f15954e, j2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m12354a(boolean z, int i, List<C4971c> list) {
        if (this.f15956g) {
            throw new IOException("closed");
        }
        this.f15951a.m12225a(list);
        long jM13080b = this.f15954e.m13080b();
        int iMin = (int) Math.min(this.f15955f, jM13080b);
        long j = iMin;
        byte b = jM13080b == j ? (byte) 4 : (byte) 0;
        if (z) {
            b = (byte) (b | 1);
        }
        m12343a(i, iMin, (byte) 1, b);
        this.f15952c.mo11955a(this.f15954e, j);
        if (jM13080b > j) {
            m12345b(i, jM13080b - j);
        }
    }
}
