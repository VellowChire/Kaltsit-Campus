package com.meishu.sdk.core.p1175ad.splash;

import android.view.ViewGroup;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.AbstractC15902a;
import com.meishu.sdk.core.utils.C16110p1;

/* JADX INFO: renamed from: com.meishu.sdk.core.ad.splash.c */
/* JADX INFO: compiled from: SplashAd.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15937c extends AbstractC15902a implements ISplashAd {
    public ViewGroup adContainer;
    private InterfaceC15986d adWrapper;
    public InterfaceC15935a downloadDialogListener;
    private InterfaceC15936b finishingTouchListener;
    public Integer height;
    private boolean isFinishingTouch;
    public Integer width;

    public AbstractC15937c(InterfaceC15986d interfaceC15986d, String str) {
        super(interfaceC15986d, str);
        this.adWrapper = interfaceC15986d;
    }

    public Integer getHeight() {
        return this.height;
    }

    public boolean getIsFinishingTouch() {
        return this.isFinishingTouch;
    }

    public InterfaceC15936b getSplashFinishingTouchListener() {
        return this.finishingTouchListener;
    }

    public Integer getWidth() {
        return this.width;
    }

    public void setAdContainer(ViewGroup viewGroup) {
        this.adContainer = viewGroup;
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.ISplashAd
    public void setDownloadDialogListener(InterfaceC15935a interfaceC15935a) {
        this.downloadDialogListener = interfaceC15935a;
    }

    public void setHeight(Integer num) {
        this.height = num;
    }

    public void setIsFinishingTouch(boolean z) {
        this.isFinishingTouch = z;
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.ISplashAd
    public void setSplashFinishingTouchListener(InterfaceC15936b interfaceC15936b) {
        this.finishingTouchListener = interfaceC15936b;
    }

    public void setWidth(Integer num) {
        this.width = num;
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.ISplashAd
    public void showAd(ViewGroup viewGroup) {
        InterfaceC15986d interfaceC15986d = this.adWrapper;
        if (interfaceC15986d == null || interfaceC15986d.getSdkAdInfo() == null) {
            return;
        }
        C16110p1.m71953b(this.adWrapper.getSdkAdInfo().getEventUrl());
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.ISplashAd
    public void splashAnimationFinish() {
    }
}
