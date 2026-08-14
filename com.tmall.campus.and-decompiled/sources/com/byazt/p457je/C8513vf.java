package com.byazt.p457je;

import android.os.SystemClock;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p791yk.C10923w;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.je.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 936, 16})
public class C8513vf {
    /* JADX INFO: renamed from: vf */
    public static void m39017vf(C10127a c10127a, List<AbstractC10288t> list, boolean z) {
        if (c10127a == null) {
            return;
        }
        AbstractC10288t abstractC10288tM39016vf = m39016vf(list);
        if (c10127a.m49379po()) {
            return;
        }
        c10127a.m49387t(SystemClock.elapsedRealtime());
        C10923w.m53324vf(abstractC10288tM39016vf, c10127a.m49378p(), c10127a.m49381qa(), c10127a.m49362fj() - c10127a.m49409xj(), c10127a.m49352ab().f43696vf, !c10127a.m49408ww(), list != null ? list.size() : 0, c10127a.m49352ab().f43694i, z);
        c10127a.m49367i(true);
    }

    /* JADX INFO: renamed from: vf */
    private static AbstractC10288t m39016vf(List<AbstractC10288t> list) {
        AbstractC10288t abstractC10288t = null;
        if (list != null && list.size() != 0) {
            for (AbstractC10288t abstractC10288t2 : list) {
                if (abstractC10288t == null || abstractC10288t2.getFillTime() < abstractC10288t.getFillTime()) {
                    abstractC10288t = abstractC10288t2;
                }
            }
        }
        return abstractC10288t;
    }
}
