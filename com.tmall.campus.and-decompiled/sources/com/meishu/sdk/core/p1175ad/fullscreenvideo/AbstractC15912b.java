package com.meishu.sdk.core.p1175ad.fullscreenvideo;

import android.app.Activity;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.AbstractC15902a;
import com.meishu.sdk.core.utils.C16110p1;

/* JADX INFO: renamed from: com.meishu.sdk.core.ad.fullscreenvideo.b */
/* JADX INFO: compiled from: FullScreenVideoAd.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15912b extends AbstractC15902a implements IFullScreenVideoAd {
    private InterfaceC15986d adWrapper;

    public AbstractC15912b(InterfaceC15986d interfaceC15986d, String str) {
        super(interfaceC15986d, str);
        this.adWrapper = interfaceC15986d;
    }

    @Override // com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenVideoAd
    public void showAd() {
        InterfaceC15986d interfaceC15986d = this.adWrapper;
        if (interfaceC15986d == null || interfaceC15986d.getSdkAdInfo() == null) {
            return;
        }
        C16110p1.m71953b(this.adWrapper.getSdkAdInfo().getEventUrl());
    }

    @Override // com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenVideoAd
    public void showAd(Activity activity) {
        InterfaceC15986d interfaceC15986d = this.adWrapper;
        if (interfaceC15986d == null || interfaceC15986d.getSdkAdInfo() == null) {
            return;
        }
        C16110p1.m71953b(this.adWrapper.getSdkAdInfo().getEventUrl());
    }
}
