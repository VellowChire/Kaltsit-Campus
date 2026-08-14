package com.byazt.p734w;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.byazt.p356et.C7699i;
import com.byazt.p356et.C7703w;
import com.byazt.p425hx.C8187vf;
import com.byazt.p428i.AbstractC8206vf;
import com.byazt.p428i.InterfaceC8201g;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p513m.C8882g;
import com.byazt.p513m.C8887w;
import com.byazt.p532mx.C9018t;
import com.byazt.p645s.C9877dt;
import com.byazt.p645s.C9879t;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p782y.C10873vf;
import com.taobao.android.sopatch.common.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.byazt.w.ju */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 80, 3})
public class RunnableC10389ju implements Runnable {

    /* JADX INFO: renamed from: a */
    public C10383cz f47161a;

    /* JADX INFO: renamed from: ab */
    public boolean f47162ab;

    /* JADX INFO: renamed from: c */
    public volatile long f47163c;

    /* JADX INFO: renamed from: cp */
    public volatile long f47164cp;

    /* JADX INFO: renamed from: dt */
    public volatile long f47166dt;

    /* JADX INFO: renamed from: e */
    public volatile boolean f47167e;

    /* JADX INFO: renamed from: fj */
    public BaseException f47168fj;

    /* JADX INFO: renamed from: fo */
    public String f47169fo;

    /* JADX INFO: renamed from: g */
    public String f47170g;

    /* JADX INFO: renamed from: gn */
    public int f47171gn;

    /* JADX INFO: renamed from: h */
    public final C8187vf f47172h;

    /* JADX INFO: renamed from: i */
    public volatile long f47173i;

    /* JADX INFO: renamed from: jq */
    public long f47174jq;

    /* JADX INFO: renamed from: ju */
    public final DownloadInfo f47175ju;

    /* JADX INFO: renamed from: l */
    public final InterfaceC10394t f47176l;

    /* JADX INFO: renamed from: lg */
    public InterfaceC8201g f47177lg;

    /* JADX INFO: renamed from: mg */
    public int f47178mg;

    /* JADX INFO: renamed from: mj */
    public volatile long f47179mj;

    /* JADX INFO: renamed from: mp */
    public C7699i f47180mp;

    /* JADX INFO: renamed from: n */
    public int f47181n;

    /* JADX INFO: renamed from: p */
    public Future f47183p;

    /* JADX INFO: renamed from: po */
    public boolean f47184po;

    /* JADX INFO: renamed from: pw */
    public volatile boolean f47185pw;

    /* JADX INFO: renamed from: qa */
    public C9877dt f47186qa;

    /* JADX INFO: renamed from: r */
    public long f47187r;

    /* JADX INFO: renamed from: s */
    public int f47188s;

    /* JADX INFO: renamed from: t */
    public final int f47189t;

    /* JADX INFO: renamed from: td */
    public Thread f47190td;

    /* JADX INFO: renamed from: tn */
    public volatile long f47191tn;

    /* JADX INFO: renamed from: vf */
    public volatile C10386g f47192vf;

    /* JADX INFO: renamed from: w */
    public volatile long f47193w;

    /* JADX INFO: renamed from: ww */
    public volatile boolean f47194ww;

    /* JADX INFO: renamed from: xj */
    public boolean f47195xj;

    /* JADX INFO: renamed from: y */
    public String f47196y;

    /* JADX INFO: renamed from: yz */
    public volatile boolean f47197yz;

    /* JADX INFO: renamed from: z */
    public final InterfaceC10396w f47198z;

    /* JADX INFO: renamed from: cz */
    public final List<C10386g> f47165cz = new ArrayList();

    /* JADX INFO: renamed from: ot */
    public volatile long f47182ot = -1;

    public RunnableC10389ju(DownloadInfo downloadInfo, C10398z c10398z, InterfaceC10394t interfaceC10394t, C10383cz c10383cz, int i) {
        this.f47175ju = downloadInfo;
        this.f47198z = c10398z;
        this.f47176l = interfaceC10394t;
        this.f47172h = C8187vf.m37102vf(downloadInfo.getId());
        this.f47161a = c10383cz;
        this.f47189t = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x007d, code lost:
    
        r5.f47192vf = null;
        r2 = r5.f47198z;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        C10386g c10386gMo50738vf;
        InterfaceC10396w interfaceC10396w;
        Process.setThreadPriority(10);
        try {
            this.f47190td = Thread.currentThread();
            this.f47198z.mo50739vf(this);
            this.f47161a.m50647vf(this);
            while (true) {
                c10386gMo50738vf = this.f47198z.mo50738vf(this, this.f47161a);
                if (c10386gMo50738vf == null) {
                    C8763vf.m40739t("SegmentReader", "no more segment, thread_index = " + this.f47189t);
                    break;
                }
                this.f47192vf = c10386gMo50738vf;
                try {
                    try {
                        if (!m50695vf(c10386gMo50738vf)) {
                            if (!this.f47167e) {
                                C8763vf.m40737i("SegmentReader", "download segment failed, segment = " + c10386gMo50738vf + ", thread_index = " + this.f47189t + ", failedException = " + this.f47168fj);
                                break;
                            }
                            break;
                        }
                        this.f47165cz.add(c10386gMo50738vf);
                        this.f47192vf = null;
                        interfaceC10396w = this.f47198z;
                    } catch (C10385fo e) {
                        C8763vf.m40737i("SegmentReader", "run: SegmentApplyException, e = ".concat(String.valueOf(e)));
                        int i = this.f47178mg;
                        if (i >= 50) {
                            C8763vf.m40737i("SegmentReader", "segment apply failed " + this.f47178mg + "times, thread_index = " + this.f47189t);
                            this.f47192vf = null;
                            InterfaceC10396w interfaceC10396w2 = this.f47198z;
                            interfaceC10396w2.mo50742vf(this, c10386gMo50738vf);
                        } else {
                            this.f47178mg = i + 1;
                            this.f47192vf = null;
                            interfaceC10396w = this.f47198z;
                        }
                    }
                    interfaceC10396w.mo50742vf(this, c10386gMo50738vf);
                } catch (Throwable th) {
                    this.f47192vf = null;
                    this.f47198z.mo50742vf(this, c10386gMo50738vf);
                    throw th;
                }
            }
            interfaceC10396w2.mo50742vf(this, c10386gMo50738vf);
        } catch (Throwable th2) {
            try {
                C8826qa.m41139vf(th2);
                try {
                    this.f47161a.m50642a(this);
                    this.f47198z.mo50734a(this);
                } catch (Throwable unused) {
                }
                this.f47190td = null;
            } finally {
                try {
                    this.f47161a.m50642a(this);
                    this.f47198z.mo50734a(this);
                } catch (Throwable unused2) {
                }
                this.f47190td = null;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m50695vf(C10386g c10386g) throws BaseException {
        m50697z();
        while (true) {
            try {
                m50686a(c10386g);
                m50687dt(c10386g);
                m50689g();
                return true;
            } catch (C10385fo e) {
                this.f47168fj = e;
                throw e;
            } catch (Throwable th) {
                try {
                    C8763vf.m40737i("SegmentReader", "download: e = " + th + ", threadIndex = " + this.f47189t + ", reconnect = " + this.f47185pw + ", closed = " + this.f47167e);
                    if (this.f47167e) {
                        m50689g();
                        return false;
                    }
                    if (this.f47185pw) {
                        this.f47185pw = false;
                        try {
                            Thread.interrupted();
                        } catch (Throwable th2) {
                            C8826qa.m41139vf(th2);
                        }
                        if (this.f47194ww) {
                            this.f47194ww = false;
                            throw new C10385fo(5, Constants.Stage.DOWNLOAD);
                        }
                    } else {
                        C8826qa.m41139vf(th);
                        if (th instanceof BaseException) {
                            e = th;
                        } else {
                            try {
                                C7703w.m33544vf((Throwable) th, Constants.Stage.DOWNLOAD);
                                e = null;
                            } catch (BaseException e2) {
                                e = e2;
                            }
                        }
                        if (e == null || !m50696vf(c10386g, e)) {
                            m50689g();
                            return false;
                        }
                    }
                    m50689g();
                } catch (Throwable th3) {
                    m50689g();
                    throw th3;
                }
            }
        }
        m50689g();
        return false;
    }

    /* JADX INFO: renamed from: g */
    private void m50689g() {
        this.f47187r = this.f47166dt;
        this.f47166dt = -1L;
        this.f47173i = -1L;
        this.f47193w = -1L;
        this.f47179mj = -1L;
        m50688fo();
    }

    /* JADX INFO: renamed from: fo */
    private void m50688fo() {
        InterfaceC8201g interfaceC8201g = this.f47177lg;
        if (interfaceC8201g != null) {
            try {
                C8763vf.m40739t("SegmentReader", "closeConnection: thread = " + this.f47189t);
                interfaceC8201g.mo32903dt();
                interfaceC8201g.mo32905t();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: z */
    private void m50697z() {
        this.f47195xj = false;
        m50691l();
    }

    /* JADX INFO: renamed from: l */
    private void m50691l() {
        this.f47171gn = this.f47161a.f47141dt ? this.f47175ju.getRetryCount() : this.f47175ju.getBackUpUrlRetryCount();
        this.f47181n = 0;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m50711vf(C10383cz c10383cz) {
        int i = this.f47188s;
        if (i >= 30) {
            return false;
        }
        this.f47188s = i + 1;
        C10383cz c10383cz2 = this.f47161a;
        if (c10383cz2 != null) {
            c10383cz2.m50642a(this);
        }
        c10383cz.m50647vf(this);
        this.f47161a = c10383cz;
        m50691l();
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m50696vf(C10386g c10386g, BaseException baseException) {
        C8763vf.m40737i("SegmentReader", "handleDownloadFailed:  e = " + baseException + ", curRetryCount = " + this.f47181n + ", retryCount = " + this.f47171gn);
        this.f47168fj = baseException;
        this.f47161a.m50641a();
        this.f47198z.mo50741vf(this, this.f47161a, c10386g, baseException, this.f47181n, this.f47171gn);
        int i = this.f47181n;
        if (i < this.f47171gn) {
            this.f47181n = i + 1;
            return true;
        }
        if (m50694vf(baseException)) {
            return true;
        }
        this.f47198z.mo50740vf(this, this.f47161a, c10386g, baseException);
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m50694vf(BaseException baseException) {
        if (!C7703w.m33512t(baseException)) {
            return false;
        }
        String str = this.f47161a.f47147vf;
        if (TextUtils.isEmpty(str) || !str.startsWith("https") || !this.f47175ju.isNeedHttpsToHttpRetry() || this.f47195xj) {
            return false;
        }
        this.f47195xj = true;
        m50691l();
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m50686a(C10386g c10386g) throws BaseException, C8882g {
        m50692t(c10386g);
        this.f47198z.mo50743vf(this, c10386g, this.f47161a, this.f47186qa);
        this.f47161a.m50644t();
    }

    /* JADX INFO: renamed from: t */
    private void m50692t(C10386g c10386g) throws BaseException {
        String strReplaceFirst;
        String str;
        InterfaceC8201g interfaceC8201gM42265vf;
        try {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.f47173i = 0L;
                this.f47166dt = jCurrentTimeMillis;
                this.f47174jq = c10386g.m50656i();
                this.f47163c = c10386g.m50663w();
                if (this.f47163c > 0 && this.f47174jq > this.f47163c) {
                    throw new C10385fo(6, "createConn, ".concat(String.valueOf(c10386g)));
                }
                this.f47180mp = new C7699i();
                List<C9879t> listM33535vf = C7703w.m33535vf(this.f47175ju.getExtraHeaders(), this.f47175ju.geteTag(), this.f47174jq, this.f47163c);
                listM33535vf.add(new C9879t("Segment-Index", String.valueOf(c10386g.m50657mj())));
                listM33535vf.add(new C9879t("Thread-Index", String.valueOf(this.f47189t)));
                C7703w.m33545vf(listM33535vf, this.f47175ju);
                C7703w.m33472a(listM33535vf, this.f47175ju);
                strReplaceFirst = this.f47161a.f47147vf;
                if (this.f47195xj && !TextUtils.isEmpty(strReplaceFirst) && strReplaceFirst.startsWith("https")) {
                    strReplaceFirst = strReplaceFirst.replaceFirst("https", "http");
                }
                str = this.f47161a.f47140a;
                C8763vf.m40739t("SegmentReader", "createConnectionBegin: url = " + strReplaceFirst + ", ip = " + str + ", segment = " + c10386g + ", threadIndex = " + this.f47189t);
                this.f47196y = strReplaceFirst;
                this.f47170g = str;
                interfaceC8201gM42265vf = C9018t.m42265vf(this.f47175ju.isNeedDefaultHttpServiceBackUp(), this.f47175ju.getMaxBytes(), strReplaceFirst, str, listM33535vf, 0, jCurrentTimeMillis - this.f47187r > C3774b.f5560a && this.f47172h.m37110a("monitor_download_connect") > 0, this.f47175ju);
            } catch (Throwable th) {
                this.f47173i = System.currentTimeMillis();
                throw th;
            }
        } catch (BaseException e) {
            throw e;
        } catch (Throwable th2) {
            C7703w.m33544vf(th2, "createConn");
        }
        if (interfaceC8201gM42265vf == null) {
            throw new BaseException(1022, new IOException("download can't continue, chunk connection is null"));
        }
        this.f47177lg = interfaceC8201gM42265vf;
        this.f47186qa = new C9877dt(strReplaceFirst, interfaceC8201gM42265vf);
        if (this.f47167e) {
            throw new C10393qa("createConn");
        }
        if (interfaceC8201gM42265vf instanceof AbstractC8206vf) {
            this.f47169fo = ((AbstractC8206vf) interfaceC8201gM42265vf).mo32904i();
        }
        C8826qa.m41136vf("SegmentReader", "createConnectionSuccess: url = " + strReplaceFirst + ", ip = " + str + ", hostRealIp = " + this.f47169fo + ", threadIndex = " + this.f47189t);
        this.f47173i = System.currentTimeMillis();
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x01ce, code lost:
    
        if (r11 <= r3) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01d2, code lost:
    
        if (r11 == kotlin.jvm.internal.LongCompanionObject.MAX_VALUE) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01d6, code lost:
    
        if (r13 <= r11) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0206, code lost:
    
        throw new com.byazt.p513m.BaseException(1051, java.lang.String.format("range[%d, %d] , but readCurrent[%d] , readStart[%d]", java.lang.Long.valueOf(r6), java.lang.Long.valueOf(r11), java.lang.Long.valueOf(r13), java.lang.Long.valueOf(r6)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0207, code lost:
    
        com.byazt.p356et.C7703w.m33547vf(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x020f, code lost:
    
        if (r9 == null) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0211, code lost:
    
        r0 = r5.mo50634a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0216, code lost:
    
        r0.f47223t = -1;
        r9.mo50635a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x021d, code lost:
    
        r9 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0220, code lost:
    
        r5.mo50638vf(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x022d, code lost:
    
        r0 = r31.f47172h;
        r3 = r31.f47175ju;
        r4 = r31.f47196y;
        r5 = r31.f47170g;
        r8 = r31.f47169fo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0239, code lost:
    
        if (r31.f47167e != false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0240, code lost:
    
        r24 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0243, code lost:
    
        r24 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x012d, code lost:
    
        r3 = r11 + 1;
        r22 = r13 - r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0135, code lost:
    
        if (r22 <= 0) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0137, code lost:
    
        r26 = r11;
        com.byazt.p495l.C8763vf.m40737i("SegmentReader", "loopAndRead: redundant = ".concat(java.lang.String.valueOf(r22)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x014b, code lost:
    
        r26 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x014d, code lost:
    
        r31.f47182ot = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0150, code lost:
    
        r13 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0151, code lost:
    
        r11 = r26;
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0157, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x015f, code lost:
    
        throw r0;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x018a A[Catch: all -> 0x0073, BaseException -> 0x0076, TryCatch #22 {BaseException -> 0x0076, all -> 0x0073, blocks: (B:27:0x006e, B:32:0x0079, B:52:0x00de, B:97:0x0178, B:99:0x0183, B:100:0x018a, B:102:0x0190, B:104:0x0196, B:107:0x019f, B:108:0x01a3, B:139:0x026d), top: B:236:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0308 A[PHI: r15
  0x0308: PHI (r15v7 com.byazt.w.vf) = (r15v6 com.byazt.w.vf), (r15v9 com.byazt.w.vf) binds: [B:166:0x02f8, B:211:0x0308] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0183 A[SYNTHETIC] */
    /* JADX INFO: renamed from: dt */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m50687dt(C10386g c10386g) throws BaseException {
        long j;
        InterfaceC10388i interfaceC10388iMo50736dt;
        InputStream inputStreamMo32906vf;
        C10395vf c10395vfMo50634a;
        C10395vf c10395vf;
        C10395vf c10395vf2;
        int i;
        int i2;
        C10395vf c10395vf3;
        C10395vf c10395vfMo50634a2;
        int i3;
        boolean z = false;
        InterfaceC10394t interfaceC10394t = this.f47176l;
        this.f47193w = System.currentTimeMillis();
        long jM50656i = c10386g.m50656i();
        try {
            try {
                inputStreamMo32906vf = this.f47177lg.mo32906vf();
                try {
                } catch (BaseException e) {
                    e = e;
                } catch (Throwable th) {
                    th = th;
                    j = jM50656i;
                    interfaceC10388iMo50736dt = null;
                }
            } catch (Throwable th2) {
                C7703w.m33547vf(inputStreamMo32906vf);
                if (interfaceC10388iMo50736dt != null) {
                    if (c10395vfMo50634a == null) {
                        try {
                            c10395vfMo50634a = interfaceC10394t.mo50634a();
                        } catch (Throwable unused) {
                            c10395vf = c10395vfMo50634a;
                            if (c10395vf != null) {
                            }
                            this.f47179mj = System.currentTimeMillis();
                            if (j > jM50656i) {
                            }
                            this.f47198z.mo50737t(this, c10386g);
                            throw th2;
                        }
                    }
                    c10395vfMo50634a.f47223t = -1;
                    interfaceC10388iMo50736dt.mo50635a(c10395vfMo50634a);
                    c10395vf = null;
                } else {
                    c10395vf = c10395vfMo50634a;
                }
                if (c10395vf != null) {
                    interfaceC10394t.mo50638vf(c10395vf);
                }
                this.f47179mj = System.currentTimeMillis();
                if (j > jM50656i) {
                    C10873vf.m53038vf(this.f47172h, this.f47175ju, this.f47196y, this.f47170g, this.f47169fo, this.f47167e || this.f47185pw, this.f47177lg, this.f47168fj, j - jM50656i, TimeUnit.MILLISECONDS.toNanos(this.f47179mj - this.f47193w));
                }
                this.f47198z.mo50737t(this, c10386g);
                throw th2;
            }
        } catch (BaseException e2) {
            e = e2;
        } catch (Throwable th3) {
            th = th3;
            j = jM50656i;
            interfaceC10388iMo50736dt = null;
            inputStreamMo32906vf = null;
        }
        if (inputStreamMo32906vf == null) {
            throw new BaseException(1042, new IOException("inputStream is null"));
        }
        long jM47627y = this.f47186qa.m47627y();
        if (jM47627y == 0) {
            throw new C8887w(1004, "the content-length is 0, contentLength = ".concat(String.valueOf(jM47627y)));
        }
        c10395vfMo50634a = m50693vf(interfaceC10394t, inputStreamMo32906vf);
        try {
        } catch (BaseException e3) {
            e = e3;
        } catch (Throwable th4) {
            th = th4;
            j = jM50656i;
            interfaceC10388iMo50736dt = null;
        }
        if (this.f47185pw || this.f47167e) {
            throw new C10393qa("probe");
        }
        this.f47198z.mo50735a(this, c10386g);
        interfaceC10388iMo50736dt = this.f47198z.mo50736dt(this, c10386g);
        try {
            long jM50663w = c10386g.m50663w();
            if (jM50663w <= 0) {
                jM50663w = jM47627y > 0 ? (jM47627y + jM50656i) - 1 : Long.MAX_VALUE;
            }
            int i4 = c10395vfMo50634a.f47223t;
            long j2 = i4;
            j = jM50656i + j2;
            try {
                if (j <= jM50663w) {
                    this.f47182ot = j;
                    interfaceC10388iMo50736dt.mo50635a(c10395vfMo50634a);
                    long jM50690ju = jM50663w;
                    while (true) {
                        try {
                            if (this.f47197yz) {
                                synchronized (this) {
                                    this.f47197yz = z;
                                    if (this.f47185pw || this.f47167e) {
                                        break;
                                    }
                                }
                                synchronized (this.f47198z) {
                                    try {
                                        if (this.f47191tn != 0) {
                                            C8763vf.m40739t("SegmentReader", "loopAndRead:  change readEnd = " + jM50690ju + ", segmentNewEndOffset = " + this.f47191tn + ", segment = " + c10386g);
                                            jM50690ju = m50690ju();
                                            if (j > jM50690ju) {
                                                break;
                                            }
                                        }
                                        C10395vf c10395vfMo50634a3 = interfaceC10394t.mo50634a();
                                        i = inputStreamMo32906vf.read(c10395vfMo50634a3.f47224vf);
                                        c10395vfMo50634a3.f47223t = i;
                                        if (i != -1) {
                                            interfaceC10388iMo50736dt.mo50635a(c10395vfMo50634a3);
                                            long j3 = 0;
                                            interfaceC10388iMo50736dt = null;
                                            break;
                                        }
                                        long j4 = i;
                                        j += j4;
                                        if (j > jM50690ju) {
                                            long j5 = jM50690ju + 1;
                                            if (j > j5 && (i2 = (int) (j4 - (j - j5))) > 0 && i2 < i) {
                                                c10395vfMo50634a3.f47223t = i2;
                                                j = j5;
                                            }
                                            this.f47182ot = j;
                                            interfaceC10388iMo50736dt.mo50635a(c10395vfMo50634a3);
                                            StringBuilder sb = new StringBuilder("loopAndRead: bytesRead = ");
                                            long j6 = jM50690ju;
                                            sb.append(j - jM50656i);
                                            sb.append(", url = ");
                                            sb.append(this.f47161a.f47147vf);
                                            C8763vf.m40739t("SegmentReader", sb.toString());
                                        } else {
                                            long j7 = jM50690ju;
                                            this.f47182ot = j;
                                            interfaceC10388iMo50736dt.mo50635a(c10395vfMo50634a3);
                                            jM50690ju = j7;
                                            z = false;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                    }
                                }
                            } else {
                                C10395vf c10395vfMo50634a32 = interfaceC10394t.mo50634a();
                                i = inputStreamMo32906vf.read(c10395vfMo50634a32.f47224vf);
                                c10395vfMo50634a32.f47223t = i;
                                if (i != -1) {
                                }
                            }
                        } catch (BaseException e4) {
                            e = e4;
                            this.f47168fj = e;
                            throw e;
                        } catch (Throwable th6) {
                            th = th6;
                            c10395vfMo50634a = null;
                            C8763vf.m40737i("SegmentReader", "loopAndRead: " + th + ",stack = " + Log.getStackTraceString(th));
                            C8826qa.m41139vf(th);
                            try {
                                C7703w.m33544vf(th, "loopAndRead");
                                C7703w.m33547vf(inputStreamMo32906vf);
                                if (interfaceC10388iMo50736dt == null) {
                                    if (c10395vfMo50634a == null) {
                                        try {
                                            c10395vfMo50634a = interfaceC10394t.mo50634a();
                                        } catch (Throwable unused2) {
                                            c10395vf2 = c10395vfMo50634a;
                                            if (c10395vf2 != null) {
                                                interfaceC10394t.mo50638vf(c10395vf2);
                                            }
                                            this.f47179mj = System.currentTimeMillis();
                                            if (j > jM50656i) {
                                                C8187vf c8187vf = this.f47172h;
                                                DownloadInfo downloadInfo = this.f47175ju;
                                                String str = this.f47196y;
                                                String str2 = this.f47170g;
                                                String str3 = this.f47169fo;
                                                boolean z2 = this.f47167e || this.f47185pw;
                                                C10873vf.m53038vf(c8187vf, downloadInfo, str, str2, str3, z2, this.f47177lg, this.f47168fj, j - jM50656i, TimeUnit.MILLISECONDS.toNanos(this.f47179mj - this.f47193w));
                                            }
                                            this.f47198z.mo50737t(this, c10386g);
                                        }
                                    }
                                    c10395vfMo50634a.f47223t = -1;
                                    interfaceC10388iMo50736dt.mo50635a(c10395vfMo50634a);
                                    c10395vf2 = null;
                                    if (c10395vf2 != null) {
                                    }
                                    this.f47179mj = System.currentTimeMillis();
                                    if (j > jM50656i) {
                                    }
                                } else {
                                    c10395vf2 = c10395vfMo50634a;
                                    if (c10395vf2 != null) {
                                    }
                                    this.f47179mj = System.currentTimeMillis();
                                    if (j > jM50656i) {
                                    }
                                }
                            } catch (BaseException e5) {
                                this.f47168fj = e5;
                                throw e5;
                            }
                        }
                    }
                    throw new C10393qa("loopAndRead");
                }
                long j8 = jM50663w + 1;
                if (j > j8 && (i3 = (int) (j2 - (j - j8))) > 0 && i3 < i4) {
                    c10395vfMo50634a.f47223t = i3;
                    j = j8;
                }
                this.f47182ot = j;
                interfaceC10388iMo50736dt.mo50635a(c10395vfMo50634a);
                C7703w.m33547vf(inputStreamMo32906vf);
                try {
                    c10395vfMo50634a2 = interfaceC10394t.mo50634a();
                } catch (Throwable unused3) {
                }
                try {
                    c10395vfMo50634a2.f47223t = -1;
                    interfaceC10388iMo50736dt.mo50635a(c10395vfMo50634a2);
                    c10395vf3 = null;
                } catch (Throwable unused4) {
                    c10395vf3 = c10395vfMo50634a2;
                }
                if (c10395vf3 != null) {
                    interfaceC10394t.mo50638vf(c10395vf3);
                }
                this.f47179mj = System.currentTimeMillis();
                if (j > jM50656i) {
                    C10873vf.m53038vf(this.f47172h, this.f47175ju, this.f47196y, this.f47170g, this.f47169fo, this.f47167e || this.f47185pw, this.f47177lg, this.f47168fj, j - jM50656i, TimeUnit.MILLISECONDS.toNanos(this.f47179mj - this.f47193w));
                }
            } catch (BaseException e6) {
                e = e6;
                this.f47168fj = e;
                throw e;
            } catch (Throwable th7) {
                th = th7;
                C8763vf.m40737i("SegmentReader", "loopAndRead: " + th + ",stack = " + Log.getStackTraceString(th));
                C8826qa.m41139vf(th);
                C7703w.m33544vf(th, "loopAndRead");
                C7703w.m33547vf(inputStreamMo32906vf);
                if (interfaceC10388iMo50736dt == null) {
                }
            }
        } catch (BaseException e7) {
            e = e7;
        } catch (Throwable th8) {
            th = th8;
            j = jM50656i;
        }
        this.f47198z.mo50737t(this, c10386g);
        C10395vf c10395vf4 = null;
        if (c10395vf4 != null) {
        }
        this.f47179mj = System.currentTimeMillis();
        if (j > jM50656i) {
        }
        this.f47198z.mo50737t(this, c10386g);
    }

    /* JADX INFO: renamed from: vf */
    private C10395vf m50693vf(InterfaceC10394t interfaceC10394t, InputStream inputStream) throws Throwable {
        int i;
        C10395vf c10395vfMo50634a = interfaceC10394t.mo50634a();
        try {
            i = inputStream.read(c10395vfMo50634a.f47224vf);
        } catch (Throwable th) {
            th = th;
            i = -1;
        }
        try {
            if (i == -1) {
                throw new BaseException(1073, "probe");
            }
            c10395vfMo50634a.f47223t = i;
            if (i == -1) {
                interfaceC10394t.mo50638vf(c10395vfMo50634a);
            }
            return c10395vfMo50634a;
        } catch (Throwable th2) {
            th = th2;
            if (i == -1) {
                interfaceC10394t.mo50638vf(c10395vfMo50634a);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: ju */
    private long m50690ju() {
        long j = this.f47191tn;
        this.f47191tn = 0L;
        return j <= 0 ? LongCompanionObject.MAX_VALUE : j;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m50710vf(long j) {
        long j2 = this.f47163c;
        if (j <= 0 && j2 > 0) {
            return false;
        }
        if (j > j2 && j2 > 0) {
            return false;
        }
        this.f47191tn = j;
        this.f47197yz = true;
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public void m50707vf() {
        C10383cz c10383cz = this.f47161a;
        try {
            synchronized (this.f47198z) {
                try {
                    long jM50704t = m50704t();
                    if (jM50704t > 0) {
                        this.f47164cp += jM50704t;
                        c10383cz.m50646vf(jM50704t);
                    }
                    this.f47182ot = -1L;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public long m50698a() {
        long jM50704t;
        synchronized (this.f47198z) {
            jM50704t = this.f47164cp + m50704t();
        }
        return jM50704t;
    }

    /* JADX INFO: renamed from: t */
    public long m50704t() {
        synchronized (this.f47198z) {
            try {
                long j = this.f47182ot;
                long j2 = this.f47174jq;
                if (j2 < 0 || j <= j2) {
                    return 0L;
                }
                return j - j2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    public long m50701dt() {
        return this.f47182ot;
    }

    /* JADX INFO: renamed from: i */
    public void m50702i() {
        C8763vf.m40739t("SegmentReader", "close: threadIndex = " + this.f47189t);
        synchronized (this) {
            this.f47167e = true;
            this.f47197yz = true;
        }
        m50688fo();
        Future future = this.f47183p;
        if (future != null) {
            this.f47183p = null;
            try {
                future.cancel(true);
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public void m50712w() {
        m50709vf(false);
    }

    /* JADX INFO: renamed from: vf */
    public void m50709vf(boolean z) {
        C8763vf.m40739t("SegmentReader", "reconnect: threadIndex = " + this.f47189t);
        synchronized (this) {
            this.f47194ww = z;
            this.f47185pw = true;
            this.f47197yz = true;
        }
        m50688fo();
        Thread thread = this.f47190td;
        if (thread != null) {
            try {
                C8826qa.m41136vf("SegmentReader", "reconnect: t.interrupt threadIndex = " + this.f47189t);
                thread.interrupt();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m50708vf(Future future) {
        this.f47183p = future;
    }

    /* JADX INFO: renamed from: a */
    public void m50700a(boolean z) {
        this.f47184po = z;
    }

    /* JADX INFO: renamed from: mj */
    public boolean m50703mj() {
        return this.f47184po;
    }

    /* JADX INFO: renamed from: t */
    public void m50705t(boolean z) {
        this.f47162ab = z;
    }

    /* JADX INFO: renamed from: a */
    public void m50699a(long j) {
        long j2 = this.f47182ot;
        C7699i c7699i = this.f47180mp;
        if (j2 < 0 || c7699i == null) {
            return;
        }
        C8826qa.m41136vf("SegmentReader", "markProgress: curSegmentReadOffset = " + j2 + ", threadIndex = " + this.f47189t);
        c7699i.m33356vf(j2, j);
    }

    /* JADX INFO: renamed from: vf */
    public long m50706vf(long j, long j2) {
        C7699i c7699i = this.f47180mp;
        if (c7699i == null) {
            return -1L;
        }
        return c7699i.m33355a(j, j2);
    }

    /* JADX INFO: renamed from: y */
    public long m50713y() {
        return this.f47174jq;
    }
}
