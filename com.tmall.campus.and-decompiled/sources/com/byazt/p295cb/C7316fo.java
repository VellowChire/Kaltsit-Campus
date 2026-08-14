package com.byazt.p295cb;

import com.byazt.p259aj.DownloadShortInfo;
import com.byazt.p425hx.C8187vf;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.cb.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2, 88})
public class C7316fo {
    /* JADX INFO: renamed from: vf */
    public static int m30701vf(int i, int i2) {
        return (i2 <= 0 || i2 >= 100 || !m30704vf(i)) ? i2 : (int) (Math.sqrt(i2) * 10.0d);
    }

    /* JADX INFO: renamed from: vf */
    public static long m30702vf(int i, long j, long j2) {
        if (!m30704vf(i)) {
            return j;
        }
        if (j <= 0) {
            return 0L;
        }
        return j2 <= 0 ? j : (j2 * ((long) m30701vf(i, (int) ((j * 100) / j2)))) / 100;
    }

    /* JADX INFO: renamed from: vf */
    public static DownloadShortInfo m30703vf(DownloadShortInfo downloadShortInfo) {
        if (downloadShortInfo != null && m30704vf((int) downloadShortInfo.f28243id)) {
            downloadShortInfo.currentBytes = m30702vf((int) downloadShortInfo.f28243id, downloadShortInfo.currentBytes, downloadShortInfo.totalBytes);
        }
        return downloadShortInfo;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m30704vf(int i) {
        return C8187vf.m37102vf(i).m37116vf("pause_optimise_pretend_download_percent_switch", 0) == 1 && C8187vf.m37102vf(i).m37116vf("pause_optimise_switch", 0) == 1;
    }
}
