package com.kwad.components.core.pfmonitor.model;

import com.kwad.components.core.pfmonitor.C13900d;
import com.kwad.sdk.core.p1107d.C14994c;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.pfmonitor.model.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13903c {
    private C13905e aiq;
    private final List<C13904d> air;
    private List<C13904d> ais;
    private final long ait;
    private final int aiu;
    private final int aiv;

    public C13903c(List<C13904d> list, List<C13904d> list2) {
        this.air = new ArrayList(list);
        this.ais = list2;
        this.ait = m64481t(list);
        this.aiu = m64480b(list, false);
        this.aiv = m64480b(list, true);
    }

    /* JADX INFO: renamed from: a */
    public final void m64482a(C13905e c13905e) {
        this.aiq = c13905e;
    }

    /* JADX INFO: renamed from: t */
    private static long m64481t(List<C13904d> list) {
        long length = 0;
        for (C13904d c13904d : list) {
            if (!c13904d.getFile().isDirectory()) {
                length += c13904d.getFile().length();
            }
        }
        return length;
    }

    /* JADX INFO: renamed from: b */
    private static int m64480b(List<C13904d> list, boolean z) {
        int i = 0;
        for (C13904d c13904d : list) {
            if ((z && c13904d.isDirectory()) || (!z && !c13904d.isDirectory())) {
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: vt */
    public final C13906f m64483vt() {
        C13906f c13906f = new C13906f();
        c13906f.aim = this.aiq.m64491vw();
        c13906f.aiz = this.aiq.m64490vv();
        c13906f.aiA = this.ait;
        return c13906f;
    }

    /* JADX INFO: renamed from: vu */
    public final List<C13906f> m64484vu() {
        ArrayList arrayList = new ArrayList();
        for (C13904d c13904d : this.ais) {
            try {
                C13906f c13906f = new C13906f();
                c13906f.aim = c13904d.getFileName();
                c13906f.aiz = c13904d.getFile().getAbsolutePath();
                c13906f.aiA = c13904d.getFile().length();
                arrayList.add(c13906f);
            } catch (Exception e) {
                C14994c.printStackTraceOnly(e);
            }
        }
        return arrayList;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScanResult{targetPath='");
        sb.append(this.aiq.m64490vv());
        sb.append(DinamicTokenizer.TokenSQ);
        sb.append(", totalSize=");
        sb.append(this.ait);
        sb.append(", totalSizeFormat=");
        sb.append(C13900d.m64473P(this.ait));
        sb.append(", fileCount=");
        sb.append(this.aiu);
        sb.append(", bigFilesCount=");
        List<C13904d> list = this.ais;
        sb.append(list == null ? 0 : list.size());
        sb.append(", directoryCount=");
        sb.append(this.aiv);
        sb.append(DinamicTokenizer.TokenRBR);
        return sb.toString();
    }
}
