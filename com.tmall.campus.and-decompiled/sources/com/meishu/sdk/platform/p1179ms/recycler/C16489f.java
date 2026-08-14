package com.meishu.sdk.platform.p1179ms.recycler;

import com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.platform.p1179ms.splash.ShakeResult;
import com.meishu.sdk.platform.p1179ms.splash.ShakeUtil;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.f */
/* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16489f implements ShakeUtil.InterfaceC16509c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f61233a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16492i f61234b;

    public C16489f(C16492i c16492i, long j) {
        this.f61234b = c16492i;
        this.f61233a = j;
    }

    @Override // com.meishu.sdk.platform.p1179ms.splash.ShakeUtil.InterfaceC16509c
    public void onShake(int i, boolean z, int i2, ShakeResult shakeResult) {
        RecylcerAdInteractionListener recylcerAdInteractionListener;
        ShakeUtil.getInstance().m72282a(this.f61234b.f61257i);
        if (this.f61234b.f61249a.mo72070a().getCbc() == 0 && (recylcerAdInteractionListener = this.f61234b.f61252d) != null) {
            recylcerAdInteractionListener.onAdClicked();
        }
        if (shakeResult != null) {
            shakeResult.setTotalTurnTime(System.currentTimeMillis() - this.f61233a);
        }
        this.f61234b.f61249a.mo72070a().setClkActType(i);
        this.f61234b.f61249a.mo72070a().setClkPower(i2);
        this.f61234b.f61249a.mo72070a().setShakeResult(shakeResult);
        C16078f.m71862a(this.f61234b.f61249a, i2 >= 50);
    }
}
