package com.smartdigimkt.p1330g2;

import android.widget.RelativeLayout;
import com.smartdigimkt.p1396r1.C18702q2;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask.CountDownSkipIncentiveTaskView;
import com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask.QAIncentiveTaskView;

/* JADX INFO: renamed from: com.smartdigimkt.g2.l */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17962l implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17964n f66482a;

    public RunnableC17962l(C17964n c17964n) {
        this.f66482a = c17964n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C19221d c19221d;
        C17964n c17964n = this.f66482a;
        int i = c17964n.f66465c.f66605r.f66897i1;
        c17964n.f66489n = i;
        if (i == 2) {
            c17964n.f66485j = new QAIncentiveTaskView(c17964n.f66463a);
        } else if (i == 3) {
            c17964n.f66485j = new CountDownSkipIncentiveTaskView(c17964n.f66463a);
        }
        if (c17964n.f66485j != null) {
            c17964n.f66487l = System.currentTimeMillis();
            c17964n.f66485j.initSetting(c17964n.f66464b, c17964n.f66465c.f66605r, c17964n.f66486k, new C17963m(c17964n));
            if (c17964n.f66468f != null) {
                c17964n.f66468f.addView(c17964n.f66485j, new RelativeLayout.LayoutParams(-1, -1));
                InterfaceC17953e interfaceC17953e = c17964n.f66470h;
                if (!(interfaceC17953e instanceof C18702q2) || (c19221d = ((C18702q2) interfaceC17953e).f68684a.f69050n) == null) {
                    return;
                }
                c19221d.f70829r = false;
                c19221d.m78202b();
            }
        }
    }
}
