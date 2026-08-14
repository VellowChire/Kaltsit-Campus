package com.kwad.components.p890ad.reward;

import android.app.Activity;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.anythink.network.p221ks.KSATConst;
import com.kwad.components.core.internal.api.C13758c;
import com.kwad.components.core.internal.api.InterfaceC13756a;
import com.kwad.components.core.internal.api.InterfaceC13757b;
import com.kwad.components.core.p1001j.C13764d;
import com.kwad.components.core.video.C14010k;
import com.kwad.components.p890ad.p920i.C13166b;
import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.components.p890ad.reward.p940c.C13264c;
import com.kwad.components.p890ad.reward.p942e.C13280h;
import com.kwad.components.p890ad.reward.page.AdRewardPreviewActivityProxy;
import com.kwad.components.p890ad.reward.retryReward.C13455b;
import com.kwad.components.p890ad.reward.retryReward.C13457d;
import com.kwad.components.p890ad.reward.retryReward.C13458e;
import com.kwad.components.p890ad.reward.retryReward.C13459f;
import com.kwad.sdk.api.KsInnerAd;
import com.kwad.sdk.api.KsRewardVideoAd;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.api.model.KSAdInfoData;
import com.kwad.sdk.commercial.convert.C14477c;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdGlobalConfigInfo;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class KsRewardVideoAdControl implements InterfaceC13756a, KsRewardVideoAd {
    private final AdInfo mAdInfo;

    @NonNull
    private final AdResultData mAdResultData;

    @NonNull
    private final AdTemplate mAdTemplate;

    /* JADX INFO: renamed from: sk */
    private final AdGlobalConfigInfo f56484sk;

    /* JADX INFO: renamed from: sl */
    private C13280h f56485sl;

    /* JADX INFO: renamed from: sm */
    private C13764d f56486sm;

    /* JADX INFO: renamed from: sn */
    private C13458e f56487sn;

    /* JADX INFO: renamed from: so */
    private boolean f56488so;

    /* JADX INFO: renamed from: bz */
    private C13758c f56483bz = new C13758c();
    public int rewardType = 1;

    @Keep
    public void setRewardPlayAgainInteractionListener(KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener) {
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    public final boolean supportPushAd() {
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m60875a(KsRewardVideoAdControl ksRewardVideoAdControl, boolean z) {
        ksRewardVideoAdControl.f56488so = true;
        return true;
    }

    public KsRewardVideoAdControl(@NonNull AdResultData adResultData) {
        this.mAdResultData = adResultData;
        AdTemplate adTemplateM69145r = C15134c.m69145r(adResultData);
        this.mAdTemplate = adTemplateM69145r;
        this.mAdInfo = C15136e.m69168eO(adTemplateM69145r);
        this.f56484sk = adResultData.adGlobalConfigInfo;
        m60880gC();
    }

    /* JADX INFO: renamed from: gC */
    private void m60880gC() {
        C13166b.m60111gd().m60115a(this);
        AdGlobalConfigInfo adGlobalConfigInfo = this.f56484sk;
        boolean z = false;
        boolean z2 = adGlobalConfigInfo != null && adGlobalConfigInfo.isNeoScan();
        AdTemplate adTemplate = this.mAdTemplate;
        if (C15132a.m68939cm(this.mAdInfo) && !z2) {
            z = true;
        }
        adTemplate.isNativeRewardPreview = z;
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    public final AdTemplate getAdTemplate() {
        return this.mAdTemplate;
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    /* JADX INFO: renamed from: a */
    public final void mo59036a(InterfaceC13757b interfaceC13757b) {
        this.f56483bz.m63936a(interfaceC13757b);
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    /* JADX INFO: renamed from: b */
    public final void mo59037b(InterfaceC13757b interfaceC13757b) {
        this.f56483bz.m63937b(interfaceC13757b);
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public void setRewardAdInteractionListener(KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener) {
        if (this.f56485sl == null) {
            this.f56485sl = new C13280h() { // from class: com.kwad.components.ad.reward.KsRewardVideoAdControl.1
                @Override // com.kwad.components.p890ad.reward.p942e.C13280h, com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                public final void onAdClicked() {
                    super.onAdClicked();
                    if (KsRewardVideoAdControl.this.f56487sn == null || !C15132a.m68976dp(KsRewardVideoAdControl.this.mAdInfo) || KsRewardVideoAdControl.this.f56488so || !C13458e.m62148kJ() || KsRewardVideoAdControl.this.mAdTemplate.isCheatingFlow()) {
                        return;
                    }
                    KSAdInfoData kSAdInfoDataM68978dr = C15132a.m68978dr(KsRewardVideoAdControl.this.mAdInfo);
                    int i = KsRewardVideoAdControl.this.mAdInfo.adRewardInfo.rewardRetryTaskInfo.retryMaxTime;
                    String strValueOf = String.valueOf(KsRewardVideoAdControl.this.mAdTemplate.llsid);
                    kSAdInfoDataM68978dr.setLlisd(strValueOf);
                    C13459f c13459f = new C13459f(strValueOf, KsRewardVideoAdControl.this.mAdTemplate, i);
                    C13457d.m62142kF().m62144a(strValueOf, c13459f);
                    KsRewardVideoAdControl.this.f56487sn.onAdRewardRetryTaskNotify(kSAdInfoDataM68978dr);
                    C13455b.m62125a(c13459f);
                    KsRewardVideoAdControl.m60875a(KsRewardVideoAdControl.this, true);
                }

                @Override // com.kwad.components.p890ad.reward.p942e.C13280h, com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                public final void onRewardVerify(Map<String, Object> map) {
                    super.onRewardVerify(map);
                }

                @Override // com.kwad.components.p890ad.reward.p942e.C13280h, com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                public final void onVideoPlayStart() {
                    super.onVideoPlayStart();
                    KsRewardVideoAdControl.this.f56483bz.m63938h(KsRewardVideoAdControl.this);
                }

                @Override // com.kwad.components.p890ad.reward.p942e.C13280h, com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                public final void onPageDismiss() {
                    super.onPageDismiss();
                    KsRewardVideoAdControl.this.f56483bz.m63939i(KsRewardVideoAdControl.this);
                }
            };
        }
        this.f56485sl.m60994b(rewardAdInteractionListener);
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public void setInnerAdInteractionListener(KsInnerAd.KsInnerAdInteractionListener ksInnerAdInteractionListener) {
        this.f56486sm = new C13764d(ksInnerAdInteractionListener);
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public void showRewardVideoAd(Activity activity, KsVideoPlayConfig ksVideoPlayConfig) {
        if (activity == null || activity.isFinishing()) {
            C14994c.m68249e("KsRewardVideoAdControl", "showRewardVideoAd error, activity is null or finished");
            C13350d.m61355b(true, this.mAdTemplate, "illegal_activity");
            return;
        }
        C13350d.m61366h(true, this.mAdTemplate);
        C14477c.m66871cg(this.mAdTemplate);
        if (!C14969e.m68150KB() && !isAdEnable()) {
            C14994c.m68254i("KsRewardVideoAdControl", "isAdEnable is false");
            C13350d.m61355b(true, this.mAdTemplate, "cache_not_ready");
        } else {
            if (ksVideoPlayConfig == null) {
                ksVideoPlayConfig = new KsVideoPlayConfig.Builder().build();
            }
            m60874a(activity, ksVideoPlayConfig);
        }
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public boolean isAdEnable() {
        if (C15136e.m69184fe(this.mAdTemplate) >= 0) {
            return true;
        }
        return C14010k.m64915bh(this.mAdTemplate);
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public int getECPM() {
        return C15132a.m68814aX(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public void setBidEcpm(int i) {
        setBidEcpm(i, -1L);
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public void setBidEcpm(long j, long j2) {
        AdTemplate adTemplate = this.mAdTemplate;
        adTemplate.mBidEcpm = j;
        C14552c.m67187m(adTemplate, j2);
    }

    @Override // com.kwad.sdk.api.BaseKSAd
    public Map<String, Object> getMediaExtraInfo() {
        HashMap map = new HashMap();
        if (C14969e.m68121JP()) {
            map.put(KSATConst.KS_LLS_ID, Long.valueOf(this.mAdTemplate.llsid));
        }
        return map;
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public void reportAdExposureFailed(int i, AdExposureFailedReason adExposureFailedReason) {
        C14552c.m67122a(this.mAdTemplate, i, adExposureFailedReason);
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public int getMaterialType() {
        return C15132a.m68881bk(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public int getInteractionType() {
        return C15132a.m68813aW(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public List<KSAdInfoData> getKSAdInfoDatas() {
        AdResultData adResultData;
        ArrayList arrayList = new ArrayList();
        if (C14969e.m68210a(C14967c.aPU) && (adResultData = this.mAdResultData) != null && adResultData.getAdTemplateList().size() > 0) {
            Iterator<AdTemplate> it = this.mAdResultData.getAdTemplateList().iterator();
            while (it.hasNext()) {
                arrayList.add(C15132a.m68978dr(C15136e.m69168eO(it.next())));
            }
        }
        return arrayList;
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public void setRewardAdRetryTaskCallback(KsRewardVideoAd.KSAdRewardRetryTaskListener kSAdRewardRetryTaskListener) {
        if (kSAdRewardRetryTaskListener == null) {
            return;
        }
        C13458e c13458eM62147kI = C13458e.m62147kI();
        this.f56487sn = c13458eM62147kI;
        if (c13458eM62147kI != null) {
            c13458eM62147kI.m62149e(kSAdRewardRetryTaskListener);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m60874a(Activity activity, @NonNull KsVideoPlayConfig ksVideoPlayConfig) {
        m60881gD();
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate.isNativeRewardPreview) {
            AdRewardPreviewActivityProxy.launch(activity, this.mAdResultData, adTemplate, C15132a.m68815aY(this.mAdInfo), this.f56485sl);
        } else {
            KSRewardVideoActivityProxy.launch(activity, this.mAdResultData, ksVideoPlayConfig, this.f56485sl, this.f56486sm, this.rewardType);
        }
    }

    /* JADX INFO: renamed from: gD */
    private void m60881gD() {
        AdInfo adInfo;
        if (C13264c.m60964a(this.f56485sl) || (adInfo = this.mAdInfo) == null) {
            return;
        }
        adInfo.adBaseInfo.extraClickReward = false;
    }
}
