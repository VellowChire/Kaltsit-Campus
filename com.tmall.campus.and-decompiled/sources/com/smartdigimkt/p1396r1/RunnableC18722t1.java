package com.smartdigimkt.p1396r1;

import com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.t1 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18722t1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseShakeView f68715a;

    public RunnableC18722t1(BaseShakeView baseShakeView) {
        this.f68715a = baseShakeView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int width = (int) (((double) this.f68715a.f69138a.getWidth()) * 0.5d);
        int height = (int) (((double) this.f68715a.f69138a.getHeight()) * 0.5d);
        this.f68715a.f69138a.setPivotX(width);
        this.f68715a.f69138a.setPivotY(height);
    }
}
