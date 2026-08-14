package com.byazt.p278bf;

import com.byazt.p271az.C7088k;
import com.byazt.p399gv.C8075y;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p817zn.C11144vf;

/* JADX INFO: renamed from: com.byazt.bf.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 583, 63})
public class C7170a implements C11144vf.a {
    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppBackground() {
    }

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppExit() {
    }

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppStart() {
    }

    private C7170a() {
        C11144vf c11144vfM44932t = C9420y.m44864qa().m44932t();
        if (c11144vfM44932t != null) {
            c11144vfM44932t.m54668vf(this);
        }
    }

    /* JADX INFO: renamed from: com.byazt.bf.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 583, 108})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C7170a f29940vf = new C7170a();
    }

    /* JADX INFO: renamed from: vf */
    public static C7170a m29362vf() {
        return vf.f29940vf;
    }

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppForeground() {
        C8075y.m36204vf(new AbstractRunnableC10183mj("dl_work") { // from class: com.byazt.bf.a.1
            @Override // java.lang.Runnable
            public void run() {
                C9420y.m44864qa().m44948vf(C7172g.m29373vf((C7088k) null, true));
            }
        });
    }
}
