package com.kwad.framework.filedownloader.download;

import android.os.Process;
import com.kuaishou.weapon.p887p0.C12995g;
import com.kwad.framework.filedownloader.InterfaceC14333y;
import com.kwad.framework.filedownloader.download.C14280e;
import com.kwad.framework.filedownloader.download.ConnectTask;
import com.kwad.framework.filedownloader.download.RunnableC14278c;
import com.kwad.framework.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.kwad.framework.filedownloader.exception.FileDownloadHttpException;
import com.kwad.framework.filedownloader.exception.FileDownloadNetworkPolicyException;
import com.kwad.framework.filedownloader.exception.FileDownloadOutOfSpaceException;
import com.kwad.framework.filedownloader.p1063a.InterfaceC14255b;
import com.kwad.framework.filedownloader.p1064b.InterfaceC14261a;
import com.kwad.framework.filedownloader.p1066d.C14270a;
import com.kwad.framework.filedownloader.p1066d.C14271b;
import com.kwad.framework.filedownloader.p1066d.C14272c;
import com.kwad.framework.filedownloader.p1067e.InterfaceC14283a;
import com.kwad.framework.filedownloader.p1068f.C14290b;
import com.kwad.framework.filedownloader.p1068f.C14291c;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import com.kwad.framework.filedownloader.p1068f.C14293e;
import com.kwad.framework.filedownloader.p1068f.C14294f;
import com.kwad.sdk.crash.utils.C15326h;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public final class DownloadLaunchRunnable implements InterfaceC14281f, Runnable {
    private static final ThreadPoolExecutor aBt = C14290b.m65865cj("ConnectionBlock");
    private String aBA;
    private long aBB;
    private long aBC;
    private long aBD;
    private long aBE;
    private final InterfaceC14261a aBd;
    private final C14279d aBg;
    private final int aBh;
    private final C14272c aBi;
    private final C14271b aBj;
    private final boolean aBk;
    private final boolean aBl;
    private final InterfaceC14333y aBm;
    private boolean aBn;
    int aBo;
    private final boolean aBp;
    private final ArrayList<RunnableC14278c> aBq;
    private C14280e aBr;
    private boolean aBs;
    private boolean aBu;
    private boolean aBv;
    private boolean aBw;
    private final AtomicBoolean aBx;
    private volatile boolean aBy;
    private volatile Exception aBz;

    /* JADX INFO: renamed from: nJ */
    private volatile boolean f59548nJ;

    public /* synthetic */ DownloadLaunchRunnable(C14272c c14272c, C14271b c14271b, InterfaceC14333y interfaceC14333y, int i, int i2, boolean z, boolean z2, int i3, byte b) {
        this(c14272c, c14271b, interfaceC14333y, i, i2, z, z2, i3);
    }

    private DownloadLaunchRunnable(C14272c c14272c, C14271b c14271b, InterfaceC14333y interfaceC14333y, int i, int i2, boolean z, boolean z2, int i3) {
        this.aBh = 5;
        this.aBq = new ArrayList<>(5);
        this.aBB = 0L;
        this.aBC = 0L;
        this.aBD = 0L;
        this.aBE = 0L;
        this.aBx = new AtomicBoolean(true);
        this.f59548nJ = false;
        this.aBn = false;
        this.aBi = c14272c;
        this.aBj = c14271b;
        this.aBk = z;
        this.aBl = z2;
        this.aBd = C14277b.m65780Ca().m65787Cc();
        this.aBp = C14277b.m65780Ca().m65789Ce();
        this.aBm = interfaceC14333y;
        this.aBo = i3;
        this.aBg = new C14279d(c14272c, i3, i, i2);
    }

    public final void pause() {
        this.f59548nJ = true;
        C14280e c14280e = this.aBr;
        if (c14280e != null) {
            c14280e.pause();
        }
        for (RunnableC14278c runnableC14278c : (ArrayList) this.aBq.clone()) {
            if (runnableC14278c != null) {
                runnableC14278c.pause();
            }
        }
    }

    /* JADX INFO: renamed from: Ck */
    public final void m65764Ck() {
        if (this.aBi.m65723Da() > 1) {
            List<C14270a> listMo65635cD = this.aBd.mo65635cD(this.aBi.getId());
            if (this.aBi.m65723Da() == listMo65635cD.size()) {
                this.aBi.m65725af(C14270a.m65704y(listMo65635cD));
            } else {
                this.aBi.m65725af(0L);
                this.aBd.mo65636cE(this.aBi.getId());
            }
        }
        this.aBg.m65821Ct();
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01d2, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01d3, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01d6, code lost:
    
        if (r10 != 1) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01d8, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01da, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01db, code lost:
    
        r19.aBs = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01dd, code lost:
    
        if (r11 == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01df, code lost:
    
        m65759a(r8.m65747BY(), r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01e7, code lost:
    
        if (r9 == null) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01e9, code lost:
    
        r9.mo65605BQ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01ed, code lost:
    
        r2 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01ee, code lost:
    
        r19.aBg.m65823Cv();
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01f5, code lost:
    
        if (r19.aBu == false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01f7, code lost:
    
        m65757a(r10, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x020f, code lost:
    
        m65762d(r17, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0214, code lost:
    
        r9 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0215, code lost:
    
        if (r9 == null) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0217, code lost:
    
        r9.mo65605BQ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x022a, code lost:
    
        throw new java.lang.IllegalAccessException(com.kwad.framework.filedownloader.p1068f.C14294f.m65906c("invalid connection count %d, the connection count must be larger than 0", r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a3, code lost:
    
        if (com.kwad.framework.filedownloader.p1068f.C14292d.aDr == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a5, code lost:
    
        com.kwad.framework.filedownloader.p1068f.C14292d.m65880c(r19, "High concurrent cause, start runnable but already paused %d", java.lang.Integer.valueOf(r19.aBi.getId()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b6, code lost:
    
        r19.aBg.m65820Cs();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00bd, code lost:
    
        if (r19.f59548nJ == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c2, code lost:
    
        if (r19.aBy == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c5, code lost:
    
        r19.aBg.m65825Cx();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cb, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00cc, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0124, code lost:
    
        if (r19.f59548nJ == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0126, code lost:
    
        r19.aBi.m65732d((byte) -2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x012b, code lost:
    
        if (r9 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x012d, code lost:
    
        r9.mo65605BQ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0130, code lost:
    
        r19.aBg.m65820Cs();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0137, code lost:
    
        if (r19.f59548nJ == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x013d, code lost:
    
        if (r19.aBy == false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0141, code lost:
    
        r19.aBg.m65825Cx();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0148, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0149, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0162, code lost:
    
        m65756Co();
        r14 = r19.aBi.getTotal();
        m65758a(r14, r19.aBi.m65722Cp());
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0178, code lost:
    
        if (m65754Cl() == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x017c, code lost:
    
        if (r19.aBu == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x017e, code lost:
    
        r10 = r19.aBi.m65723Da();
        r17 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0187, code lost:
    
        r17 = r14;
        r10 = com.kwad.framework.filedownloader.download.C14277b.m65780Ca().m65790a(r19.aBi.getId(), r19.aBi.getUrl(), r19.aBi.getPath(), r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01a7, code lost:
    
        r17 = r14;
        r10 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01aa, code lost:
    
        if (r10 <= 0) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ae, code lost:
    
        if (r19.f59548nJ == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01b0, code lost:
    
        r19.aBi.m65732d((byte) -2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b5, code lost:
    
        if (r9 == null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01b7, code lost:
    
        r9.mo65605BQ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01ba, code lost:
    
        r19.aBg.m65820Cs();
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01c1, code lost:
    
        if (r19.f59548nJ == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01c7, code lost:
    
        if (r19.aBy == false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01cb, code lost:
    
        r19.aBg.m65825Cx();
     */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0263 A[Catch: all -> 0x01fb, TryCatch #13 {all -> 0x01fb, blocks: (B:48:0x00d3, B:113:0x01ee, B:115:0x01f7, B:132:0x020f, B:156:0x025d, B:158:0x0263, B:161:0x026b, B:141:0x022f), top: B:198:0x025d }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0276 A[Catch: all -> 0x0032, TryCatch #8 {all -> 0x0032, blocks: (B:3:0x0005, B:6:0x0014, B:8:0x001c, B:10:0x0020, B:13:0x0036, B:27:0x0094, B:29:0x0098, B:30:0x009d, B:32:0x00a1, B:34:0x00a5, B:45:0x00ce, B:53:0x012d, B:92:0x01b7, B:135:0x0217, B:165:0x0276, B:166:0x0279, B:143:0x0237, B:163:0x0270, B:145:0x023e), top: B:195:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x026b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[Catch: all -> 0x0032, SYNTHETIC, TRY_LEAVE, TryCatch #8 {all -> 0x0032, blocks: (B:3:0x0005, B:6:0x0014, B:8:0x001c, B:10:0x0020, B:13:0x0036, B:27:0x0094, B:29:0x0098, B:30:0x009d, B:32:0x00a1, B:34:0x00a5, B:45:0x00ce, B:53:0x012d, B:92:0x01b7, B:135:0x0217, B:165:0x0276, B:166:0x0279, B:143:0x0237, B:163:0x0270, B:145:0x023e), top: B:195:0x0005 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        IOException iOException;
        Exception exc;
        Throwable th;
        try {
            Process.setThreadPriority(10);
            if (this.aBi.m65717AH() != 1) {
                if (this.aBi.m65717AH() != -2) {
                    mo65770b(new RuntimeException(C14294f.m65906c("Task[%d] can't start the download runnable, because its status is %d not %d", Integer.valueOf(this.aBi.getId()), Byte.valueOf(this.aBi.m65717AH()), (byte) 1)));
                } else if (C14292d.aDr) {
                    C14292d.m65880c(this, "High concurrent cause, start runnable but already paused %d", Integer.valueOf(this.aBi.getId()));
                }
                this.aBg.m65820Cs();
                if (this.f59548nJ) {
                    this.aBg.m65824Cw();
                } else if (this.aBy) {
                    this.aBg.m65828c(this.aBz);
                } else {
                    try {
                        this.aBg.m65825Cx();
                    } catch (IOException e) {
                        iOException = e;
                        this.aBg.m65828c(iOException);
                    }
                }
            } else {
                if (!this.f59548nJ) {
                    this.aBg.m65822Cu();
                }
                while (true) {
                    if (!this.f59548nJ) {
                        if (this.aBd == null) {
                            break;
                        }
                        InterfaceC14255b interfaceC14255b = null;
                        try {
                            m65755Cn();
                            List<C14270a> listMo65635cD = this.aBd.mo65635cD(this.aBi.getId());
                            ConnectTask connectTaskM65748BZ = new ConnectTask.C14274a().m65753cK(this.aBi.getId()).m65751bY(this.aBi.getUrl()).m65752bZ(this.aBi.m65721CY()).m65749a(this.aBj).m65750a(m65763x(listMo65635cD)).m65748BZ();
                            InterfaceC14255b interfaceC14255bM65744BV = connectTaskM65748BZ.m65744BV();
                            try {
                                m65760a(connectTaskM65748BZ.getRequestHeader(), connectTaskM65748BZ, interfaceC14255bM65744BV);
                                break;
                            } catch (DiscardSafely unused) {
                                interfaceC14255b = interfaceC14255bM65744BV;
                                if (interfaceC14255b != null) {
                                    interfaceC14255b.mo65605BQ();
                                }
                                this.aBg.m65820Cs();
                                if (!this.f59548nJ) {
                                    if (!this.aBy) {
                                        try {
                                            this.aBg.m65825Cx();
                                        } catch (IOException e2) {
                                            iOException = e2;
                                            this.aBg.m65828c(iOException);
                                        }
                                    }
                                }
                                this.aBx.set(false);
                            } catch (RetryDirectly unused2) {
                                interfaceC14255b = interfaceC14255bM65744BV;
                                this.aBi.m65732d((byte) 5);
                                if (interfaceC14255b != null) {
                                    interfaceC14255b.mo65605BQ();
                                }
                            } catch (FileDownloadGiveUpRetryException e3) {
                                e = e3;
                                exc = e;
                                interfaceC14255b = interfaceC14255bM65744BV;
                                try {
                                    if (mo65769a(exc)) {
                                        mo65770b(exc);
                                        if (interfaceC14255b != null) {
                                            interfaceC14255b.mo65605BQ();
                                        }
                                    } else {
                                        mo65768a(exc, 0L);
                                        if (interfaceC14255b != null) {
                                            interfaceC14255b.mo65605BQ();
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (interfaceC14255b != null) {
                                        throw th;
                                    }
                                    interfaceC14255b.mo65605BQ();
                                    throw th;
                                }
                            } catch (IOException e4) {
                                e = e4;
                                exc = e;
                                interfaceC14255b = interfaceC14255bM65744BV;
                                if (mo65769a(exc)) {
                                }
                            } catch (ArrayIndexOutOfBoundsException e5) {
                                e = e5;
                                exc = e;
                                interfaceC14255b = interfaceC14255bM65744BV;
                                if (mo65769a(exc)) {
                                }
                            } catch (IllegalAccessException e6) {
                                e = e6;
                                exc = e;
                                interfaceC14255b = interfaceC14255bM65744BV;
                                if (mo65769a(exc)) {
                                }
                            } catch (IllegalArgumentException e7) {
                                e = e7;
                                exc = e;
                                interfaceC14255b = interfaceC14255bM65744BV;
                                if (mo65769a(exc)) {
                                }
                            } catch (InterruptedException e8) {
                                e = e8;
                                exc = e;
                                interfaceC14255b = interfaceC14255bM65744BV;
                                if (mo65769a(exc)) {
                                }
                            } catch (NullPointerException e9) {
                                e = e9;
                                exc = e;
                                interfaceC14255b = interfaceC14255bM65744BV;
                                if (mo65769a(exc)) {
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                interfaceC14255b = interfaceC14255bM65744BV;
                                if (interfaceC14255b != null) {
                                }
                            }
                        } catch (DiscardSafely unused3) {
                        } catch (RetryDirectly unused4) {
                        } catch (FileDownloadGiveUpRetryException e10) {
                            e = e10;
                            exc = e;
                            if (mo65769a(exc)) {
                            }
                        } catch (IOException e11) {
                            e = e11;
                            exc = e;
                            if (mo65769a(exc)) {
                            }
                        } catch (ArrayIndexOutOfBoundsException e12) {
                            e = e12;
                            exc = e;
                            if (mo65769a(exc)) {
                            }
                        } catch (IllegalAccessException e13) {
                            e = e13;
                            exc = e;
                            if (mo65769a(exc)) {
                            }
                        } catch (IllegalArgumentException e14) {
                            e = e14;
                            exc = e;
                            if (mo65769a(exc)) {
                            }
                        } catch (InterruptedException e15) {
                            e = e15;
                            exc = e;
                            if (mo65769a(exc)) {
                            }
                        } catch (NullPointerException e16) {
                            e = e16;
                            exc = e;
                            if (mo65769a(exc)) {
                            }
                        }
                    } else {
                        break;
                    }
                }
                this.aBg.m65820Cs();
                if (!this.f59548nJ) {
                    if (!this.aBy) {
                        try {
                            this.aBg.m65825Cx();
                        } catch (IOException e17) {
                            iOException = e17;
                            this.aBg.m65828c(iOException);
                        }
                    }
                }
            }
            this.aBx.set(false);
        } catch (Throwable th4) {
            this.aBg.m65820Cs();
            if (this.f59548nJ) {
                this.aBg.m65824Cw();
            } else if (this.aBy) {
                this.aBg.m65828c(this.aBz);
            } else {
                try {
                    this.aBg.m65825Cx();
                } catch (IOException e18) {
                    this.aBg.m65828c(e18);
                }
            }
            this.aBx.set(false);
            throw th4;
        }
    }

    /* JADX INFO: renamed from: Cl */
    private boolean m65754Cl() {
        return (!this.aBu || this.aBi.m65723Da() > 1) && this.aBv && this.aBp && !this.aBw;
    }

    /* JADX INFO: renamed from: x */
    private C14276a m65763x(List<C14270a> list) {
        long jM65720CX;
        long j;
        int iM65723Da = this.aBi.m65723Da();
        String strM65722Cp = this.aBi.m65722Cp();
        String targetFilePath = this.aBi.getTargetFilePath();
        boolean z = iM65723Da > 1;
        if ((!z || this.aBp) && C14294f.m65903b(this.aBi.getId(), this.aBi)) {
            if (!this.aBp) {
                jM65720CX = new File(strM65722Cp).length();
            } else if (z) {
                if (iM65723Da == list.size()) {
                    jM65720CX = C14270a.m65704y(list);
                }
                j = 0;
            } else {
                jM65720CX = this.aBi.m65720CX();
            }
            j = jM65720CX;
        } else {
            j = 0;
        }
        this.aBi.m65725af(j);
        boolean z2 = j > 0;
        this.aBu = z2;
        if (!z2) {
            this.aBd.mo65636cE(this.aBi.getId());
            C14294f.m65894E(targetFilePath, strM65722Cp);
        }
        return new C14276a(0L, j, 0L, this.aBi.getTotal() - j);
    }

    /* JADX INFO: renamed from: a */
    private void m65760a(Map<String, List<String>> map, ConnectTask connectTask, InterfaceC14255b interfaceC14255b) throws FileDownloadHttpException, RetryDirectly {
        int id = this.aBi.getId();
        int responseCode = interfaceC14255b.getResponseCode();
        this.aBv = responseCode == 206 || responseCode == 1;
        boolean z = responseCode == 200 || responseCode == 201 || responseCode == 0;
        String strM65721CY = this.aBi.m65721CY();
        String strM65895a = C14294f.m65895a(id, interfaceC14255b);
        if (responseCode == 412 || ((strM65721CY != null && !strM65721CY.equals(strM65895a) && (z || this.aBv)) || ((responseCode == 201 && connectTask.m65745BW()) || (responseCode == 416 && this.aBi.m65720CX() > 0)))) {
            if (this.aBu) {
                C14292d.m65881d(this, "there is precondition failed on this request[%d] with old etag[%s]、new etag[%s]、response requestHttpCode is %d", Integer.valueOf(id), strM65721CY, strM65895a, Integer.valueOf(responseCode));
            }
            this.aBd.mo65636cE(this.aBi.getId());
            C14294f.m65894E(this.aBi.getTargetFilePath(), this.aBi.m65722Cp());
            this.aBu = false;
            if (strM65721CY != null && strM65721CY.equals(strM65895a)) {
                C14292d.m65881d(this, "the old etag[%s] is the same to the new etag[%s], but the response status requestHttpCode is %d not Partial(206), so wo have to start this task from very beginning for task[%d]!", strM65721CY, strM65895a, Integer.valueOf(responseCode), Integer.valueOf(id));
                strM65895a = null;
            }
            this.aBi.m65725af(0L);
            this.aBi.m65727ah(0L);
            this.aBi.m65729cg(strM65895a);
            this.aBi.m65724Db();
            this.aBd.mo65626a(id, this.aBi.m65721CY(), this.aBi.m65720CX(), this.aBi.getTotal(), this.aBi.m65723Da());
            throw new RetryDirectly();
        }
        this.aBA = connectTask.m65746BX();
        if (this.aBv || z) {
            long jM65902b = C14294f.m65902b(id, interfaceC14255b);
            String strM65896a = this.aBi.m65716AB() ? C14294f.m65896a(interfaceC14255b, this.aBi.getUrl()) : null;
            boolean z2 = jM65902b == -1;
            this.aBw = z2;
            this.aBg.m65827a(this.aBu && this.aBv, !z2 ? this.aBi.m65720CX() + jM65902b : jM65902b, strM65895a, strM65896a);
            return;
        }
        throw new FileDownloadHttpException(responseCode, map, interfaceC14255b.mo65604BP());
    }

    /* JADX INFO: renamed from: a */
    private void m65759a(C14276a c14276a, InterfaceC14255b interfaceC14255b) throws Throwable {
        if (!this.aBv) {
            this.aBi.m65725af(0L);
            c14276a = new C14276a(0L, 0L, c14276a.aAY, c14276a.contentLength);
        }
        C14280e.a aVar = new C14280e.a();
        aVar.m65837b(this).m65841cO(this.aBi.getId()).m65840cN(-1).m65838bx(this.aBl).m65843d(interfaceC14255b).m65839c(c14276a).m65842ce(this.aBi.m65722Cp());
        this.aBi.m65728cV(1);
        this.aBd.mo65640w(this.aBi.getId(), 1);
        this.aBr = aVar.m65835CE();
        if (this.f59548nJ) {
            this.aBi.m65732d((byte) -2);
            this.aBr.pause();
        } else {
            this.aBr.run();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m65757a(int i, List<C14270a> list) throws InterruptedException {
        if (i <= 1 || list.size() != i) {
            throw new IllegalArgumentException();
        }
        m65761b(list, this.aBi.getTotal());
    }

    /* JADX INFO: renamed from: d */
    private void m65762d(long j, int i) throws InterruptedException {
        long j2 = j / ((long) i);
        int id = this.aBi.getId();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        long j3 = 0;
        while (i2 < i) {
            long j4 = i2 == i + (-1) ? 0L : (j3 + j2) - 1;
            C14270a c14270a = new C14270a();
            c14270a.setId(id);
            c14270a.setIndex(i2);
            c14270a.setStartOffset(j3);
            c14270a.m65708ad(j3);
            c14270a.m65709ae(j4);
            arrayList.add(c14270a);
            this.aBd.mo65629a(c14270a);
            j3 += j2;
            i2++;
        }
        this.aBi.m65728cV(i);
        this.aBd.mo65640w(id, i);
        m65761b(arrayList, j);
    }

    /* JADX INFO: renamed from: b */
    private void m65761b(List<C14270a> list, long j) throws InterruptedException {
        long jM65706CU;
        int id = this.aBi.getId();
        String strM65721CY = this.aBi.m65721CY();
        String url = this.aBA;
        if (url == null) {
            url = this.aBi.getUrl();
        }
        String strM65722Cp = this.aBi.m65722Cp();
        if (C14292d.aDr) {
            C14292d.m65880c(this, "fetch data with multiple connection(count: [%d]) for task[%d] totalLength[%d]", Integer.valueOf(list.size()), Integer.valueOf(id), Long.valueOf(j));
        }
        boolean z = this.aBu;
        long jM65705CT = 0;
        for (C14270a c14270a : list) {
            if (c14270a.m65706CU() == 0) {
                jM65706CU = j - c14270a.m65705CT();
            } else {
                jM65706CU = (c14270a.m65706CU() - c14270a.m65705CT()) + 1;
            }
            long j2 = jM65706CU;
            jM65705CT += c14270a.m65705CT() - c14270a.getStartOffset();
            if (j2 == 0) {
                if (C14292d.aDr) {
                    C14292d.m65880c(this, "pass connection[%d-%d], because it has been completed", Integer.valueOf(c14270a.getId()), Integer.valueOf(c14270a.getIndex()));
                }
            } else {
                RunnableC14278c runnableC14278cM65797Cr = new RunnableC14278c.a().m65802cL(id).m65806i(Integer.valueOf(c14270a.getIndex())).m65798a(this).m65803cb(url).m65804cc(z ? strM65721CY : null).m65801c(this.aBj).m65800bv(this.aBl).m65799b(new C14276a(c14270a.getStartOffset(), c14270a.m65705CT(), c14270a.m65706CU(), j2)).m65805cd(strM65722Cp).m65797Cr();
                if (C14292d.aDr) {
                    C14292d.m65880c(this, "enable multiple connection: %s", c14270a);
                }
                this.aBq.add(runnableC14278cM65797Cr);
            }
        }
        if (jM65705CT != this.aBi.m65720CX()) {
            C14292d.m65881d(this, "correct the sofar[%d] from connection table[%d]", Long.valueOf(this.aBi.m65720CX()), Long.valueOf(jM65705CT));
            this.aBi.m65725af(jM65705CT);
        }
        ArrayList arrayList = new ArrayList(this.aBq.size());
        for (RunnableC14278c runnableC14278c : this.aBq) {
            if (this.f59548nJ) {
                runnableC14278c.pause();
            } else {
                arrayList.add(Executors.callable(runnableC14278c));
            }
        }
        if (this.f59548nJ) {
            this.aBi.m65732d((byte) -2);
            return;
        }
        List<Future> listInvokeAll = aBt.invokeAll(arrayList);
        if (C14292d.aDr) {
            for (Future future : listInvokeAll) {
                C14292d.m65880c(this, "finish sub-task for [%d] %B %B", Integer.valueOf(id), Boolean.valueOf(future.isDone()), Boolean.valueOf(future.isCancelled()));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m65758a(long j, String str) {
        InterfaceC14283a interfaceC14283aM65915cs = null;
        if (j != -1) {
            try {
                interfaceC14283aM65915cs = C14294f.m65915cs(this.aBi.m65722Cp());
                long length = new File(str).length();
                long j2 = j - length;
                long availableBytes = C15326h.getAvailableBytes(str);
                if (availableBytes < j2) {
                    throw new FileDownloadOutOfSpaceException(availableBytes, j2, length);
                }
                if (!C14293e.m65884Dz().aDx) {
                    interfaceC14283aM65915cs.setLength(j);
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    interfaceC14283aM65915cs.close();
                }
                throw th;
            }
        }
        if (interfaceC14283aM65915cs != null) {
            interfaceC14283aM65915cs.close();
        }
    }

    @Override // com.kwad.framework.filedownloader.download.InterfaceC14281f
    public final void onProgress(long j) {
        if (this.f59548nJ) {
            return;
        }
        this.aBg.onProgress(j);
    }

    @Override // com.kwad.framework.filedownloader.download.InterfaceC14281f
    /* JADX INFO: renamed from: a */
    public final void mo65767a(RunnableC14278c runnableC14278c, long j, long j2) {
        if (this.f59548nJ) {
            if (C14292d.aDr) {
                C14292d.m65880c(this, "the task[%d] has already been paused, so pass the completed callback", Integer.valueOf(this.aBi.getId()));
                return;
            }
            return;
        }
        int i = runnableC14278c == null ? -1 : runnableC14278c.aBN;
        if (C14292d.aDr) {
            C14292d.m65880c(this, "the connection has been completed(%d): [%d, %d)  %d", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(j2), Long.valueOf(this.aBi.getTotal()));
        }
        if (!this.aBs) {
            synchronized (this.aBq) {
                this.aBq.remove(runnableC14278c);
            }
        } else {
            if (j == 0 || j2 == this.aBi.getTotal()) {
                return;
            }
            C14292d.m65877a(this, "the single task not completed corrected(%d, %d != %d) for task(%d)", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(this.aBi.getTotal()), Integer.valueOf(this.aBi.getId()));
        }
    }

    @Override // com.kwad.framework.filedownloader.download.InterfaceC14281f
    /* JADX INFO: renamed from: a */
    public final boolean mo65769a(Exception exc) {
        if (exc instanceof FileDownloadHttpException) {
            int code = ((FileDownloadHttpException) exc).getCode();
            if (this.aBs && code == 416 && !this.aBn) {
                C14294f.m65894E(this.aBi.getTargetFilePath(), this.aBi.m65722Cp());
                this.aBn = true;
                return true;
            }
        }
        return this.aBo > 0 && !(exc instanceof FileDownloadGiveUpRetryException);
    }

    @Override // com.kwad.framework.filedownloader.download.InterfaceC14281f
    /* JADX INFO: renamed from: b */
    public final void mo65770b(Exception exc) {
        this.aBy = true;
        this.aBz = exc;
        if (this.f59548nJ) {
            if (C14292d.aDr) {
                C14292d.m65880c(this, "the task[%d] has already been paused, so pass the error callback", Integer.valueOf(this.aBi.getId()));
            }
        } else {
            for (RunnableC14278c runnableC14278c : (ArrayList) this.aBq.clone()) {
                if (runnableC14278c != null) {
                    runnableC14278c.m65796Bw();
                }
            }
        }
    }

    @Override // com.kwad.framework.filedownloader.download.InterfaceC14281f
    /* JADX INFO: renamed from: a */
    public final void mo65768a(Exception exc, long j) {
        if (this.f59548nJ) {
            if (C14292d.aDr) {
                C14292d.m65880c(this, "the task[%d] has already been paused, so pass the retry callback", Integer.valueOf(this.aBi.getId()));
            }
        } else {
            int i = this.aBo;
            int i2 = i - 1;
            this.aBo = i2;
            if (i < 0) {
                C14292d.m65877a(this, "valid retry times is less than 0(%d) for download task(%d)", Integer.valueOf(i2), Integer.valueOf(this.aBi.getId()));
            }
            this.aBg.m65826a(exc, this.aBo, j);
        }
    }

    @Override // com.kwad.framework.filedownloader.download.InterfaceC14281f
    /* JADX INFO: renamed from: Cm */
    public final void mo65765Cm() {
        this.aBd.mo65630b(this.aBi.getId(), this.aBi.m65720CX());
    }

    /* JADX INFO: renamed from: Cn */
    private void m65755Cn() {
        if (this.aBl && !C14294f.m65913cq(C12995g.f54641b)) {
            throw new FileDownloadGiveUpRetryException(C14294f.m65906c("Task[%d] can't start the download runnable, because this task require wifi, but user application nor current process has %s, so we can't check whether the network type connection.", Integer.valueOf(this.aBi.getId()), C12995g.f54641b));
        }
        if (this.aBl && C14294f.m65892DE()) {
            throw new FileDownloadNetworkPolicyException();
        }
    }

    /* JADX INFO: renamed from: Co */
    private void m65756Co() throws RetryDirectly, DiscardSafely {
        int id = this.aBi.getId();
        if (this.aBi.m65716AB()) {
            String targetFilePath = this.aBi.getTargetFilePath();
            int iM65888D = C14294f.m65888D(this.aBi.getUrl(), targetFilePath);
            if (C14291c.m65870a(id, targetFilePath, this.aBk, false)) {
                this.aBd.mo65637cF(id);
                this.aBd.mo65636cE(id);
                throw new DiscardSafely();
            }
            C14272c c14272cMo65634cC = this.aBd.mo65634cC(iM65888D);
            if (c14272cMo65634cC != null) {
                if (C14291c.m65869a(id, c14272cMo65634cC, this.aBm, false)) {
                    this.aBd.mo65637cF(id);
                    this.aBd.mo65636cE(id);
                    throw new DiscardSafely();
                }
                List<C14270a> listMo65635cD = this.aBd.mo65635cD(iM65888D);
                this.aBd.mo65637cF(iM65888D);
                this.aBd.mo65636cE(iM65888D);
                C14294f.m65917cu(this.aBi.getTargetFilePath());
                if (C14294f.m65903b(iM65888D, c14272cMo65634cC)) {
                    this.aBi.m65725af(c14272cMo65634cC.m65720CX());
                    this.aBi.m65727ah(c14272cMo65634cC.getTotal());
                    this.aBi.m65729cg(c14272cMo65634cC.m65721CY());
                    this.aBi.m65728cV(c14272cMo65634cC.m65723Da());
                    this.aBd.mo65631b(this.aBi);
                    if (listMo65635cD != null) {
                        for (C14270a c14270a : listMo65635cD) {
                            c14270a.setId(id);
                            this.aBd.mo65629a(c14270a);
                        }
                    }
                    throw new RetryDirectly();
                }
            }
            if (C14291c.m65868a(id, this.aBi.m65720CX(), this.aBi.m65722Cp(), targetFilePath, this.aBm)) {
                this.aBd.mo65637cF(id);
                this.aBd.mo65636cE(id);
                throw new DiscardSafely();
            }
        }
    }

    public final int getId() {
        return this.aBi.getId();
    }

    public final boolean isAlive() {
        return this.aBx.get() || this.aBg.isAlive();
    }

    /* JADX INFO: renamed from: Cp */
    public final String m65766Cp() {
        return this.aBi.m65722Cp();
    }

    public class RetryDirectly extends Throwable {
        private static final long serialVersionUID = -4127585119566978768L;

        public RetryDirectly() {
        }
    }

    public class DiscardSafely extends Throwable {
        private static final long serialVersionUID = 4243896780616180062L;

        public DiscardSafely() {
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.download.DownloadLaunchRunnable$a */
    public static class C14275a {
        private C14271b aAP;
        private Integer aBF;
        private Integer aBG;
        private Boolean aBH;
        private Boolean aBI;
        private Integer aBJ;
        private C14272c aBi;
        private InterfaceC14333y aBm;

        /* JADX INFO: renamed from: e */
        public final C14275a m65776e(C14272c c14272c) {
            this.aBi = c14272c;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final C14275a m65773b(C14271b c14271b) {
            this.aAP = c14271b;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C14275a m65772a(InterfaceC14333y interfaceC14333y) {
            this.aBm = interfaceC14333y;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final C14275a m65777f(Integer num) {
            this.aBF = num;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final C14275a m65778g(Integer num) {
            this.aBG = num;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final C14275a m65774b(Boolean bool) {
            this.aBH = bool;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final C14275a m65775c(Boolean bool) {
            this.aBI = bool;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public final C14275a m65779h(Integer num) {
            this.aBJ = num;
            return this;
        }

        /* JADX INFO: renamed from: Cq */
        public final DownloadLaunchRunnable m65771Cq() {
            if (this.aBi == null || this.aBm == null || this.aBF == null || this.aBG == null || this.aBH == null || this.aBI == null || this.aBJ == null) {
                throw new IllegalArgumentException();
            }
            return new DownloadLaunchRunnable(this.aBi, this.aAP, this.aBm, this.aBF.intValue(), this.aBG.intValue(), this.aBH.booleanValue(), this.aBI.booleanValue(), this.aBJ.intValue(), (byte) 0);
        }
    }
}
