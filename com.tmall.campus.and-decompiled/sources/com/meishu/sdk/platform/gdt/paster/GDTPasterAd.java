package com.meishu.sdk.platform.gdt.paster;

import android.view.View;
import com.meishu.sdk.core.loader.InteractionListener;
import com.meishu.sdk.core.p1175ad.AbstractC15902a;
import com.meishu.sdk.core.p1175ad.TouchData;
import com.meishu.sdk.core.p1175ad.paster.PasterAd;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData;

/* JADX INFO: loaded from: classes5.dex */
public class GDTPasterAd extends AbstractC15902a implements PasterAd {
    private InteractionListener interactionListener;
    private NativeUnifiedADData nativeUnifiedADData;

    public GDTPasterAd(NativeUnifiedADData nativeUnifiedADData) {
        super(null, "GDT");
        this.nativeUnifiedADData = nativeUnifiedADData;
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void destroy() {
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public View getAdView() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public long getCurrentPosition() {
        return 0L;
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public long getDuration() {
        return this.nativeUnifiedADData.getVideoDuration();
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public InteractionListener getInteractionListener() {
        return this.interactionListener;
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a
    public Object getSdkAd() {
        return this.nativeUnifiedADData;
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public TouchData getTouchData() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void mute() {
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void onPause() {
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void onResume() {
        this.nativeUnifiedADData.resume();
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void pause() {
        this.nativeUnifiedADData.pauseVideo();
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void replay() {
        this.nativeUnifiedADData.startVideo();
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void resume() {
        this.nativeUnifiedADData.resumeVideo();
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public void setAdView(View view) {
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public void setInteractionListener(InteractionListener interactionListener) {
        this.interactionListener = interactionListener;
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void setOnPreparedListener(NormalMediaView.InterfaceC16227d interfaceC16227d) {
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void start() {
        this.nativeUnifiedADData.startVideo();
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.PasterAd
    public void unmute() {
    }
}
