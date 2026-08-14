package com.byazt.p734w;

import androidx.annotation.NonNull;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.w.lg */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 80, 68})
public class C10391lg {
    /* JADX INFO: renamed from: vf */
    public static long m50721vf(@NonNull List<C10386g> list) {
        int size = list.size();
        long jM50656i = 0;
        for (int i = 0; i < size; i++) {
            C10386g c10386g = list.get(i);
            if (c10386g.m50658t() > jM50656i) {
                break;
            }
            if (c10386g.m50656i() > jM50656i) {
                jM50656i = c10386g.m50656i();
            }
        }
        return jM50656i;
    }

    /* JADX INFO: renamed from: a */
    public static long m50720a(@NonNull List<C10386g> list) {
        long jM50658t;
        long jM50652dt;
        long j = 0;
        loop0: while (true) {
            jM50658t = -1;
            jM50652dt = -1;
            for (C10386g c10386g : list) {
                if (jM50658t == -1) {
                    if (c10386g.m50660vf() > 0) {
                        jM50658t = c10386g.m50658t();
                        jM50652dt = c10386g.m50652dt();
                    }
                } else if (c10386g.m50658t() > jM50652dt) {
                    j += jM50652dt - jM50658t;
                    if (c10386g.m50660vf() > 0) {
                        jM50658t = c10386g.m50658t();
                        jM50652dt = c10386g.m50652dt();
                    }
                } else if (c10386g.m50652dt() > jM50652dt) {
                    jM50652dt = c10386g.m50652dt();
                }
            }
        }
        return (jM50658t < 0 || jM50652dt <= jM50658t) ? j : j + (jM50652dt - jM50658t);
    }
}
