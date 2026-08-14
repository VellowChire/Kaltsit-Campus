package com.byazt.nmd;

import com.byazt.nmd.C9169dt;
import com.byazt.p492kw.C8746t;
import com.byazt.p492kw.InterfaceC8734dt;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.byazt.nmd.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, 88})
public final class C9170fo implements Closeable {

    /* JADX INFO: renamed from: a */
    public static final Logger f40694a = Logger.getLogger(C9173i.class.getName());

    /* JADX INFO: renamed from: dt */
    public final boolean f40695dt;

    /* JADX INFO: renamed from: i */
    public final C8746t f40696i;

    /* JADX INFO: renamed from: mj */
    public boolean f40697mj;

    /* JADX INFO: renamed from: t */
    public final InterfaceC8734dt f40698t;

    /* JADX INFO: renamed from: vf */
    public final C9169dt.a f40699vf;

    /* JADX INFO: renamed from: w */
    public int f40700w;

    public C9170fo(InterfaceC8734dt interfaceC8734dt, boolean z) {
        this.f40698t = interfaceC8734dt;
        this.f40695dt = z;
        C8746t c8746t = new C8746t();
        this.f40696i = c8746t;
        this.f40699vf = new C9169dt.a(c8746t);
        this.f40700w = 16384;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m43127vf() throws IOException {
        try {
            if (this.f40697mj) {
                throw new IOException("closed");
            }
            if (this.f40695dt) {
                Logger logger = f40694a;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(C9649t.m46150vf(">> CONNECTION %s", C9173i.f40732vf.mo40521i()));
                }
                this.f40698t.mo40538t(C9173i.f40732vf.mo40531y());
                this.f40698t.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m43134vf(C9172h c9172h) throws IOException {
        try {
            if (this.f40697mj) {
                throw new IOException("closed");
            }
            this.f40700w = c9172h.m43166dt(this.f40700w);
            if (c9172h.m43167t() != -1) {
                this.f40699vf.m43101vf(c9172h.m43167t());
            }
            m43129vf(0, 0, (byte) 4, (byte) 1);
            this.f40698t.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m43130vf(int i, int i2, List<C9178t> list) throws IOException {
        if (this.f40697mj) {
            throw new IOException("closed");
        }
        this.f40699vf.m43104vf(list);
        long jM40604a = this.f40696i.m40604a();
        int iMin = (int) Math.min(this.f40700w - 4, jM40604a);
        long j = iMin;
        m43129vf(i, iMin + 4, (byte) 5, jM40604a == j ? (byte) 4 : (byte) 0);
        this.f40698t.mo40536mj(i2 & Integer.MAX_VALUE);
        this.f40698t.mo26979a_(this.f40696i, j);
        if (jM40604a > j) {
            m43122a(i, jM40604a - j);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m43124a() throws IOException {
        if (this.f40697mj) {
            throw new IOException("closed");
        }
        this.f40698t.flush();
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m43136vf(boolean z, int i, int i2, List<C9178t> list) throws IOException {
        if (this.f40697mj) {
            throw new IOException("closed");
        }
        m43138vf(z, i, list);
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m43132vf(int i, EnumC9168a enumC9168a) throws IOException {
        if (this.f40697mj) {
            throw new IOException("closed");
        }
        if (enumC9168a.f40673mj == -1) {
            throw new IllegalArgumentException();
        }
        m43129vf(i, 4, (byte) 3, (byte) 0);
        this.f40698t.mo40536mj(enumC9168a.f40673mj);
        this.f40698t.flush();
    }

    /* JADX INFO: renamed from: t */
    public int m43126t() {
        return this.f40700w;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m43137vf(boolean z, int i, C8746t c8746t, int i2) throws IOException {
        if (this.f40697mj) {
            throw new IOException("closed");
        }
        m43128vf(i, z ? (byte) 1 : (byte) 0, c8746t, i2);
    }

    /* JADX INFO: renamed from: vf */
    public void m43128vf(int i, byte b, C8746t c8746t, int i2) throws IOException {
        m43129vf(i, i2, (byte) 0, b);
        if (i2 > 0) {
            this.f40698t.mo26979a_(c8746t, i2);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m43125a(C9172h c9172h) throws IOException {
        try {
            if (this.f40697mj) {
                throw new IOException("closed");
            }
            int i = 0;
            m43129vf(0, c9172h.m43163a() * 6, (byte) 4, (byte) 0);
            while (i < 10) {
                if (c9172h.m43172vf(i)) {
                    this.f40698t.mo40541y(i == 4 ? 3 : i == 7 ? 4 : i);
                    this.f40698t.mo40536mj(c9172h.m43164a(i));
                }
                i++;
            }
            this.f40698t.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m43135vf(boolean z, int i, int i2) throws IOException {
        if (this.f40697mj) {
            throw new IOException("closed");
        }
        m43129vf(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
        this.f40698t.mo40536mj(i);
        this.f40698t.mo40536mj(i2);
        this.f40698t.flush();
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m43133vf(int i, EnumC9168a enumC9168a, byte[] bArr) throws IOException {
        try {
            if (this.f40697mj) {
                throw new IOException("closed");
            }
            if (enumC9168a.f40673mj == -1) {
                throw C9173i.m43174vf("errorCode.httpCode == -1", new Object[0]);
            }
            m43129vf(0, bArr.length + 8, (byte) 7, (byte) 0);
            this.f40698t.mo40536mj(i);
            this.f40698t.mo40536mj(enumC9168a.f40673mj);
            if (bArr.length > 0) {
                this.f40698t.mo40538t(bArr);
            }
            this.f40698t.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m43131vf(int i, long j) throws IOException {
        if (this.f40697mj) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw C9173i.m43174vf("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
        }
        m43129vf(i, 4, (byte) 8, (byte) 0);
        this.f40698t.mo40536mj((int) j);
        this.f40698t.flush();
    }

    /* JADX INFO: renamed from: vf */
    public void m43129vf(int i, int i2, byte b, byte b2) throws IOException {
        Logger logger = f40694a;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(C9173i.m43176vf(false, i, i2, b, b2));
        }
        int i3 = this.f40700w;
        if (i2 > i3) {
            throw C9173i.m43174vf("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            throw C9173i.m43174vf("reserved bit set: %s", Integer.valueOf(i));
        }
        m43123vf(this.f40698t, i2);
        this.f40698t.mo40534g(b & 255);
        this.f40698t.mo40534g(b2 & 255);
        this.f40698t.mo40536mj(i & Integer.MAX_VALUE);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f40697mj = true;
        this.f40698t.close();
    }

    /* JADX INFO: renamed from: vf */
    private static void m43123vf(InterfaceC8734dt interfaceC8734dt, int i) throws IOException {
        interfaceC8734dt.mo40534g((i >>> 16) & 255);
        interfaceC8734dt.mo40534g((i >>> 8) & 255);
        interfaceC8734dt.mo40534g(i & 255);
    }

    /* JADX INFO: renamed from: a */
    private void m43122a(int i, long j) throws IOException {
        while (j > 0) {
            int iMin = (int) Math.min(this.f40700w, j);
            long j2 = iMin;
            j -= j2;
            m43129vf(i, iMin, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.f40698t.mo26979a_(this.f40696i, j2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43138vf(boolean z, int i, List<C9178t> list) throws IOException {
        if (this.f40697mj) {
            throw new IOException("closed");
        }
        this.f40699vf.m43104vf(list);
        long jM40604a = this.f40696i.m40604a();
        int iMin = (int) Math.min(this.f40700w, jM40604a);
        long j = iMin;
        byte b = jM40604a == j ? (byte) 4 : (byte) 0;
        if (z) {
            b = (byte) (b | 1);
        }
        m43129vf(i, iMin, (byte) 1, b);
        this.f40698t.mo26979a_(this.f40696i, j);
        if (jM40604a > j) {
            m43122a(i, jM40604a - j);
        }
    }
}
