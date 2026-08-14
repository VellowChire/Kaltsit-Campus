package com.byazt.p532mx;

import android.os.SystemClock;
import com.byazt.p340e.C7596dt;
import com.byazt.p340e.C7603l;
import com.byazt.p340e.C7611z;
import com.byazt.p356et.C7702vf;
import com.byazt.p356et.C7703w;
import com.byazt.p384gb.InterfaceC7959w;
import com.byazt.p425hx.C8187vf;
import com.byazt.p428i.InterfaceC8201g;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p513m.C8883i;
import com.byazt.p513m.C8885t;
import com.byazt.p513m.C8887w;
import com.byazt.p645s.C9876a;
import com.byazt.p645s.C9878i;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p692u.BinderC10191i;
import com.byazt.p712v.C10300vf;
import com.byazt.p734w.C10395vf;
import com.byazt.p782y.C10873vf;
import com.byazt.p784yb.C10877t;
import com.byazt.p784yb.C10878vf;
import com.byazt.p784yb.InterfaceC10876a;
import com.byazt.p803z.C11042i;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.mx.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 69, 73})
public class C9010i {

    /* JADX INFO: renamed from: a */
    public static String f40029a = "ResponseHandler";

    /* JADX INFO: renamed from: c */
    public final C8187vf f40030c;

    /* JADX INFO: renamed from: cp */
    public final boolean f40031cp;

    /* JADX INFO: renamed from: cz */
    public volatile long f40032cz;

    /* JADX INFO: renamed from: dt */
    public final String f40033dt;

    /* JADX INFO: renamed from: e */
    public final long f40034e;

    /* JADX INFO: renamed from: fo */
    public C9878i f40035fo;

    /* JADX INFO: renamed from: g */
    public InterfaceC9003c f40036g;

    /* JADX INFO: renamed from: gn */
    public long f40037gn;

    /* JADX INFO: renamed from: h */
    public final InterfaceC7959w f40038h;

    /* JADX INFO: renamed from: i */
    public final C9876a f40039i;

    /* JADX INFO: renamed from: jq */
    public volatile long f40040jq;

    /* JADX INFO: renamed from: ju */
    public volatile boolean f40041ju;

    /* JADX INFO: renamed from: l */
    public volatile boolean f40042l;

    /* JADX INFO: renamed from: lg */
    public long f40043lg;

    /* JADX INFO: renamed from: mg */
    public long f40044mg;

    /* JADX INFO: renamed from: mj */
    public InterfaceC9007fo f40045mj;

    /* JADX INFO: renamed from: ot */
    public final C10300vf f40047ot;

    /* JADX INFO: renamed from: p */
    public final long f40048p;

    /* JADX INFO: renamed from: pw */
    public final boolean f40049pw;

    /* JADX INFO: renamed from: qa */
    public long f40050qa;

    /* JADX INFO: renamed from: t */
    public final DownloadInfo f40052t;

    /* JADX INFO: renamed from: td */
    public long f40053td;

    /* JADX INFO: renamed from: tn */
    public final boolean f40054tn;

    /* JADX INFO: renamed from: w */
    public final InterfaceC8201g f40056w;

    /* JADX INFO: renamed from: ww */
    public boolean f40057ww;

    /* JADX INFO: renamed from: y */
    public C7611z f40058y;

    /* JADX INFO: renamed from: yz */
    public long f40059yz;

    /* JADX INFO: renamed from: z */
    public BaseException f40060z;

    /* JADX INFO: renamed from: vf */
    public boolean f40055vf = false;

    /* JADX INFO: renamed from: n */
    public volatile long f40046n = 0;

    /* JADX INFO: renamed from: r */
    public volatile long f40051r = 0;

    /* JADX INFO: renamed from: a */
    private boolean m42179a(long j, long j2) {
        return j > 65536 && j2 > 500;
    }

    public C9010i(DownloadInfo downloadInfo, String str, InterfaceC8201g interfaceC8201g, C9876a c9876a, InterfaceC7959w interfaceC7959w) {
        this.f40052t = downloadInfo;
        this.f40033dt = str;
        InterfaceC9007fo interfaceC9007foM42251pw = C9018t.m42251pw();
        this.f40045mj = interfaceC9007foM42251pw;
        if (interfaceC9007foM42251pw instanceof C7596dt) {
            C7596dt c7596dt = (C7596dt) interfaceC9007foM42251pw;
            this.f40058y = c7596dt.m32708vf();
            this.f40036g = c7596dt.m32720w();
        }
        this.f40056w = interfaceC8201g;
        this.f40039i = c9876a;
        this.f40038h = interfaceC7959w;
        long jM47576h = c9876a.m47576h();
        this.f40043lg = jM47576h;
        this.f40050qa = jM47576h;
        if (c9876a.m47573dt()) {
            this.f40040jq = c9876a.m47572cz();
        } else {
            this.f40040jq = c9876a.m47584t(false);
        }
        this.f40032cz = c9876a.m47583qa();
        this.f40047ot = C10300vf.m50370vf();
        C8187vf c8187vfM37102vf = C8187vf.m37102vf(downloadInfo.getId());
        this.f40030c = c8187vfM37102vf;
        boolean z = c8187vfM37102vf.m37116vf("sync_strategy", 0) == 1;
        this.f40031cp = z;
        if (z) {
            long jM37116vf = c8187vfM37102vf.m37116vf("sync_interval_ms_fg", 5000);
            long jM37116vf2 = c8187vfM37102vf.m37116vf("sync_interval_ms_bg", 1000);
            this.f40048p = Math.max(jM37116vf, 500L);
            this.f40034e = Math.max(jM37116vf2, 500L);
        } else {
            this.f40048p = 0L;
            this.f40034e = 0L;
        }
        this.f40049pw = c8187vfM37102vf.m37110a("monitor_rw") == 1;
        this.f40054tn = C7702vf.m33461vf(65536);
    }

    /* JADX INFO: renamed from: vf */
    public long m42191vf() {
        return this.f40043lg;
    }

    /* JADX INFO: renamed from: w */
    private boolean m42185w() {
        return this.f40042l || this.f40041ju;
    }

    /* JADX INFO: renamed from: a */
    public void m42187a() {
        if (this.f40042l) {
            return;
        }
        this.f40042l = true;
        m42180mj();
    }

    /* JADX INFO: renamed from: t */
    public void m42190t() {
        if (this.f40041ju) {
            return;
        }
        synchronized (this.f40038h) {
            this.f40041ju = true;
        }
        m42180mj();
    }

    /* JADX INFO: renamed from: mj */
    private void m42180mj() {
        ExecutorService executorServiceM42239l;
        if (this.f40056w == null || (executorServiceM42239l = C9018t.m42239l()) == null) {
            return;
        }
        executorServiceM42239l.execute(new Runnable() { // from class: com.byazt.mx.i.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C9010i.this.f40056w.mo32903dt();
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m42193vf(long j, long j2, long j3) {
        this.f40043lg = j;
        this.f40050qa = j;
        this.f40032cz = j2;
        this.f40040jq = j3;
    }

    /* JADX INFO: renamed from: vf */
    public void m42192vf(long j, long j2) {
        this.f40032cz = j;
        this.f40040jq = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0383 A[Catch: all -> 0x038d, TRY_ENTER, TryCatch #24 {all -> 0x038d, blocks: (B:178:0x02e8, B:209:0x0383, B:211:0x0389, B:215:0x0390, B:258:0x043f, B:259:0x0441, B:260:0x0442, B:262:0x045b, B:292:0x04b2, B:294:0x04b8, B:295:0x04bb, B:296:0x04bd), top: B:359:0x0028, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03e2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03e3  */
    /* JADX INFO: renamed from: dt */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m42188dt() throws BaseException {
        InterfaceC10876a interfaceC10876aM42182vf;
        long j;
        long j2;
        boolean z;
        JSONObject jSONObject;
        long j3;
        long j4;
        long j5;
        boolean z2;
        long j6;
        long j7;
        BaseException baseException;
        boolean z3;
        boolean z4;
        InterfaceC8201g interfaceC8201g;
        String str;
        DownloadInfo downloadInfo;
        C8187vf c8187vf;
        int i;
        InputStream inputStreamMo32906vf;
        long j8;
        long j9;
        long jCurrentTimeMillis;
        long jNanoTime;
        long j10;
        int i2 = 1;
        char c = 0;
        if (m42185w() || this.f40039i == null) {
            return;
        }
        long jM33520vf = C7703w.m33520vf(this.f40056w);
        if (jM33520vf == 0) {
            throw new C8887w(1004, "the content-length is 0");
        }
        long jM47580l = this.f40039i.m47580l();
        long jNanoTime2 = System.nanoTime();
        boolean z5 = this.f40049pw;
        try {
            try {
                try {
                    DownloadInfo downloadInfo2 = this.f40052t;
                    i = -1;
                    C9878i c9878iM33522vf = C7703w.m33522vf(downloadInfo2, downloadInfo2.getTempPath(), this.f40052t.getTempName(), this.f40030c.m37116vf("flush_buffer_size_byte", -1));
                    this.f40035fo = c9878iM33522vf;
                    try {
                        c9878iM33522vf.m47633vf(this.f40043lg);
                        inputStreamMo32906vf = this.f40056w.mo32906vf();
                    } catch (IOException e) {
                        throw new BaseException(1054, e);
                    }
                } catch (Throwable th) {
                    InterfaceC8201g interfaceC8201g2 = this.f40056w;
                    if (interfaceC8201g2 != null) {
                        interfaceC8201g2.mo32903dt();
                    }
                    if (interfaceC10876aM42182vf != null) {
                        interfaceC10876aM42182vf.mo53059a();
                    }
                    try {
                        if (this.f40054tn) {
                            synchronized (this.f40038h) {
                                try {
                                    if (!this.f40041ju) {
                                        m42183vf(this.f40058y);
                                        if (this.f40035fo != null) {
                                            m42186y();
                                        }
                                    }
                                } finally {
                                }
                            }
                        } else {
                            m42183vf(this.f40058y);
                            if (this.f40035fo != null) {
                                m42186y();
                            }
                        }
                        C7703w.m33547vf(this.f40035fo);
                        this.f40037gn = System.nanoTime() - jNanoTime2;
                        C10873vf.m53037vf(this.f40030c, this.f40052t, this.f40033dt, this.f40056w, this.f40042l, this.f40041ju, this.f40060z, this.f40043lg - this.f40050qa, this.f40037gn, z, this.f40053td, this.f40059yz, this.f40044mg, null);
                        throw th;
                    } finally {
                        C7703w.m33547vf(this.f40035fo);
                    }
                }
            } catch (BaseException e2) {
                e = e2;
                z = z5;
            } catch (Throwable th2) {
                th = th2;
                j = jM33520vf;
                j2 = jM47580l;
                z = z5;
                interfaceC10876aM42182vf = null;
                C8763vf.m40736dt(f40029a, "handleResponse: e = ".concat(String.valueOf(th)));
                if (m42185w()) {
                }
            }
        } catch (BaseException e3) {
            e = e3;
        } catch (Throwable th3) {
            th = th3;
            interfaceC10876aM42182vf = null;
            C8763vf.m40736dt(f40029a, "handleResponse: e = ".concat(String.valueOf(th)));
            if (m42185w()) {
            }
        }
        if (inputStreamMo32906vf == null) {
            throw new BaseException(1042, new IOException("inputStream is null"));
        }
        this.f40052t.updateRealStartDownloadTime();
        interfaceC10876aM42182vf = m42182vf(inputStreamMo32906vf);
        try {
            this.f40052t.setIsRwConcurrent(this.f40057ww);
            this.f40055vf = this.f40052t.getOpenLimitSpeed();
            long j11 = C11042i.f50591dt;
            j8 = C11042i.f50593i;
            j9 = j11 / (1000 / j8);
            jCurrentTimeMillis = System.currentTimeMillis();
            jNanoTime = 0;
            j10 = 0;
        } catch (BaseException e4) {
            e = e4;
            z = z5;
        } catch (Throwable th4) {
            th = th4;
            j = jM33520vf;
            j2 = jM47580l;
            z = z5;
        }
        while (!m42185w()) {
            boolean z6 = z5;
            if (z6) {
                try {
                    try {
                        jNanoTime = System.nanoTime();
                    } catch (BaseException e5) {
                        e = e5;
                        z = z6;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    j = jM33520vf;
                    j2 = jM47580l;
                    z = z6;
                    C8763vf.m40736dt(f40029a, "handleResponse: e = ".concat(String.valueOf(th)));
                    if (m42185w()) {
                    }
                }
            }
            C10395vf c10395vfMo53060vf = interfaceC10876aM42182vf.mo53060vf();
            if (z6) {
                this.f40053td += System.nanoTime() - jNanoTime;
            }
            int i3 = c10395vfMo53060vf.f47223t;
            if (i3 != i) {
                if (this.f40052t.isIgnoreDataVerify()) {
                    j = jM33520vf;
                    j2 = jM47580l;
                    z = z6;
                } else {
                    j2 = jM47580l;
                    try {
                        j = jM33520vf;
                        try {
                            z = z6;
                        } catch (Throwable th6) {
                            th = th6;
                            z = z6;
                            C8763vf.m40736dt(f40029a, "handleResponse: e = ".concat(String.valueOf(th)));
                            if (m42185w()) {
                                InterfaceC8201g interfaceC8201g3 = this.f40056w;
                                if (interfaceC8201g3 != null) {
                                    interfaceC8201g3.mo32903dt();
                                }
                                if (interfaceC10876aM42182vf != null) {
                                    interfaceC10876aM42182vf.mo53059a();
                                }
                                try {
                                    if (this.f40054tn) {
                                        synchronized (this.f40038h) {
                                            try {
                                                if (!this.f40041ju) {
                                                    m42183vf(this.f40058y);
                                                    if (this.f40035fo != null) {
                                                        m42186y();
                                                    }
                                                }
                                            } finally {
                                            }
                                        }
                                    } else {
                                        m42183vf(this.f40058y);
                                        if (this.f40035fo != null) {
                                            m42186y();
                                        }
                                    }
                                    C7703w.m33547vf(this.f40035fo);
                                    this.f40037gn = System.nanoTime() - jNanoTime2;
                                    c8187vf = this.f40030c;
                                    downloadInfo = this.f40052t;
                                    str = this.f40033dt;
                                    interfaceC8201g = this.f40056w;
                                    z4 = this.f40042l;
                                    z3 = this.f40041ju;
                                    baseException = this.f40060z;
                                    j7 = this.f40043lg - this.f40050qa;
                                    j6 = this.f40037gn;
                                    j5 = this.f40053td;
                                    j4 = this.f40059yz;
                                    j3 = this.f40044mg;
                                    jSONObject = null;
                                    z2 = z;
                                    C10873vf.m53037vf(c8187vf, downloadInfo, str, interfaceC8201g, z4, z3, baseException, j7, j6, z2, j5, j4, j3, jSONObject);
                                } finally {
                                    C7703w.m33547vf(this.f40035fo);
                                }
                            }
                            if (C8763vf.m40744vf()) {
                                C8826qa.m41139vf(th);
                            }
                            try {
                                C7703w.m33544vf(th, "ResponseHandler");
                                InterfaceC8201g interfaceC8201g4 = this.f40056w;
                                if (interfaceC8201g4 != null) {
                                    interfaceC8201g4.mo32903dt();
                                }
                                if (interfaceC10876aM42182vf != null) {
                                    interfaceC10876aM42182vf.mo53059a();
                                }
                                try {
                                    if (this.f40054tn) {
                                        synchronized (this.f40038h) {
                                            try {
                                                if (!this.f40041ju) {
                                                    m42183vf(this.f40058y);
                                                    if (this.f40035fo != null) {
                                                        m42186y();
                                                    }
                                                }
                                            } finally {
                                            }
                                        }
                                    } else {
                                        m42183vf(this.f40058y);
                                        if (this.f40035fo != null) {
                                            m42186y();
                                        }
                                    }
                                    C7703w.m33547vf(this.f40035fo);
                                    this.f40037gn = System.nanoTime() - jNanoTime2;
                                    C10873vf.m53037vf(this.f40030c, this.f40052t, this.f40033dt, this.f40056w, this.f40042l, this.f40041ju, this.f40060z, this.f40043lg - this.f40050qa, this.f40037gn, z, this.f40053td, this.f40059yz, this.f40044mg, null);
                                    if (this.f40052t.isIgnoreDataVerify()) {
                                    }
                                } finally {
                                    C7703w.m33547vf(this.f40035fo);
                                }
                            } catch (BaseException e6) {
                                this.f40060z = e6;
                                throw e6;
                            }
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        j = jM33520vf;
                    }
                    try {
                        if (this.f40040jq > this.f40043lg - this.f40050qa && this.f40040jq < (this.f40043lg - this.f40050qa) + ((long) i3)) {
                            i3 = (int) (this.f40040jq - (this.f40043lg - this.f40050qa));
                        }
                    } catch (BaseException e7) {
                        e = e7;
                    } catch (Throwable th8) {
                        th = th8;
                        C8763vf.m40736dt(f40029a, "handleResponse: e = ".concat(String.valueOf(th)));
                        if (m42185w()) {
                        }
                    }
                }
                if (z) {
                    jNanoTime = System.nanoTime();
                }
                this.f40035fo.m47634vf(c10395vfMo53060vf.f47224vf, 0, i3);
                if (z) {
                    this.f40059yz += System.nanoTime() - jNanoTime;
                }
                interfaceC10876aM42182vf.mo53061vf(c10395vfMo53060vf);
                long j12 = i3;
                this.f40043lg += j12;
                j10 += j12;
                synchronized (this.f40038h) {
                    try {
                        if (!this.f40054tn || !this.f40041ju) {
                            boolean zMo35482a = this.f40038h.mo35482a(j12);
                            m42183vf(this.f40058y);
                            m42184vf(zMo35482a);
                        }
                    } finally {
                    }
                }
                if (!this.f40052t.isDownloadWithWifiValid()) {
                    throw new C8885t();
                }
                if (!this.f40052t.isPauseReserveWithWifiValid()) {
                    throw new C8883i();
                }
                if (this.f40052t.isIgnoreDataVerify() || this.f40040jq < 0 || this.f40040jq > this.f40043lg - this.f40050qa) {
                    if (this.f40055vf && j10 > j9) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (jCurrentTimeMillis2 < j8) {
                            try {
                                Thread.sleep(j8 - jCurrentTimeMillis2);
                            } catch (InterruptedException e8) {
                                C8826qa.m41139vf(e8);
                            }
                        }
                        jCurrentTimeMillis = System.currentTimeMillis();
                        j10 = 0;
                    }
                    z5 = z;
                    jM47580l = j2;
                    jM33520vf = j;
                    i2 = 1;
                    c = 0;
                    i = -1;
                }
            } else {
                j = jM33520vf;
                j2 = jM47580l;
                z = z6;
            }
            InterfaceC8201g interfaceC8201g5 = this.f40056w;
            if (interfaceC8201g5 != null) {
                interfaceC8201g5.mo32903dt();
            }
            interfaceC10876aM42182vf.mo53059a();
            try {
                if (this.f40054tn) {
                    synchronized (this.f40038h) {
                        try {
                            if (!this.f40041ju) {
                                m42183vf(this.f40058y);
                                if (this.f40035fo != null) {
                                    m42186y();
                                }
                            }
                        } finally {
                        }
                    }
                } else {
                    m42183vf(this.f40058y);
                    if (this.f40035fo != null) {
                        m42186y();
                    }
                }
                C7703w.m33547vf(this.f40035fo);
                this.f40037gn = System.nanoTime() - jNanoTime2;
                C10873vf.m53037vf(this.f40030c, this.f40052t, this.f40033dt, this.f40056w, this.f40042l, this.f40041ju, this.f40060z, this.f40043lg - this.f40050qa, this.f40037gn, z, this.f40053td, this.f40059yz, this.f40044mg, null);
                if (this.f40052t.isIgnoreDataVerify()) {
                    long j13 = this.f40043lg - this.f40050qa;
                    if (j13 >= 0 && this.f40040jq >= 0 && this.f40040jq != j13) {
                        throw new BaseException(1051, String.format("handle data length[%d] != content length[%d] downloadChunkContentLen[%d], range[%d, %d) , current offset[%d] , handle start from %d", Long.valueOf(j13), Long.valueOf(j), Long.valueOf(this.f40040jq), Long.valueOf(j2), Long.valueOf(this.f40032cz), Long.valueOf(this.f40043lg), Long.valueOf(this.f40050qa)));
                    }
                    return;
                }
                return;
            } finally {
                C7703w.m33547vf(this.f40035fo);
            }
        }
        InterfaceC8201g interfaceC8201g6 = this.f40056w;
        if (interfaceC8201g6 != null) {
            interfaceC8201g6.mo32903dt();
        }
        if (interfaceC10876aM42182vf != null) {
            interfaceC10876aM42182vf.mo53059a();
        }
        try {
            if (this.f40054tn) {
                synchronized (this.f40038h) {
                    try {
                        if (!this.f40041ju) {
                            m42183vf(this.f40058y);
                            if (this.f40035fo != null) {
                                m42186y();
                            }
                        }
                    } finally {
                    }
                }
            } else {
                m42183vf(this.f40058y);
                if (this.f40035fo != null) {
                    m42186y();
                }
            }
            Closeable[] closeableArr = new Closeable[i2];
            closeableArr[c] = this.f40035fo;
            C7703w.m33547vf(closeableArr);
            this.f40037gn = System.nanoTime() - jNanoTime2;
            c8187vf = this.f40030c;
            downloadInfo = this.f40052t;
            str = this.f40033dt;
            boolean z7 = z5;
            interfaceC8201g = this.f40056w;
            z4 = this.f40042l;
            z3 = this.f40041ju;
            baseException = this.f40060z;
            j7 = this.f40043lg - this.f40050qa;
            j6 = this.f40037gn;
            j5 = this.f40053td;
            j4 = this.f40059yz;
            j3 = this.f40044mg;
            jSONObject = null;
            z2 = z7;
            C10873vf.m53037vf(c8187vf, downloadInfo, str, interfaceC8201g, z4, z3, baseException, j7, j6, z2, j5, j4, j3, jSONObject);
        } finally {
            Closeable[] closeableArr2 = new Closeable[i2];
            closeableArr2[c] = this.f40035fo;
            C7703w.m33547vf(closeableArr2);
        }
        interfaceC10876aM42182vf = null;
        C8763vf.m40736dt(f40029a, "handleResponse: BaseException e = ".concat(String.valueOf(e)));
        if (!this.f40030c.m37119vf("ignore_base_ex_on_stop_status") || !m42185w()) {
            if (C8763vf.m40744vf()) {
                C8826qa.m41139vf(e);
            }
            this.f40060z = e;
            throw e;
        }
        InterfaceC8201g interfaceC8201g7 = this.f40056w;
        if (interfaceC8201g7 != null) {
            interfaceC8201g7.mo32903dt();
        }
        if (interfaceC10876aM42182vf != null) {
            interfaceC10876aM42182vf.mo53059a();
        }
        try {
            if (this.f40054tn) {
                synchronized (this.f40038h) {
                    try {
                        if (!this.f40041ju) {
                            m42183vf(this.f40058y);
                            if (this.f40035fo != null) {
                                m42186y();
                            }
                        }
                    } finally {
                    }
                }
            } else {
                m42183vf(this.f40058y);
                if (this.f40035fo != null) {
                    m42186y();
                }
            }
            C7703w.m33547vf(this.f40035fo);
            this.f40037gn = System.nanoTime() - jNanoTime2;
            c8187vf = this.f40030c;
            downloadInfo = this.f40052t;
            str = this.f40033dt;
            interfaceC8201g = this.f40056w;
            z4 = this.f40042l;
            z3 = this.f40041ju;
            baseException = this.f40060z;
            j7 = this.f40043lg - this.f40050qa;
            j6 = this.f40037gn;
            j5 = this.f40053td;
            j4 = this.f40059yz;
            j3 = this.f40044mg;
            jSONObject = null;
            z2 = z;
            C10873vf.m53037vf(c8187vf, downloadInfo, str, interfaceC8201g, z4, z3, baseException, j7, j6, z2, j5, j4, j3, jSONObject);
        } finally {
            C7703w.m33547vf(this.f40035fo);
        }
    }

    /* JADX INFO: renamed from: vf */
    private InterfaceC10876a m42182vf(InputStream inputStream) {
        int iM42227fj = C9018t.m42227fj();
        if (this.f40030c.m37116vf("rw_concurrent", 0) == 1 && this.f40052t.getChunkCount() == 1 && this.f40052t.getTotalBytes() > 20971520) {
            try {
                C10878vf c10878vf = new C10878vf(inputStream, iM42227fj, this.f40030c.m37116vf("rw_concurrent_max_buffer_count", 4));
                this.f40057ww = true;
                return c10878vf;
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        C10877t c10877t = new C10877t(inputStream, iM42227fj);
        this.f40057ww = false;
        return c10877t;
    }

    /* JADX INFO: renamed from: vf */
    private void m42184vf(boolean z) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = jUptimeMillis - this.f40051r;
        if (this.f40031cp) {
            if (j <= (this.f40047ot.m50375a() ? this.f40048p : this.f40034e)) {
                return;
            }
        } else {
            long j2 = this.f40043lg - this.f40046n;
            if (!z && !m42179a(j2, j)) {
                return;
            }
        }
        m42186y();
        this.f40051r = jUptimeMillis;
    }

    /* JADX INFO: renamed from: i */
    public long m42189i() {
        return this.f40046n;
    }

    /* JADX INFO: renamed from: y */
    private void m42186y() {
        long jNanoTime = this.f40049pw ? System.nanoTime() : 0L;
        try {
            this.f40035fo.m47632vf();
            this.f40052t.updateRealDownloadTime(true);
            boolean z = this.f40052t.getChunkCount() > 1;
            InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(C7703w.m33473a());
            if (z) {
                m42183vf(this.f40036g);
                if (interfaceC9012juM32839vf != null) {
                    interfaceC9012juM32839vf.mo32871t(this.f40052t);
                } else {
                    this.f40036g.mo32710vf(this.f40052t.getId(), this.f40052t.getCurBytes());
                }
            } else if (interfaceC9012juM32839vf != null) {
                interfaceC9012juM32839vf.mo32871t(this.f40052t);
            } else {
                this.f40036g.mo32710vf(this.f40039i.m47599z(), this.f40043lg);
            }
            this.f40046n = this.f40043lg;
        } catch (Exception unused) {
        }
        if (this.f40049pw) {
            this.f40044mg += System.nanoTime() - jNanoTime;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m42183vf(InterfaceC9007fo interfaceC9007fo) {
        InterfaceC9012ju interfaceC9012juM32839vf;
        C9876a c9876aM47577i;
        C9876a c9876a;
        if (interfaceC9007fo == null) {
            return;
        }
        boolean z = interfaceC9007fo instanceof BinderC10191i;
        if (z) {
            interfaceC9012juM32839vf = C7603l.m32839vf(C7703w.m33473a());
            if (interfaceC9012juM32839vf == null) {
                return;
            }
        } else {
            interfaceC9012juM32839vf = null;
        }
        InterfaceC9012ju interfaceC9012ju = interfaceC9012juM32839vf;
        if (this.f40039i.m47573dt()) {
            c9876aM47577i = this.f40039i.m47577i();
        } else {
            c9876aM47577i = this.f40039i;
        }
        C9876a c9876a2 = c9876aM47577i;
        if (c9876a2 != null) {
            c9876a2.m47570a(this.f40043lg);
            if (z && interfaceC9012ju != null) {
                interfaceC9012ju.mo32879vf(c9876a2.m47599z(), c9876a2.m47587tn(), c9876a2.m47568a(), this.f40043lg);
                c9876a = c9876a2;
            } else {
                c9876a = c9876a2;
                interfaceC9007fo.mo32714vf(c9876a2.m47599z(), c9876a2.m47587tn(), c9876a2.m47568a(), this.f40043lg);
            }
            if (c9876a.m47598y()) {
                if (c9876a.m47575g()) {
                    long jM47574fo = c9876a.m47574fo();
                    if (jM47574fo > this.f40043lg) {
                        if (z && interfaceC9012ju != null) {
                            interfaceC9012ju.mo32880vf(c9876a.m47599z(), c9876a.m47568a(), jM47574fo);
                            return;
                        } else {
                            interfaceC9007fo.mo32715vf(c9876a.m47599z(), c9876a.m47568a(), jM47574fo);
                            return;
                        }
                    }
                }
                if (z && interfaceC9012ju != null) {
                    interfaceC9012ju.mo32880vf(c9876a.m47599z(), c9876a.m47568a(), this.f40043lg);
                    return;
                } else {
                    interfaceC9007fo.mo32715vf(c9876a.m47599z(), c9876a.m47568a(), this.f40043lg);
                    return;
                }
            }
            return;
        }
        if (this.f40039i.m47573dt()) {
            if (z && interfaceC9012ju != null) {
                interfaceC9012ju.mo32880vf(this.f40039i.m47599z(), this.f40039i.m47587tn(), this.f40043lg);
            } else {
                interfaceC9007fo.mo32715vf(this.f40039i.m47599z(), this.f40039i.m47587tn(), this.f40043lg);
            }
        }
    }
}
