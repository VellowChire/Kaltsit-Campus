package com.smartdigimkt.p1396r1;

import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.k1 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18654k1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseShakeView f68620a;

    public RunnableC18654k1(BaseShakeView baseShakeView) {
        this.f68620a = baseShakeView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iMin;
        try {
            iMin = Math.min(this.f68620a.getResources().getDisplayMetrics().widthPixels, this.f68620a.getResources().getDisplayMetrics().heightPixels) / 2;
        } catch (Throwable unused) {
            iMin = 0;
        }
        BaseShakeView baseShakeView = this.f68620a;
        baseShakeView.f69147j = C18478m.m77456a(baseShakeView.getContext()).m77462b(new C18480o(3, this.f68620a.f69143f), iMin, iMin);
        BaseShakeView baseShakeView2 = this.f68620a;
        baseShakeView2.getClass();
        C19202e.m78157a().m78162a(new RunnableC18662l1(baseShakeView2));
    }
}
