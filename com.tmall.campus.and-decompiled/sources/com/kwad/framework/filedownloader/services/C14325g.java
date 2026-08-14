package com.kwad.framework.filedownloader.services;

import android.text.TextUtils;
import com.kwad.framework.filedownloader.InterfaceC14333y;
import com.kwad.framework.filedownloader.download.C14277b;
import com.kwad.framework.filedownloader.download.DownloadLaunchRunnable;
import com.kwad.framework.filedownloader.p1064b.InterfaceC14261a;
import com.kwad.framework.filedownloader.p1066d.C14270a;
import com.kwad.framework.filedownloader.p1066d.C14271b;
import com.kwad.framework.filedownloader.p1066d.C14272c;
import com.kwad.framework.filedownloader.p1066d.C14273d;
import com.kwad.framework.filedownloader.p1068f.C14291c;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import com.kwad.framework.filedownloader.p1068f.C14294f;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.services.g */
/* JADX INFO: loaded from: classes5.dex */
final class C14325g implements InterfaceC14333y {
    private final C14326h aDg = new C14326h(C14277b.m65780Ca().m65788Cd());

    /* JADX INFO: renamed from: Dp */
    private static InterfaceC14261a m66048Dp() {
        return C14277b.m65780Ca().m65787Cc();
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x017f A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:4:0x0009, B:6:0x0010, B:9:0x0026, B:12:0x0037, B:14:0x0045, B:16:0x004f, B:18:0x0053, B:19:0x0066, B:23:0x0074, B:25:0x007a, B:27:0x007e, B:31:0x008f, B:34:0x009c, B:36:0x00a2, B:38:0x00a6, B:43:0x00b9, B:46:0x00c2, B:49:0x00cd, B:51:0x00db, B:53:0x00df, B:55:0x00f0, B:59:0x00fa, B:61:0x0101, B:63:0x0108, B:65:0x010e, B:67:0x0115, B:69:0x011b, B:71:0x0121, B:73:0x0137, B:74:0x013b, B:76:0x0141, B:85:0x017f, B:86:0x0182, B:78:0x0150, B:80:0x015a, B:82:0x0160, B:83:0x0165, B:48:0x00c8, B:33:0x0097), top: B:91:0x0009 }] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m66054b(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, C14271b c14271b, boolean z3) {
        C14272c c14272c;
        List<C14270a> listMo65635cD;
        String strM65897a;
        String strM65909cm;
        try {
            boolean z4 = false;
            if (C14292d.aDr) {
                C14292d.m65880c(this, "request start the task with url(%s) path(%s) isDirectory(%B)", str, str2, Boolean.valueOf(z));
            }
            int iM65919g = C14294f.m65919g(str, str2, z);
            InterfaceC14261a interfaceC14261aM66048Dp = m66048Dp();
            C14272c c14272cMo65634cC = interfaceC14261aM66048Dp.mo65634cC(iM65919g);
            if (z || c14272cMo65634cC != null) {
                c14272c = c14272cMo65634cC;
                listMo65635cD = null;
            } else {
                int iM65919g2 = C14294f.m65919g(str, C14294f.m65911co(str2), true);
                C14272c c14272cMo65634cC2 = interfaceC14261aM66048Dp.mo65634cC(iM65919g2);
                if (c14272cMo65634cC2 == null || !str2.equals(c14272cMo65634cC2.getTargetFilePath())) {
                    listMo65635cD = null;
                } else {
                    if (C14292d.aDr) {
                        C14292d.m65880c(this, "task[%d] find model by dirCaseId[%d]", Integer.valueOf(iM65919g), Integer.valueOf(iM65919g2));
                    }
                    listMo65635cD = interfaceC14261aM66048Dp.mo65635cD(iM65919g2);
                }
                c14272c = c14272cMo65634cC2;
            }
            if (C14291c.m65869a(iM65919g, c14272c, (InterfaceC14333y) this, true)) {
                if (C14292d.aDr) {
                    C14292d.m65880c(this, "has already started download %d", Integer.valueOf(iM65919g));
                }
                return;
            }
            if (c14272c != null) {
                strM65897a = c14272c.getTargetFilePath();
            } else {
                strM65897a = C14294f.m65897a(str2, z, (String) null);
            }
            String str3 = strM65897a;
            if (C14291c.m65870a(iM65919g, str3, z2, true)) {
                if (C14292d.aDr) {
                    C14292d.m65880c(this, "has already completed downloading %d", Integer.valueOf(iM65919g));
                }
                return;
            }
            long jM65720CX = c14272c != null ? c14272c.m65720CX() : 0L;
            if (c14272c != null) {
                strM65909cm = c14272c.m65722Cp();
            } else {
                strM65909cm = C14294f.m65909cm(str3);
            }
            if (C14291c.m65868a(iM65919g, jM65720CX, strM65909cm, str3, this)) {
                if (C14292d.aDr) {
                    C14292d.m65880c(this, "there is an another task with the same target-file-path %d %s", Integer.valueOf(iM65919g), str3);
                    if (c14272c != null) {
                        interfaceC14261aM66048Dp.mo65637cF(iM65919g);
                        interfaceC14261aM66048Dp.mo65636cE(iM65919g);
                    }
                }
                return;
            }
            if (c14272c != null && (c14272c.m65717AH() == -2 || c14272c.m65717AH() == -1 || c14272c.m65717AH() == 1 || c14272c.m65717AH() == 6 || c14272c.m65717AH() == 2)) {
                if (c14272c.getId() != iM65919g) {
                    interfaceC14261aM66048Dp.mo65637cF(c14272c.getId());
                    interfaceC14261aM66048Dp.mo65636cE(c14272c.getId());
                    c14272c.setId(iM65919g);
                    c14272c.m65733d(str2, z);
                    if (listMo65635cD != null) {
                        for (C14270a c14270a : listMo65635cD) {
                            c14270a.setId(iM65919g);
                            interfaceC14261aM66048Dp.mo65629a(c14270a);
                        }
                    }
                } else {
                    if (!TextUtils.equals(str, c14272c.getUrl())) {
                        c14272c.setUrl(str);
                    }
                    if (z4) {
                        interfaceC14261aM66048Dp.mo65631b(c14272c);
                    }
                    this.aDg.m66065a(new DownloadLaunchRunnable.C14275a().m65776e(c14272c).m65773b(c14271b).m65772a(this).m65777f(Integer.valueOf(i2)).m65778g(Integer.valueOf(i)).m65774b(Boolean.valueOf(z2)).m65775c(Boolean.valueOf(z3)).m65779h(Integer.valueOf(i3)).m65771Cq());
                }
            } else {
                if (c14272c == null) {
                    c14272c = new C14272c();
                }
                c14272c.setUrl(str);
                c14272c.m65733d(str2, z);
                c14272c.setId(iM65919g);
                c14272c.m65725af(0L);
                c14272c.m65727ah(0L);
                c14272c.m65732d((byte) 1);
                c14272c.m65728cV(1);
            }
            z4 = true;
            if (z4) {
            }
            this.aDg.m66065a(new DownloadLaunchRunnable.C14275a().m65776e(c14272c).m65773b(c14271b).m65772a(this).m65777f(Integer.valueOf(i2)).m65778g(Integer.valueOf(i)).m65774b(Boolean.valueOf(z2)).m65775c(Boolean.valueOf(z3)).m65779h(Integer.valueOf(i3)).m65771Cq());
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: B */
    public final boolean m66050B(String str, String str2) {
        return m66049da(C14294f.m65888D(str, str2));
    }

    /* JADX INFO: renamed from: da */
    private boolean m66049da(int i) {
        return mo66053a(m66048Dp().mo65634cC(i));
    }

    /* JADX INFO: renamed from: cv */
    public final boolean m66057cv(int i) {
        if (C14292d.aDr) {
            C14292d.m65880c(this, "request pause the task %d", Integer.valueOf(i));
        }
        C14272c c14272cMo65634cC = m66048Dp().mo65634cC(i);
        if (c14272cMo65634cC == null) {
            return false;
        }
        c14272cMo65634cC.m65732d((byte) -2);
        this.aDg.cancel(i);
        return true;
    }

    /* JADX INFO: renamed from: Dq */
    public final void m66052Dq() {
        List<Integer> listM66064Dt = this.aDg.m66064Dt();
        if (C14292d.aDr) {
            C14292d.m65880c(this, "pause all tasks %d", Integer.valueOf(listM66064Dt.size()));
        }
        Iterator<Integer> it = listM66064Dt.iterator();
        while (it.hasNext()) {
            m66057cv(it.next().intValue());
        }
    }

    /* JADX INFO: renamed from: db */
    public final long m66060db(int i) {
        InterfaceC14261a interfaceC14261aM66048Dp = m66048Dp();
        C14272c c14272cMo65634cC = interfaceC14261aM66048Dp.mo65634cC(i);
        if (c14272cMo65634cC == null) {
            return 0L;
        }
        int iM65723Da = c14272cMo65634cC.m65723Da();
        if (iM65723Da <= 1) {
            return c14272cMo65634cC.m65720CX();
        }
        List<C14270a> listMo65635cD = interfaceC14261aM66048Dp.mo65635cD(i);
        if (listMo65635cD == null || listMo65635cD.size() != iM65723Da) {
            return 0L;
        }
        return C14270a.m65704y(listMo65635cD);
    }

    /* JADX INFO: renamed from: cR */
    public final long m66056cR(int i) {
        C14272c c14272cMo65634cC = m66048Dp().mo65634cC(i);
        if (c14272cMo65634cC == null) {
            return 0L;
        }
        return c14272cMo65634cC.getTotal();
    }

    /* JADX INFO: renamed from: cw */
    public final byte m66058cw(int i) {
        C14272c c14272cMo65634cC = m66048Dp().mo65634cC(i);
        if (c14272cMo65634cC == null) {
            return (byte) 0;
        }
        return c14272cMo65634cC.m65717AH();
    }

    public final boolean isIdle() {
        return this.aDg.m66063Ds() <= 0;
    }

    /* JADX INFO: renamed from: cP */
    public final synchronized boolean m66055cP(int i) {
        return this.aDg.m66066cP(i);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14333y
    /* JADX INFO: renamed from: a */
    public final boolean mo66053a(C14272c c14272c) {
        if (c14272c == null) {
            return false;
        }
        boolean zM66067dc = this.aDg.m66067dc(c14272c.getId());
        if (C14273d.m65736cX(c14272c.m65717AH())) {
            if (!zM66067dc) {
                return false;
            }
        } else if (!zM66067dc) {
            C14292d.m65877a(this, "%d status is[%s](not finish) & but not in the pool", Integer.valueOf(c14272c.getId()), Byte.valueOf(c14272c.m65717AH()));
            return false;
        }
        return true;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14333y
    /* JADX INFO: renamed from: p */
    public final int mo66061p(String str, int i) {
        return this.aDg.m66068p(str, i);
    }

    /* JADX INFO: renamed from: cx */
    public final boolean m66059cx(int i) {
        if (i == 0) {
            C14292d.m65881d(this, "The task[%d] id is invalid, can't clear it.", Integer.valueOf(i));
            return false;
        }
        if (m66049da(i)) {
            C14292d.m65881d(this, "The task[%d] is downloading, can't clear it.", Integer.valueOf(i));
            return false;
        }
        InterfaceC14261a interfaceC14261aM66048Dp = m66048Dp();
        interfaceC14261aM66048Dp.mo65637cF(i);
        interfaceC14261aM66048Dp.mo65636cE(i);
        return true;
    }

    /* JADX INFO: renamed from: CH */
    public final void m66051CH() {
        m66048Dp().clear();
    }
}
