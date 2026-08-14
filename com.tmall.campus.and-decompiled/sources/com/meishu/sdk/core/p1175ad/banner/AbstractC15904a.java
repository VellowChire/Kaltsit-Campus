package com.meishu.sdk.core.p1175ad.banner;

import android.app.Activity;
import android.view.ViewGroup;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.AbstractC15902a;
import com.meishu.sdk.core.utils.C16110p1;

/* JADX INFO: renamed from: com.meishu.sdk.core.ad.banner.a */
/* JADX INFO: compiled from: BannerAd.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15904a extends AbstractC15902a implements IBannerAd {
    private InterfaceC15986d adWrapper;

    public AbstractC15904a(InterfaceC15986d interfaceC15986d, String str) {
        super(interfaceC15986d, str);
        this.adWrapper = interfaceC15986d;
    }

    @Override // com.meishu.sdk.core.p1175ad.banner.IBannerAd
    public void setCloseButtonVisible(boolean z) {
    }

    @Override // com.meishu.sdk.core.p1175ad.banner.IBannerAd
    public void setWidthAndHeight(int i, int i2) {
    }

    @Override // com.meishu.sdk.core.p1175ad.banner.IBannerAd
    public void showAd(ViewGroup viewGroup) {
        InterfaceC15986d interfaceC15986d = this.adWrapper;
        if (interfaceC15986d == null || interfaceC15986d.getSdkAdInfo() == null) {
            return;
        }
        C16110p1.m71953b(this.adWrapper.getSdkAdInfo().getEventUrl());
    }

    @Override // com.meishu.sdk.core.p1175ad.banner.IBannerAd
    public void showAd(Activity activity, ViewGroup viewGroup) {
        InterfaceC15986d interfaceC15986d = this.adWrapper;
        if (interfaceC15986d == null || interfaceC15986d.getSdkAdInfo() == null) {
            return;
        }
        C16110p1.m71953b(this.adWrapper.getSdkAdInfo().getEventUrl());
    }
}
