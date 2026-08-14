package p007cj.mobile.help.topon;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATCustomLoadListener;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.splashad.unitgroup.api.CustomSplashAdapter;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;
import p007cj.mobile.CJMobileAd;
import p007cj.mobile.CJSplash;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class LYSplashAdapter extends CustomSplashAdapter {
    public String adId;
    public CJSplash cjSplash = new CJSplash();
    public int height;
    public int width;

    private void startLoad(Context context, final ATBiddingListener aTBiddingListener) {
        LogUtils.logI(MediationConstant.RIT_TYPE_SPLASH, "loadad-topon-" + this.adId);
        this.cjSplash.loadAd(context, this.adId, this.width, this.height, new CJSplashListener() { // from class: cj.mobile.help.topon.LYSplashAdapter.1
            @Override // p007cj.mobile.listener.CJSplashListener
            public void onClick() {
                if (((CustomSplashAdapter) LYSplashAdapter.this).mImpressionListener != null) {
                    ((CustomSplashAdapter) LYSplashAdapter.this).mImpressionListener.onSplashAdClicked();
                }
            }

            @Override // p007cj.mobile.listener.CJSplashListener
            public void onClose() {
                if (((CustomSplashAdapter) LYSplashAdapter.this).mImpressionListener != null) {
                    ((CustomSplashAdapter) LYSplashAdapter.this).mImpressionListener.onSplashAdDismiss();
                }
            }

            @Override // p007cj.mobile.listener.CJSplashListener
            public void onError(String str, String str2) {
                if (((ATBaseAdInternalAdapter) LYSplashAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) LYSplashAdapter.this).mLoadListener.onAdLoadError(str, str2);
                }
                if (aTBiddingListener != null) {
                    HelpUtils.cjSplashMap.put(LYSplashAdapter.this.adId, LYSplashAdapter.this.cjSplash);
                    HelpUtils.isLoadBidding.put(LYSplashAdapter.this.adId, Boolean.FALSE);
                    aTBiddingListener.onC2SBidResult(ATBiddingResult.fail(str));
                }
                LogUtils.logI(MediationConstant.RIT_TYPE_SPLASH, "onError-topon-" + LYSplashAdapter.this.adId);
                LYSplashAdapter.this.cjSplash.destroy();
                if (HelpUtils.cjSplashMap.get(LYSplashAdapter.this.adId) != null) {
                    HelpUtils.cjSplashMap.get(LYSplashAdapter.this.adId).destroy();
                    HelpUtils.cjSplashMap.remove(LYSplashAdapter.this.adId);
                }
            }

            @Override // p007cj.mobile.listener.CJSplashListener
            public void onLoad() {
                if (((ATBaseAdInternalAdapter) LYSplashAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) LYSplashAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
                if (aTBiddingListener != null) {
                    HelpUtils.cjSplashMap.put(LYSplashAdapter.this.adId, LYSplashAdapter.this.cjSplash);
                    HelpUtils.isLoadBidding.put(LYSplashAdapter.this.adId, Boolean.TRUE);
                    aTBiddingListener.onC2SBidResult(ATBiddingResult.success(((double) LYSplashAdapter.this.cjSplash.getEcpm()) / 100.0d, "", null, ATAdConst.CURRENCY.RMB));
                }
            }

            @Override // p007cj.mobile.listener.CJSplashListener
            public void onShow() {
                if (((CustomSplashAdapter) LYSplashAdapter.this).mImpressionListener != null) {
                    ((CustomSplashAdapter) LYSplashAdapter.this).mImpressionListener.onSplashAdShow();
                }
            }
        });
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        LogUtils.logI(MediationConstant.RIT_TYPE_SPLASH, "destroy-topon-" + this.adId);
        this.cjSplash.destroy();
        if (HelpUtils.cjSplashMap.get(this.adId) != null) {
            HelpUtils.cjSplashMap.get(this.adId).destroy();
            HelpUtils.cjSplashMap.remove(this.adId);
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
        return this.cjSplash.isValid();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        String str = (String) map.get("appid");
        this.adId = (String) map.get("unitid");
        this.width = 1080;
        this.height = 1920;
        if (map2.containsKey(ATAdConst.KEY.AD_WIDTH)) {
            this.width = Integer.parseInt(map2.get(ATAdConst.KEY.AD_WIDTH).toString());
        }
        if (map2.containsKey(ATAdConst.KEY.AD_HEIGHT)) {
            this.height = Integer.parseInt(map2.get(ATAdConst.KEY.AD_HEIGHT).toString());
        }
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
        this.cjSplash = HelpUtils.cjSplashMap.get(this.adId);
        HelpUtils.isLoadBidding.remove(this.adId);
    }

    @Override // com.anythink.splashad.unitgroup.api.CustomSplashAdapter
    public void show(Activity activity, ViewGroup viewGroup) {
        this.cjSplash.setListener(new CJSplashListener() { // from class: cj.mobile.help.topon.LYSplashAdapter.2
            @Override // p007cj.mobile.listener.CJSplashListener
            public void onClick() {
                if (((CustomSplashAdapter) LYSplashAdapter.this).mImpressionListener != null) {
                    ((CustomSplashAdapter) LYSplashAdapter.this).mImpressionListener.onSplashAdClicked();
                }
            }

            @Override // p007cj.mobile.listener.CJSplashListener
            public void onClose() {
                if (((CustomSplashAdapter) LYSplashAdapter.this).mImpressionListener != null) {
                    ((CustomSplashAdapter) LYSplashAdapter.this).mImpressionListener.onSplashAdDismiss();
                }
            }

            @Override // p007cj.mobile.listener.CJSplashListener
            public void onError(String str, String str2) {
            }

            @Override // p007cj.mobile.listener.CJSplashListener
            public void onLoad() {
            }

            @Override // p007cj.mobile.listener.CJSplashListener
            public void onShow() {
                if (((CustomSplashAdapter) LYSplashAdapter.this).mImpressionListener != null) {
                    ((CustomSplashAdapter) LYSplashAdapter.this).mImpressionListener.onSplashAdShow();
                }
            }
        });
        this.cjSplash.showAd(activity, viewGroup);
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        String str = (String) map.get("appid");
        this.adId = (String) map.get("unitid");
        this.width = 1080;
        this.height = 1920;
        if (map2.containsKey(ATAdConst.KEY.AD_WIDTH)) {
            this.width = Integer.parseInt(map2.get(ATAdConst.KEY.AD_WIDTH).toString());
        }
        if (map2.containsKey(ATAdConst.KEY.AD_HEIGHT)) {
            this.height = Integer.parseInt(map2.get(ATAdConst.KEY.AD_HEIGHT).toString());
        }
        HelpUtils.init(context, str);
        startLoad(context, aTBiddingListener);
        return true;
    }
}
