package com.meishu.sdk.platform.huawei.paster;

import com.huawei.hms.ads.instreamad.InstreamView;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.AbstractC15902a;
import com.meishu.sdk.core.p1175ad.paster.PasterAd;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;

/* JADX INFO: loaded from: classes5.dex */
public class HWPasterAd extends AbstractC15902a implements PasterAd {
    private InterfaceC15986d adWrapper;
    private InstreamView instreamView;

    public HWPasterAd(InterfaceC15986d interfaceC15986d, InstreamView instreamView) {
        super(interfaceC15986d, "HW");
        this.adWrapper = interfaceC15986d;
        this.instreamView = instreamView;
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void destroy() {
        InstreamView instreamView = this.instreamView;
        if (instreamView != null) {
            instreamView.destroy();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public long getCurrentPosition() {
        return 0L;
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public long getDuration() {
        return 0L;
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void mute() {
        InstreamView instreamView = this.instreamView;
        if (instreamView != null) {
            instreamView.mute();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void onPause() {
        InstreamView instreamView = this.instreamView;
        if (instreamView != null) {
            instreamView.pause();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void onResume() {
        InstreamView instreamView = this.instreamView;
        if (instreamView != null) {
            instreamView.play();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void pause() {
        InstreamView instreamView = this.instreamView;
        if (instreamView != null) {
            instreamView.pause();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void replay() {
        InstreamView instreamView = this.instreamView;
        if (instreamView != null) {
            instreamView.play();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void resume() {
        InstreamView instreamView = this.instreamView;
        if (instreamView != null) {
            instreamView.play();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void setOnPreparedListener(NormalMediaView.InterfaceC16227d interfaceC16227d) {
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void start() {
        try {
            C16110p1.m71953b(this.adWrapper.getSdkAdInfo().getEventUrl());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        InstreamView instreamView = this.instreamView;
        if (instreamView != null) {
            instreamView.play();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void unmute() {
        InstreamView instreamView = this.instreamView;
        if (instreamView != null) {
            instreamView.unmute();
        }
    }
}
