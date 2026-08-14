package p007cj.mobile.help.topon;

import android.app.Activity;
import android.content.Context;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATCustomLoadListener;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter;
import java.util.Map;
import p007cj.mobile.CJInterstitial;
import p007cj.mobile.CJMobileAd;
import p007cj.mobile.listener.CJInterstitialListener;

/* JADX INFO: loaded from: classes.dex */
public class LYInterstitialAdapter extends CustomInterstitialAdapter {
    public String adId;
    public CJInterstitial cjInterstitial = new CJInterstitial();

    private void startLoad(Context context, final ATBiddingListener aTBiddingListener) {
        this.cjInterstitial.loadAd(context, this.adId, new CJInterstitialListener() { // from class: cj.mobile.help.topon.LYInterstitialAdapter.2
            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onClick() {
                if (((CustomInterstitialAdapter) LYInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) LYInterstitialAdapter.this).mImpressListener.onInterstitialAdClicked();
                }
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onClose() {
                for (int i = 0; i < HelpUtils.cjInterstitialListOnShow.size(); i++) {
                    if (HelpUtils.cjInterstitialListOnShow.get(i) == LYInterstitialAdapter.this.cjInterstitial) {
                        HelpUtils.cjInterstitialListOnShow.remove(i);
                    }
                }
                if (((CustomInterstitialAdapter) LYInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) LYInterstitialAdapter.this).mImpressListener.onInterstitialAdClose();
                }
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onError(String str, String str2) {
                if (((ATBaseAdInternalAdapter) LYInterstitialAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) LYInterstitialAdapter.this).mLoadListener.onAdLoadError(str, str2);
                }
                if (aTBiddingListener != null) {
                    HelpUtils.cjInterstitialMap.put(LYInterstitialAdapter.this.adId, LYInterstitialAdapter.this.cjInterstitial);
                    HelpUtils.isLoadBidding.put(LYInterstitialAdapter.this.adId, Boolean.FALSE);
                    aTBiddingListener.onC2SBidResult(ATBiddingResult.fail(str));
                }
                LYInterstitialAdapter.this.cjInterstitial.destroy();
                if (HelpUtils.cjInterstitialMap.get(LYInterstitialAdapter.this.adId) != null) {
                    HelpUtils.cjInterstitialMap.get(LYInterstitialAdapter.this.adId).destroy();
                    HelpUtils.cjInterstitialMap.remove(LYInterstitialAdapter.this.adId);
                }
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onLoad() {
                if (((ATBaseAdInternalAdapter) LYInterstitialAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) LYInterstitialAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
                if (aTBiddingListener != null) {
                    HelpUtils.cjInterstitialMap.put(LYInterstitialAdapter.this.adId, LYInterstitialAdapter.this.cjInterstitial);
                    HelpUtils.isLoadBidding.put(LYInterstitialAdapter.this.adId, Boolean.TRUE);
                    aTBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(((double) LYInterstitialAdapter.this.cjInterstitial.getEcpm()) / 100.0d, "", null, ATAdConst.CURRENCY.RMB), null);
                }
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onShow() {
                if (((CustomInterstitialAdapter) LYInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) LYInterstitialAdapter.this).mImpressListener.onInterstitialAdShow();
                    HelpUtils.cjInterstitialListOnShow.add(LYInterstitialAdapter.this.cjInterstitial);
                }
            }
        });
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        this.cjInterstitial.destroy();
        if (HelpUtils.cjInterstitialMap.get(this.adId) != null) {
            HelpUtils.cjInterstitialMap.remove(this.adId);
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return "LYAD";
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.adId;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return CJMobileAd.getSdkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        return this.cjInterstitial.isValid();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        String str = (String) map.get("appid");
        this.adId = (String) map.get("unitid");
        HelpUtils.init(context, str);
        if (!HelpUtils.isLoadBidding.containsKey(this.adId)) {
            startLoad(context, null);
            return;
        }
        if (HelpUtils.isLoadBidding.get(this.adId).booleanValue()) {
            ATCustomLoadListener aTCustomLoadListener = this.mLoadListener;
            if (aTCustomLoadListener != null) {
                aTCustomLoadListener.onAdCacheLoaded(new BaseAd[0]);
            }
        } else {
            ATCustomLoadListener aTCustomLoadListener2 = this.mLoadListener;
            if (aTCustomLoadListener2 != null) {
                aTCustomLoadListener2.onAdLoadError("", "bidding ad no cache");
            }
        }
        this.cjInterstitial = HelpUtils.cjInterstitialMap.get(this.adId);
        HelpUtils.isLoadBidding.remove(this.adId);
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter
    public void show(Activity activity) {
        this.cjInterstitial.setListener(new CJInterstitialListener() { // from class: cj.mobile.help.topon.LYInterstitialAdapter.1
            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onClick() {
                if (((CustomInterstitialAdapter) LYInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) LYInterstitialAdapter.this).mImpressListener.onInterstitialAdClicked();
                }
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onClose() {
                if (((CustomInterstitialAdapter) LYInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) LYInterstitialAdapter.this).mImpressListener.onInterstitialAdClose();
                }
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onError(String str, String str2) {
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onLoad() {
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onShow() {
                if (((CustomInterstitialAdapter) LYInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) LYInterstitialAdapter.this).mImpressListener.onInterstitialAdShow();
                }
            }
        });
        this.cjInterstitial.showAd(activity);
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        String str = (String) map.get("appid");
        this.adId = (String) map.get("unitid");
        HelpUtils.init(context, str);
        startLoad(context, aTBiddingListener);
        return true;
    }
}
