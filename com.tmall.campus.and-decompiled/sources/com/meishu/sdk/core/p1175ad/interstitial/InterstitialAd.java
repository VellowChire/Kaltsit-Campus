package com.meishu.sdk.core.p1175ad.interstitial;

import android.app.Activity;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.AbstractC15902a;
import com.meishu.sdk.core.utils.C16110p1;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class InterstitialAd extends AbstractC15902a implements Serializable {
    private InterfaceC15986d adWrapper;

    public InterstitialAd(InterfaceC15986d interfaceC15986d, String str) {
        super(interfaceC15986d, str);
        this.adWrapper = interfaceC15986d;
    }

    public void showAd() {
        InterfaceC15986d interfaceC15986d = this.adWrapper;
        if (interfaceC15986d == null || interfaceC15986d.getSdkAdInfo() == null) {
            return;
        }
        C16110p1.m71953b(this.adWrapper.getSdkAdInfo().getEventUrl());
    }

    public void showAd(Activity activity) {
        InterfaceC15986d interfaceC15986d = this.adWrapper;
        if (interfaceC15986d == null || interfaceC15986d.getSdkAdInfo() == null) {
            return;
        }
        C16110p1.m71953b(this.adWrapper.getSdkAdInfo().getEventUrl());
    }
}
