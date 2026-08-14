package com.byazt.p384gb;

import android.annotation.SuppressLint;
import android.os.Process;
import com.byazt.p356et.C7702vf;
import com.byazt.p356et.C7703w;
import com.byazt.p428i.InterfaceC8201g;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p513m.EnumC8888y;
import com.byazt.p532mx.C9010i;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.InterfaceC9007fo;
import com.byazt.p645s.C9876a;
import com.byazt.p645s.C9879t;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p645s.DownloadTask;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.gb.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 988, 63})
public class RunnableC7953a implements Runnable {

    /* JADX INFO: renamed from: vf */
    public static final String f34250vf = "a";

    /* JADX INFO: renamed from: a */
    public C9876a f34251a;

    /* JADX INFO: renamed from: dt */
    public C9010i f34252dt;

    /* JADX INFO: renamed from: fo */
    public volatile boolean f34253fo;

    /* JADX INFO: renamed from: g */
    public InterfaceC9007fo f34254g;

    /* JADX INFO: renamed from: i */
    public final DownloadTask f34255i;

    /* JADX INFO: renamed from: l */
    public boolean f34256l;

    /* JADX INFO: renamed from: mj */
    public final InterfaceC7959w f34257mj;

    /* JADX INFO: renamed from: t */
    public C9876a f34258t;

    /* JADX INFO: renamed from: w */
    public DownloadInfo f34259w;

    /* JADX INFO: renamed from: y */
    public InterfaceC8201g f34260y;

    /* JADX INFO: renamed from: z */
    public volatile boolean f34261z;

    public RunnableC7953a(C9876a c9876a, DownloadTask downloadTask, InterfaceC7959w interfaceC7959w) {
        this.f34256l = false;
        this.f34258t = c9876a;
        this.f34255i = downloadTask;
        if (downloadTask != null) {
            this.f34259w = downloadTask.getDownloadInfo();
        }
        this.f34257mj = interfaceC7959w;
        this.f34254g = C9018t.m42251pw();
        this.f34258t.m47593vf(this);
    }

    public RunnableC7953a(C9876a c9876a, DownloadTask downloadTask, InterfaceC8201g interfaceC8201g, InterfaceC7959w interfaceC7959w) {
        this(c9876a, downloadTask, interfaceC7959w);
        this.f34260y = interfaceC8201g;
    }

    /* JADX INFO: renamed from: t */
    private String m35403t() {
        return this.f34259w.getConnectionUrl();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
    
        r3.f34251a.m47596vf(false);
     */
    @Override // java.lang.Runnable
    @SuppressLint({"DefaultLocale"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        Process.setThreadPriority(10);
        this.f34251a = this.f34258t;
        while (true) {
            try {
                this.f34251a.m47593vf(this);
                if (!m35405vf(this.f34251a)) {
                    break;
                }
                this.f34251a.m47596vf(false);
                if (m35402i()) {
                    break;
                }
                this.f34251a = this.f34257mj.mo35490vf(this.f34251a.m47587tn());
                if (m35402i() || this.f34251a == null) {
                    break;
                }
                try {
                    Thread.sleep(50L);
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            } catch (Throwable th2) {
                C9876a c9876a = this.f34251a;
                if (c9876a != null) {
                    c9876a.m47596vf(false);
                }
                m35401dt();
                this.f34257mj.mo35493vf(this);
                throw th2;
            }
        }
        C9876a c9876a2 = this.f34251a;
        if (c9876a2 != null) {
            c9876a2.m47596vf(false);
        }
        m35401dt();
        this.f34257mj.mo35493vf(this);
    }

    /* JADX INFO: renamed from: vf */
    public void m35408vf(long j, long j2) {
        C9010i c9010i = this.f34252dt;
        if (c9010i == null) {
            return;
        }
        c9010i.m42192vf(j, j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x01e6 A[Catch: all -> 0x01cf, TRY_ENTER, TryCatch #5 {all -> 0x01cf, blocks: (B:140:0x01dc, B:144:0x01e6, B:146:0x01ec, B:149:0x01f5, B:151:0x01fd, B:153:0x0203, B:157:0x020e, B:159:0x0212, B:161:0x021a, B:163:0x022b, B:171:0x0251, B:173:0x0257, B:175:0x0264, B:179:0x026c, B:174:0x025e, B:166:0x023a, B:167:0x0246, B:181:0x0277, B:183:0x027f, B:185:0x0287, B:187:0x028f, B:189:0x0297, B:192:0x02a0, B:128:0x01bf, B:132:0x01c9, B:137:0x01d3), top: B:200:0x01dc, inners: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x01e2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010a A[Catch: all -> 0x00d8, BaseException -> 0x00dc, TRY_ENTER, TryCatch #14 {BaseException -> 0x00dc, all -> 0x00d8, blocks: (B:22:0x004f, B:26:0x0059, B:30:0x0064, B:40:0x00bb, B:42:0x00bf, B:50:0x00d4, B:68:0x0100, B:72:0x010a, B:74:0x010e, B:87:0x013e, B:85:0x0137, B:86:0x013d, B:57:0x00e6, B:59:0x00ea), top: B:217:0x004f }] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m35405vf(C9876a c9876a) {
        C9876a c9876aM47577i;
        boolean z;
        long j;
        long jM42191vf;
        Throwable th;
        InterfaceC8201g interfaceC8201g;
        while (true) {
            if (!c9876a.m47573dt() || !c9876a.m47597w() || (c9876aM47577i = c9876a.m47577i()) == null || c9876aM47577i.m47587tn() != c9876a.m47587tn()) {
                c9876aM47577i = null;
            }
            C9876a c9876a2 = c9876aM47577i;
            if (c9876a2 != null && c9876a2.m47575g()) {
                return true;
            }
            long jM47576h = c9876a.m47576h();
            long jM47583qa = c9876a.m47583qa();
            long jM47576h2 = c9876a.m47576h();
            if (c9876a2 != null) {
                jM47576h2 = c9876a2.m47576h();
                jM47576h = c9876a2.m47576h();
                jM47583qa = c9876a2.m47583qa();
            }
            long j2 = jM47576h;
            long j3 = jM47583qa;
            long jM42191vf2 = 0;
            boolean z2 = false;
            try {
                if (m35402i()) {
                    return false;
                }
                String strM35403t = m35403t();
                boolean z3 = this.f34260y != null;
                this.f34256l = z3;
                c9876a.m47571a(z3);
                try {
                    try {
                        if (!this.f34256l) {
                            List<C9879t> listM33535vf = C7703w.m33535vf(this.f34259w.getExtraHeaders(), this.f34259w.geteTag(), j2, j3);
                            listM33535vf.add(new C9879t("Chunk-Index", String.valueOf(c9876a.m47587tn())));
                            C7703w.m33545vf(listM33535vf, this.f34259w);
                            C7703w.m33472a(listM33535vf, this.f34259w);
                            this.f34260y = C9018t.m42266vf(this.f34259w.isNeedDefaultHttpServiceBackUp(), this.f34259w.getMaxBytes(), strM35403t, listM33535vf);
                        }
                        InterfaceC8201g interfaceC8201g2 = this.f34260y;
                        if (interfaceC8201g2 != null && this.f34257mj != null) {
                            try {
                                int iMo32902a = interfaceC8201g2.mo32902a();
                                if (iMo32902a < 200 || iMo32902a >= 300) {
                                    this.f34257mj.mo35494vf(this.f34260y);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                C8826qa.m41139vf(th);
                            }
                        }
                    } catch (BaseException e) {
                        e = e;
                        z2 = z;
                    }
                } catch (BaseException e2) {
                    try {
                        throw e2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        interfaceC8201g = this.f34260y;
                        if (interfaceC8201g != null || this.f34257mj == null) {
                            throw th;
                        }
                        try {
                            int iMo32902a2 = interfaceC8201g.mo32902a();
                            if (iMo32902a2 >= 200 && iMo32902a2 < 300) {
                                throw th;
                            }
                            this.f34257mj.mo35494vf(this.f34260y);
                            throw th;
                        } catch (Throwable th4) {
                            C8826qa.m41139vf(th4);
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        C7703w.m33544vf(th5, "ChunkRunnableConnection");
                        InterfaceC8201g interfaceC8201g3 = this.f34260y;
                        if (interfaceC8201g3 != null && this.f34257mj != null) {
                            try {
                                int iMo32902a3 = interfaceC8201g3.mo32902a();
                                if (iMo32902a3 < 200 || iMo32902a3 >= 300) {
                                    this.f34257mj.mo35494vf(this.f34260y);
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                C8826qa.m41139vf(th);
                            }
                        }
                        if (!m35402i()) {
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        th = th;
                        interfaceC8201g = this.f34260y;
                        if (interfaceC8201g != null) {
                            throw th;
                        }
                        throw th;
                    }
                    if (!m35402i()) {
                    }
                }
                if (!m35402i()) {
                    return false;
                }
                InterfaceC8201g interfaceC8201g4 = this.f34260y;
                if (interfaceC8201g4 == null) {
                    throw new BaseException(1022, new IOException("download can't continue, chunk connection is null"));
                }
                if (!this.f34256l) {
                    try {
                        int iMo32902a4 = interfaceC8201g4.mo32902a();
                        if (!C7703w.m33484dt(iMo32902a4)) {
                            throw new BaseException(1002, String.format("Http response error , code is : %s ", String.valueOf(iMo32902a4)));
                        }
                    } catch (BaseException e3) {
                        throw e3;
                    } catch (Throwable th8) {
                        C7703w.m33544vf(th8, "ChunkRunnableGetResponseCode");
                    }
                }
                z = false;
                j = jM47576h2;
                try {
                    this.f34252dt = new C9010i(this.f34259w, strM35403t, this.f34260y, c9876a, this.f34257mj);
                    if (c9876a2 != null) {
                        long jM47584t = c9876a2.m47584t(false);
                        if (j3 != 0 && j3 >= j2) {
                            jM47584t = (j3 - j2) + 1;
                        }
                        this.f34252dt.m42193vf(c9876a2.m47576h(), c9876a2.m47583qa(), jM47584t);
                    }
                    try {
                        this.f34252dt.m42188dt();
                        return true;
                    } catch (BaseException e4) {
                        e = e4;
                        z2 = true;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    if (m35402i()) {
                        return true;
                    }
                    try {
                        C7703w.m33544vf(th, "downloadChunkInner");
                    } catch (BaseException e5) {
                        this.f34257mj.mo35481a(e5);
                    }
                    return z;
                }
            } catch (BaseException e6) {
                e = e6;
                z = false;
                j = jM47576h2;
            } catch (Throwable th10) {
                th = th10;
                z = false;
            }
            try {
                if (!m35402i()) {
                    return true;
                }
                if (C7703w.m33476a(e)) {
                    this.f34257mj.mo35495vf(e, z);
                    return z;
                }
                if (!this.f34257mj.mo35498vf(e)) {
                    if (!this.f34259w.isNeedChunkDowngradeRetry() || this.f34259w.isChunkDowngradeRetryUsed() || this.f34259w.getChunkCount() <= 1 || !C7703w.m33554vf(e, this.f34259w)) {
                        this.f34257mj.mo35481a(e);
                        return z;
                    }
                    this.f34257mj.mo35487t(e);
                    return z;
                }
                if (C7703w.m33553vf(e)) {
                    this.f34257mj.mo35495vf(e, true);
                    return z;
                }
                if (!z2) {
                    jM42191vf = jM42191vf2;
                } else {
                    if (this.f34252dt == null) {
                        this.f34257mj.mo35481a(e);
                        return z;
                    }
                    if (C7702vf.m33461vf(32)) {
                        jM42191vf = this.f34252dt.m42191vf() - this.f34252dt.m42189i();
                        if (jM42191vf > 0) {
                            m35404vf(c9876a, this.f34252dt.m42189i());
                        } else if (jM42191vf < 0) {
                        }
                    } else {
                        jM42191vf2 = this.f34252dt.m42191vf() - j;
                        m35404vf(c9876a, j);
                    }
                    jM42191vf = jM42191vf2;
                }
                if ((C7702vf.m33461vf(16) ? this.f34257mj.mo35489vf(c9876a, e, jM42191vf) : this.f34257mj.mo35488vf(e, jM42191vf)) == EnumC8888y.RETURN) {
                    return z;
                }
                c9876a.m47571a(z);
                m35401dt();
            } finally {
                m35401dt();
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m35404vf(C9876a c9876a, long j) {
        C9876a c9876aM47577i = c9876a.m47573dt() ? c9876a.m47577i() : c9876a;
        if (c9876aM47577i != null) {
            if (c9876aM47577i.m47598y()) {
                this.f34254g.mo32715vf(c9876aM47577i.m47599z(), c9876aM47577i.m47568a(), j);
            }
            c9876aM47577i.m47570a(j);
            this.f34254g.mo32714vf(c9876aM47577i.m47599z(), c9876aM47577i.m47587tn(), c9876aM47577i.m47568a(), j);
            return;
        }
        if (c9876a.m47573dt()) {
            this.f34254g.mo32715vf(c9876a.m47599z(), c9876a.m47587tn(), j);
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m35401dt() {
        InterfaceC8201g interfaceC8201g = this.f34260y;
        if (interfaceC8201g != null) {
            interfaceC8201g.mo32903dt();
            this.f34260y = null;
        }
    }

    /* JADX INFO: renamed from: i */
    private boolean m35402i() {
        return this.f34253fo || this.f34261z;
    }

    /* JADX INFO: renamed from: vf */
    public void m35407vf() {
        this.f34253fo = true;
        C9010i c9010i = this.f34252dt;
        if (c9010i != null) {
            c9010i.m42187a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35406a() {
        this.f34261z = true;
        C9010i c9010i = this.f34252dt;
        if (c9010i != null) {
            c9010i.m42190t();
        }
    }
}
