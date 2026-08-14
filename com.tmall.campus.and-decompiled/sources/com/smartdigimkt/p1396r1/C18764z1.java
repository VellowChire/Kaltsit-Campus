package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1429w3.C19178f;
import com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.smartdigimkt.r1.z1 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18764z1 extends TimerTask {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseSplashATView f68760a;

    public C18764z1(BaseSplashATView baseSplashATView) {
        this.f68760a = baseSplashATView;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        BaseSplashATView baseSplashATView = this.f68760a;
        C19178f c19178f = baseSplashATView.f69158K;
        if (baseSplashATView.getParent() != null && c19178f != null) {
            Object parent = baseSplashATView.getParent();
            if ((parent instanceof View) && c19178f.m78110a((View) parent, baseSplashATView, 80, 0) && !AbstractC19107d.f70386a) {
                this.f68760a.post(new RunnableC18757y1(this));
                if (this.f68760a.f69167T.compareAndSet(3, 2)) {
                    this.f68760a.mo77722a(110);
                    return;
                }
                return;
            }
        }
        if (this.f68760a.f69167T.compareAndSet(2, 3)) {
            this.f68760a.mo77722a(111);
        }
    }
}
