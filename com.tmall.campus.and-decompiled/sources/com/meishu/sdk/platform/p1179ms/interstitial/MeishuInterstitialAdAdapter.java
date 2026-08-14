package com.meishu.sdk.platform.p1179ms.interstitial;

import android.app.Activity;
import android.os.SystemClock;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.loader.InteractionListener;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.p1175ad.interstitial.InterfaceC15919b;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd;
import com.meishu.sdk.core.utils.C16062a;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.ResultBean;
import com.meishu.sdk.meishu_ad.interstitial.C16207c;
import com.meishu.sdk.meishu_ad.interstitial.InterfaceC16205a;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class MeishuInterstitialAdAdapter extends InterstitialAd {
    private InterfaceC15919b apiAdListener;
    private C16207c interstitialAd;

    public MeishuInterstitialAdAdapter(C16207c c16207c, InterfaceC15919b interfaceC15919b) {
        super(null, "MS");
        this.interstitialAd = c16207c;
        this.apiAdListener = interfaceC15919b;
    }

    public InterfaceC15919b getAdListener() {
        return this.apiAdListener;
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public ResultBean getData() {
        ResultBean resultBean = new ResultBean();
        resultBean.setCid(this.interstitialAd.mo72070a().getCid());
        resultBean.setCat(this.interstitialAd.mo72070a().getCat());
        resultBean.setAderId(this.interstitialAd.mo72070a().getAder_id());
        resultBean.setFromId(this.interstitialAd.mo72070a().getFromId());
        resultBean.setDrawing(this.interstitialAd.mo72070a().getDrawing());
        resultBean.setPid(this.interstitialAd.mo72070a().getPosId());
        resultBean.setReqId(this.interstitialAd.mo72070a().getReq_id());
        resultBean.setPrice(this.interstitialAd.mo72070a().getEcpm());
        resultBean.setEcpm(this.interstitialAd.mo72070a().getEcpm() + "");
        resultBean.setS_code(this.interstitialAd.mo72070a().getS_code());
        resultBean.setS_ext(this.interstitialAd.mo72070a().getS_ext());
        resultBean.setSdkName("MS");
        resultBean.setAdInfo(C16062a.m71810a((BaseAdSlot) this.interstitialAd.mo72070a()));
        return resultBean;
    }

    public String getDeepLink() {
        if (C16062a.m71812a(this.interstitialAd.mo72070a().getAder_id())) {
            return this.interstitialAd.mo72070a().getDeep_link();
        }
        return null;
    }

    public String[] getImgUrls() {
        if (C16062a.m71812a(this.interstitialAd.mo72070a().getAder_id())) {
            return this.interstitialAd.mo72070a().getImageUrls();
        }
        return null;
    }

    public boolean getIsOperationContent() {
        return C16062a.m71812a(this.interstitialAd.mo72070a().getAder_id());
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public boolean isAdValid() {
        try {
            int expire_timestamp = this.interstitialAd.mo72070a().getExpire_timestamp();
            return SystemClock.uptimeMillis() - this.interstitialAd.mo72070a().getLoadedTime() < (expire_timestamp <= 0 ? 1740000L : (long) (expire_timestamp * 1000));
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.s2s.ISBidding
    public void sendLossNotification(Map map) {
        C16063a0.m71816a(AdSdk.getContext(), this.interstitialAd.mo72070a().getLossUrl(), (Map<String, Object>) map);
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.s2s.ISBidding
    public void sendWinNotification(Map map) {
        C16063a0.m71826b(AdSdk.getContext(), this.interstitialAd.mo72070a().getWinUrl(), map);
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public void setInteractionListener(InteractionListener interactionListener) {
        super.setInteractionListener(interactionListener);
        C16207c c16207c = this.interstitialAd;
        if (c16207c != null) {
            c16207c.setInteractionListener(interactionListener);
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd
    public void showAd() {
        C16207c c16207c = this.interstitialAd;
        if (c16207c != null) {
            try {
                c16207c.m72071a((Activity) c16207c.f60545a.getContext());
            } catch (Throwable th) {
                InterfaceC16205a interfaceC16205a = c16207c.f60546b;
                if (interfaceC16205a != null) {
                    ((C16478a) interfaceC16205a).onAdRenderFail("插屏渲染失败,showAd", ErrorCodeUtil.RES_LOAD_ERROR.intValue());
                }
                th.printStackTrace();
            }
            if (this.interstitialAd.mo72070a() != null) {
                C16110p1.m71953b(this.interstitialAd.mo72070a().getEventUrl());
            }
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd
    public void showAd(Activity activity) {
        C16207c c16207c = this.interstitialAd;
        if (c16207c != null) {
            try {
                c16207c.m72071a(activity);
            } catch (Throwable th) {
                if (c16207c.f60546b != null) {
                    ((C16478a) c16207c.f60546b).onAdRenderFail("插屏渲染失败,showAd", ErrorCodeUtil.RES_LOAD_ERROR.intValue());
                }
                th.printStackTrace();
            }
            if (this.interstitialAd.mo72070a() != null) {
                C16110p1.m71953b(this.interstitialAd.mo72070a().getEventUrl());
            }
        }
    }
}
