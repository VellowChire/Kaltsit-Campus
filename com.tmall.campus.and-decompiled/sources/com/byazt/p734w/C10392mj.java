package com.byazt.p734w;

import android.os.SystemClock;
import com.byazt.p356et.C7703w;
import com.byazt.p384gb.InterfaceC7959w;
import com.byazt.p425hx.C8187vf;
import com.byazt.p428i.C8198a;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.InterfaceC9007fo;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p712v.C10300vf;
import com.byazt.p782y.C10873vf;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.w.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 80, 120})
public class C10392mj {

    /* JADX INFO: renamed from: cz */
    public long f47203cz;

    /* JADX INFO: renamed from: h */
    public final long f47207h;

    /* JADX INFO: renamed from: i */
    public final C8187vf f47208i;

    /* JADX INFO: renamed from: ju */
    public final boolean f47210ju;

    /* JADX INFO: renamed from: lg */
    public final long f47212lg;

    /* JADX INFO: renamed from: mj */
    public final InterfaceC10394t f47213mj;

    /* JADX INFO: renamed from: qa */
    public final boolean f47214qa;

    /* JADX INFO: renamed from: t */
    public final DownloadInfo f47215t;

    /* JADX INFO: renamed from: w */
    public final InterfaceC7959w f47218w;

    /* JADX INFO: renamed from: y */
    public BaseException f47219y;

    /* JADX INFO: renamed from: vf */
    public final List<C10390l> f47217vf = new LinkedList();

    /* JADX INFO: renamed from: a */
    public final List<C10390l> f47202a = new ArrayList();

    /* JADX INFO: renamed from: g */
    public volatile boolean f47206g = false;

    /* JADX INFO: renamed from: fo */
    public volatile boolean f47205fo = false;

    /* JADX INFO: renamed from: z */
    public volatile boolean f47220z = false;

    /* JADX INFO: renamed from: jq */
    public volatile long f47209jq = 0;

    /* JADX INFO: renamed from: tn */
    public volatile long f47216tn = 0;

    /* JADX INFO: renamed from: dt */
    public final InterfaceC9007fo f47204dt = C9018t.m42251pw();

    /* JADX INFO: renamed from: l */
    public final C10300vf f47211l = C10300vf.m50370vf();

    /* JADX INFO: renamed from: vf */
    private boolean m50729vf(long j, long j2) {
        return j > 65536 && j2 > 500;
    }

    public C10392mj(DownloadInfo downloadInfo, InterfaceC7959w interfaceC7959w, InterfaceC10394t interfaceC10394t) {
        this.f47215t = downloadInfo;
        this.f47218w = interfaceC7959w;
        this.f47213mj = interfaceC10394t;
        C8187vf c8187vfM37102vf = C8187vf.m37102vf(downloadInfo.getId());
        this.f47208i = c8187vfM37102vf;
        boolean z = c8187vfM37102vf.m37116vf("sync_strategy", 0) == 1;
        this.f47210ju = z;
        if (z) {
            long jM37116vf = c8187vfM37102vf.m37116vf("sync_interval_ms_fg", 5000);
            long jM37116vf2 = c8187vfM37102vf.m37116vf("sync_interval_ms_bg", 1000);
            this.f47207h = Math.max(jM37116vf, 500L);
            this.f47212lg = Math.max(jM37116vf2, 500L);
        } else {
            this.f47207h = 0L;
            this.f47212lg = 0L;
        }
        this.f47214qa = c8187vfM37102vf.m37110a("monitor_rw") == 1;
    }

    /* JADX INFO: renamed from: vf */
    public void m50733vf(C10390l c10390l) {
        synchronized (this) {
            this.f47217vf.add(c10390l);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0165, code lost:
    
        if (r4.isPauseReserveOnWifi() != false) goto L338;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x016d, code lost:
    
        throw new com.byazt.p513m.C8883i();
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x016e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x016f, code lost:
    
        r15 = r22;
        r17 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0173, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0175, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0176, code lost:
    
        r15 = r22;
        r17 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x017a, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x017d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x017e, code lost:
    
        r10 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0180, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0188, code lost:
    
        throw new com.byazt.p513m.C8885t();
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x0189, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00bf, code lost:
    
        if (r2 <= 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c2, code lost:
    
        r3.mo35482a(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x014e, code lost:
    
        m50725vf(r10, r3.mo35482a(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0153, code lost:
    
        if (com.byazt.p428i.C8198a.f35823vf != false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0159, code lost:
    
        if (r4.isOnlyWifi() != false) goto L337;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x015f, code lost:
    
        if (r4.isDownloadFromReserveWifi() == false) goto L342;
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01a0 A[Catch: all -> 0x01b0, TryCatch #10 {all -> 0x01b0, blocks: (B:120:0x019c, B:122:0x01a0, B:125:0x01a6, B:127:0x01ac, B:130:0x01b4, B:131:0x01c3, B:164:0x023b, B:165:0x023d, B:199:0x02b6, B:201:0x02c0, B:203:0x02c4, B:236:0x033a, B:238:0x0340, B:239:0x0343, B:240:0x0354), top: B:292:0x0024, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ac A[Catch: all -> 0x01b0, TryCatch #10 {all -> 0x01b0, blocks: (B:120:0x019c, B:122:0x01a0, B:125:0x01a6, B:127:0x01ac, B:130:0x01b4, B:131:0x01c3, B:164:0x023b, B:165:0x023d, B:199:0x02b6, B:201:0x02c0, B:203:0x02c4, B:236:0x033a, B:238:0x0340, B:239:0x0343, B:240:0x0354), top: B:292:0x0024, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02c0 A[Catch: all -> 0x01b0, TryCatch #10 {all -> 0x01b0, blocks: (B:120:0x019c, B:122:0x01a0, B:125:0x01a6, B:127:0x01ac, B:130:0x01b4, B:131:0x01c3, B:164:0x023b, B:165:0x023d, B:199:0x02b6, B:201:0x02c0, B:203:0x02c4, B:236:0x033a, B:238:0x0340, B:239:0x0343, B:240:0x0354), top: B:292:0x0024, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0340 A[Catch: all -> 0x01b0, TryCatch #10 {all -> 0x01b0, blocks: (B:120:0x019c, B:122:0x01a0, B:125:0x01a6, B:127:0x01ac, B:130:0x01b4, B:131:0x01c3, B:164:0x023b, B:165:0x023d, B:199:0x02b6, B:201:0x02c0, B:203:0x02c4, B:236:0x033a, B:238:0x0340, B:239:0x0343, B:240:0x0354), top: B:292:0x0024, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0260 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x036c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x02ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x01ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0248 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0385 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x01d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m50732vf(InterfaceC10384dt interfaceC10384dt) throws BaseException {
        DownloadInfo downloadInfo;
        long curBytes;
        long jNanoTime;
        boolean z;
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        Throwable th;
        int i;
        Throwable th2;
        Throwable th3;
        int i2;
        Throwable th4;
        Throwable th5;
        long j6;
        long jUptimeMillis;
        Throwable th6;
        if (this.f47205fo || this.f47220z) {
            return;
        }
        C8198a.m37234i();
        this.f47219y = null;
        downloadInfo = this.f47215t;
        InterfaceC7959w interfaceC7959w = this.f47218w;
        InterfaceC10394t interfaceC10394t = this.f47213mj;
        curBytes = downloadInfo.getCurBytes();
        jNanoTime = System.nanoTime();
        z = this.f47214qa;
        long jNanoTime2 = 0;
        try {
            try {
                downloadInfo.updateRealStartDownloadTime();
                long jNanoTime3 = 0;
                long jNanoTime4 = 0;
                long j7 = 0;
                loop0: while (true) {
                    int i3 = 0;
                    while (true) {
                        if (z) {
                            try {
                                jNanoTime3 = System.nanoTime();
                            } catch (C10393qa e) {
                                e = e;
                                i = i3;
                                j5 = jNanoTime4;
                                try {
                                    this.f47219y = e;
                                    throw e;
                                } catch (Throwable th7) {
                                    th = th7;
                                    j = jNanoTime2;
                                    j2 = j5;
                                    if (i > 0) {
                                    }
                                    if (this.f47220z) {
                                    }
                                    synchronized (this) {
                                    }
                                }
                            } catch (BaseException e2) {
                                e = e2;
                                i2 = i3;
                                j4 = jNanoTime4;
                                j3 = jNanoTime2;
                                if (this.f47208i.m37119vf("ignore_base_ex_on_stop_status") || !(this.f47205fo || this.f47220z)) {
                                    if (C8763vf.m40744vf()) {
                                        C8826qa.m41139vf(e);
                                    }
                                    C8763vf.m40736dt("MultiSegmentWriter", "loopAndWrite:  BaseException e = ".concat(String.valueOf(e)));
                                    this.f47219y = e;
                                    throw e;
                                }
                                if (i2 > 0) {
                                    try {
                                        interfaceC7959w.mo35482a(i2);
                                    } catch (Throwable unused) {
                                    }
                                }
                                if (this.f47220z) {
                                    th4 = null;
                                } else {
                                    try {
                                        m50723t();
                                        th4 = null;
                                    } catch (Throwable th8) {
                                        th4 = th8;
                                        C8763vf.m40736dt("MultiSegmentWriter", "loopAndWrite: finally sync, e = ".concat(String.valueOf(th4)));
                                        synchronized (this) {
                                            m50724t(this.f47217vf);
                                            this.f47217vf.clear();
                                        }
                                        Throwable th9 = th4;
                                        C10873vf.m53037vf(this.f47208i, downloadInfo, downloadInfo.getUrl(), null, this.f47205fo, this.f47220z, this.f47219y, downloadInfo.getCurBytes() - curBytes, System.nanoTime() - jNanoTime, z, j3, j4, this.f47203cz, null);
                                        if (th9 == null || this.f47205fo || this.f47220z || this.f47219y != null) {
                                            return;
                                        }
                                        try {
                                            C7703w.m33544vf(th9, "loopAndWrite_finally");
                                            return;
                                        } catch (BaseException e3) {
                                            this.f47219y = e3;
                                            throw e3;
                                        }
                                    }
                                }
                                synchronized (this) {
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                i = i3;
                                j2 = jNanoTime4;
                                j = jNanoTime2;
                                if (!this.f47205fo && !this.f47220z) {
                                    if (C8763vf.m40744vf()) {
                                        C8826qa.m41139vf(th);
                                    }
                                    C8763vf.m40736dt("MultiSegmentWriter", "loopAndWrite:  e = ".concat(String.valueOf(th)));
                                    try {
                                        C7703w.m33544vf(th, "loopAndWrite");
                                        if (i > 0) {
                                            try {
                                                interfaceC7959w.mo35482a(i);
                                            } catch (Throwable unused2) {
                                            }
                                        }
                                        if (this.f47220z) {
                                            try {
                                                m50723t();
                                                th3 = null;
                                            } catch (Throwable th11) {
                                                th3 = th11;
                                                C8763vf.m40736dt("MultiSegmentWriter", "loopAndWrite: finally sync, e = ".concat(String.valueOf(th3)));
                                                synchronized (this) {
                                                    m50724t(this.f47217vf);
                                                    this.f47217vf.clear();
                                                }
                                                Throwable th12 = th3;
                                                C10873vf.m53037vf(this.f47208i, downloadInfo, downloadInfo.getUrl(), null, this.f47205fo, this.f47220z, this.f47219y, downloadInfo.getCurBytes() - curBytes, System.nanoTime() - jNanoTime, z, j, j2, this.f47203cz, null);
                                                if (th12 == null || this.f47205fo || this.f47220z || this.f47219y != null) {
                                                    return;
                                                }
                                                try {
                                                    C7703w.m33544vf(th12, "loopAndWrite_finally");
                                                    return;
                                                } catch (BaseException e4) {
                                                    this.f47219y = e4;
                                                    throw e4;
                                                }
                                            }
                                        } else {
                                            th3 = null;
                                        }
                                        synchronized (this) {
                                        }
                                    } catch (BaseException e5) {
                                        this.f47219y = e5;
                                        throw e5;
                                    }
                                }
                                if (i > 0) {
                                    try {
                                        interfaceC7959w.mo35482a(i);
                                    } catch (Throwable unused3) {
                                    }
                                }
                                if (this.f47220z) {
                                    th2 = null;
                                } else {
                                    try {
                                        m50723t();
                                        th2 = null;
                                    } catch (Throwable th13) {
                                        th2 = th13;
                                        C8763vf.m40736dt("MultiSegmentWriter", "loopAndWrite: finally sync, e = ".concat(String.valueOf(th2)));
                                        synchronized (this) {
                                            m50724t(this.f47217vf);
                                            this.f47217vf.clear();
                                        }
                                        Throwable th14 = th2;
                                        C10873vf.m53037vf(this.f47208i, downloadInfo, downloadInfo.getUrl(), null, this.f47205fo, this.f47220z, this.f47219y, downloadInfo.getCurBytes() - curBytes, System.nanoTime() - jNanoTime, z, j, j2, this.f47203cz, null);
                                        if (th14 == null || this.f47205fo || this.f47220z || this.f47219y != null) {
                                            return;
                                        }
                                        try {
                                            C7703w.m33544vf(th14, "loopAndWrite_finally");
                                            return;
                                        } catch (BaseException e6) {
                                            this.f47219y = e6;
                                            throw e6;
                                        }
                                    }
                                }
                                synchronized (this) {
                                }
                            }
                        }
                        C10395vf c10395vfMo50637vf = interfaceC10384dt.mo50637vf();
                        if (z) {
                            jNanoTime2 += System.nanoTime() - jNanoTime3;
                        }
                        j6 = jNanoTime2;
                        try {
                            int i4 = c10395vfMo50637vf.f47223t;
                            if (i4 == -1) {
                                m50726vf(c10395vfMo50637vf.f47221a);
                                interfaceC10394t.mo50638vf(c10395vfMo50637vf);
                                jNanoTime2 = j6;
                            } else {
                                if (z) {
                                    jNanoTime3 = System.nanoTime();
                                }
                                c10395vfMo50637vf.f47221a.mo50635a(c10395vfMo50637vf);
                                if (z) {
                                    jNanoTime4 += System.nanoTime() - jNanoTime3;
                                }
                                j5 = jNanoTime4;
                                try {
                                    interfaceC10394t.mo50638vf(c10395vfMo50637vf);
                                    if (this.f47206g) {
                                        if (this.f47205fo || this.f47220z) {
                                            break loop0;
                                        } else {
                                            this.f47206g = false;
                                        }
                                    }
                                    i3 += i4;
                                    if (i3 >= 65536) {
                                        jUptimeMillis = SystemClock.uptimeMillis();
                                        if (jUptimeMillis - j7 > 100) {
                                            break;
                                        }
                                    }
                                    jNanoTime2 = j6;
                                    jNanoTime4 = j5;
                                } catch (C10393qa e7) {
                                    e = e7;
                                    i = i3;
                                    jNanoTime2 = j6;
                                    this.f47219y = e;
                                    throw e;
                                } catch (BaseException e8) {
                                    e = e8;
                                    i2 = i3;
                                    j3 = j6;
                                    j4 = j5;
                                    if (this.f47208i.m37119vf("ignore_base_ex_on_stop_status")) {
                                    }
                                    if (C8763vf.m40744vf()) {
                                    }
                                    C8763vf.m40736dt("MultiSegmentWriter", "loopAndWrite:  BaseException e = ".concat(String.valueOf(e)));
                                    this.f47219y = e;
                                    throw e;
                                } catch (Throwable th15) {
                                    th = th15;
                                    i = i3;
                                    j = j6;
                                    j2 = j5;
                                    if (!this.f47205fo) {
                                    }
                                    if (i > 0) {
                                    }
                                    if (this.f47220z) {
                                    }
                                    synchronized (this) {
                                    }
                                }
                            }
                        } catch (C10393qa e9) {
                            e = e9;
                            i = i3;
                            j5 = jNanoTime4;
                        } catch (BaseException e10) {
                            e = e10;
                            i2 = i3;
                            j4 = jNanoTime4;
                            j3 = j6;
                        } catch (Throwable th16) {
                            th = th16;
                            i = i3;
                            j2 = jNanoTime4;
                            j = j6;
                        }
                    }
                    j7 = jUptimeMillis;
                    jNanoTime2 = j6;
                    jNanoTime4 = j5;
                }
            } catch (Throwable th17) {
                th = th17;
                if (i > 0) {
                    try {
                        interfaceC7959w.mo35482a(i);
                    } catch (Throwable unused4) {
                    }
                }
                if (this.f47220z) {
                    try {
                        m50723t();
                        th5 = null;
                    } catch (Throwable th18) {
                        C8763vf.m40736dt("MultiSegmentWriter", "loopAndWrite: finally sync, e = ".concat(String.valueOf(th18)));
                        th5 = th18;
                        synchronized (this) {
                            m50724t(this.f47217vf);
                            this.f47217vf.clear();
                        }
                        Throwable th19 = th;
                        C10873vf.m53037vf(this.f47208i, downloadInfo, downloadInfo.getUrl(), null, this.f47205fo, this.f47220z, this.f47219y, downloadInfo.getCurBytes() - curBytes, System.nanoTime() - jNanoTime, z, j, j2, this.f47203cz, null);
                        if (th5 == null || this.f47205fo || this.f47220z || this.f47219y != null) {
                            throw th19;
                        }
                        try {
                            C7703w.m33544vf(th5, "loopAndWrite_finally");
                            throw th19;
                        } catch (BaseException e11) {
                            this.f47219y = e11;
                            throw e11;
                        }
                    }
                } else {
                    th5 = null;
                }
                synchronized (this) {
                }
            }
        } catch (C10393qa e12) {
            e = e12;
            j5 = 0;
        } catch (BaseException e13) {
            e = e13;
            j3 = 0;
            j4 = 0;
        } catch (Throwable th20) {
            th = th20;
            j = 0;
            j2 = 0;
        }
        if (this.f47220z) {
            th6 = null;
        } else {
            try {
                m50723t();
                th6 = null;
            } catch (Throwable th21) {
                th6 = th21;
                C8763vf.m40736dt("MultiSegmentWriter", "loopAndWrite: finally sync, e = ".concat(String.valueOf(th6)));
                synchronized (this) {
                    m50724t(this.f47217vf);
                    this.f47217vf.clear();
                }
                Throwable th22 = th6;
                C10873vf.m53037vf(this.f47208i, downloadInfo, downloadInfo.getUrl(), null, this.f47205fo, this.f47220z, this.f47219y, downloadInfo.getCurBytes() - curBytes, System.nanoTime() - jNanoTime, z, j6, j5, this.f47203cz, null);
                if (th22 == null || this.f47205fo || this.f47220z || this.f47219y != null) {
                    return;
                }
                try {
                    C7703w.m33544vf(th22, "loopAndWrite_finally");
                    return;
                } catch (BaseException e14) {
                    this.f47219y = e14;
                    throw e14;
                }
            }
        }
        synchronized (this) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m50725vf(long j, boolean z) throws IOException {
        long j2 = j - this.f47216tn;
        if (this.f47210ju) {
            if (j2 <= (this.f47211l.m50375a() ? this.f47207h : this.f47212lg)) {
                return;
            }
        } else {
            long curBytes = this.f47215t.getCurBytes() - this.f47209jq;
            if (!z && !m50729vf(curBytes, j2)) {
                return;
            }
        }
        m50723t();
        this.f47216tn = j;
    }

    /* JADX INFO: renamed from: vf */
    private void m50726vf(InterfaceC10388i interfaceC10388i) {
        synchronized (this) {
            this.f47202a.add((C10390l) interfaceC10388i);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m50723t() throws IOException {
        boolean z;
        boolean z2 = this.f47214qa;
        long jNanoTime = z2 ? System.nanoTime() : 0L;
        DownloadInfo downloadInfo = this.f47215t;
        InterfaceC9007fo interfaceC9007fo = this.f47204dt;
        List<C10390l> list = this.f47217vf;
        List<C10390l> list2 = this.f47202a;
        Map<Long, C10386g> mapMo32701l = interfaceC9007fo.mo32701l(downloadInfo.getId());
        if (mapMo32701l == null) {
            mapMo32701l = new HashMap<>(4);
        }
        synchronized (this) {
            try {
                m50727vf(list);
                try {
                    m50722a(list);
                    z = true;
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                    z = false;
                }
                m50728vf(list, mapMo32701l);
                if (list2.size() > 0) {
                    m50724t(list2);
                    list.removeAll(list2);
                    list2.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z) {
            downloadInfo.updateRealDownloadTime(true);
            interfaceC9007fo.mo32718vf(downloadInfo.getId(), mapMo32701l);
            interfaceC9007fo.mo32719vf(downloadInfo);
            this.f47209jq = downloadInfo.getCurBytes();
        }
        if (z2) {
            this.f47203cz += System.nanoTime() - jNanoTime;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m50727vf(List<C10390l> list) throws IOException {
        Iterator<C10390l> it = list.iterator();
        while (it.hasNext()) {
            it.next().m50715a();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m50722a(List<C10390l> list) throws IOException {
        Iterator<C10390l> it = list.iterator();
        while (it.hasNext()) {
            it.next().m50718t();
        }
    }

    /* JADX INFO: renamed from: t */
    private void m50724t(List<C10390l> list) {
        Iterator<C10390l> it = list.iterator();
        while (it.hasNext()) {
            it.next().m50716dt();
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m50728vf(List<C10390l> list, Map<Long, C10386g> map) {
        Iterator<C10390l> it = list.iterator();
        while (it.hasNext()) {
            C10386g c10386gM50717i = it.next().m50717i();
            C10386g c10386g = map.get(Long.valueOf(c10386gM50717i.m50658t()));
            if (c10386g == null) {
                map.put(Long.valueOf(c10386gM50717i.m50658t()), new C10386g(c10386gM50717i));
            } else {
                c10386g.m50662vf(c10386gM50717i.m50652dt());
                c10386g.m50659t(c10386gM50717i.m50663w());
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m50731vf() {
        this.f47220z = true;
        this.f47206g = true;
    }

    /* JADX INFO: renamed from: a */
    public void m50730a() {
        this.f47205fo = true;
        this.f47206g = true;
    }
}
