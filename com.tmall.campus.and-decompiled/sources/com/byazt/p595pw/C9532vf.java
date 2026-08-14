package com.byazt.p595pw;

import android.os.SystemClock;
import com.anythink.core.common.p117d.C4559i;
import com.byazt.p378fv.AbstractC7890cz;
import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.InterfaceC7893g;
import com.byazt.p675tg.InterfaceC10114vf;
import com.huawei.hms.utils.FileUtil;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.pw.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 34, 16})
public class C9532vf {

    /* JADX INFO: renamed from: a */
    public static volatile String f42811a = "0";

    /* JADX INFO: renamed from: vf */
    public static volatile long f42812vf;

    /* JADX INFO: renamed from: vf */
    public static String m45682vf() {
        if (System.currentTimeMillis() - f42812vf < C4559i.l.f11439a) {
            return f42811a;
        }
        return "0";
    }

    /* JADX INFO: renamed from: com.byazt.pw.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 34, 303})
    public static class vf implements InterfaceC7893g {
        @Override // com.byazt.p378fv.InterfaceC7893g
        /* JADX INFO: renamed from: vf */
        public AbstractC7901qa mo29013vf(InterfaceC7893g.vf vfVar) throws IOException {
            AbstractC7890cz abstractC7890czMo34997w;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            AbstractC7894h abstractC7894hMo34909vf = vfVar.mo34909vf();
            AbstractC7901qa abstractC7901qaMo34910vf = vfVar.mo34910vf(abstractC7894hMo34909vf);
            if (!"GET".equalsIgnoreCase(abstractC7894hMo34909vf.mo34915t()) || (abstractC7890czMo34997w = abstractC7901qaMo34910vf.mo34997w()) == null) {
                return abstractC7901qaMo34910vf;
            }
            long jMo34899vf = abstractC7890czMo34997w.mo34899vf();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            if (jElapsedRealtime2 > 0 && jMo34899vf > FileUtil.LOCAL_REPORT_FILE_MAX_SIZE) {
                String unused = C9532vf.f42811a = String.format("%.2f", Double.valueOf(((jMo34899vf / 1024.0d) / jElapsedRealtime2) * 1000.0d));
                long unused2 = C9532vf.f42812vf = System.currentTimeMillis();
                String unused3 = C9532vf.f42811a;
            }
            return abstractC7901qaMo34910vf;
        }
    }
}
