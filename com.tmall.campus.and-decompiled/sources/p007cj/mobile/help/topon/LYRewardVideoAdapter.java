package p007cj.mobile.help.topon;

import android.app.Activity;
import android.content.Context;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATCustomLoadListener;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter;
import java.util.Map;
import p007cj.mobile.CJMobileAd;
import p007cj.mobile.CJRewardVideo;
import p007cj.mobile.listener.CJRewardListener;

/* JADX INFO: loaded from: classes.dex */
public class LYRewardVideoAdapter extends CustomRewardVideoAdapter {
    public String adId;
    public String biddingId;
    public CJRewardVideo cjRewardVideo = new CJRewardVideo();

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        this.cjRewardVideo.destroy();
        if (HelpUtils.cjRewardVideoMap.get(this.adId) != null) {
            HelpUtils.cjRewardVideoMap.get(this.adId).destroy();
            HelpUtils.cjRewardVideoMap.remove(this.adId);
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
        return this.cjRewardVideo.isValid();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        String str = (String) map.get("appid");
        this.adId = (String) map.get("unitid");
        String str2 = (String) map.get("user_id");
        HelpUtils.init(context, str);
        if (!HelpUtils.isLoadBidding.containsKey(this.adId)) {
            startLoad(context, this.adId, str2, null);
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
        this.cjRewardVideo = HelpUtils.cjRewardVideoMap.get(this.adId);
        HelpUtils.isLoadBidding.remove(this.adId);
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter
    public void show(Activity activity) {
        this.cjRewardVideo.setListener(new CJRewardListener() { // from class: cj.mobile.help.topon.LYRewardVideoAdapter.1
            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClick() {
                if (((CustomRewardVideoAdapter) LYRewardVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) LYRewardVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayClicked();
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClose() {
                if (((CustomRewardVideoAdapter) LYRewardVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) LYRewardVideoAdapter.this).mImpressionListener.onRewardedVideoAdClosed();
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onError(String str, String str2) {
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onLoad() {
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onReward(String str) {
                if (((CustomRewardVideoAdapter) LYRewardVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) LYRewardVideoAdapter.this).mImpressionListener.onReward();
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onShow() {
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onVideoEnd() {
                if (((CustomRewardVideoAdapter) LYRewardVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) LYRewardVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayEnd();
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onVideoStart() {
                if (((CustomRewardVideoAdapter) LYRewardVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) LYRewardVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayStart();
                }
            }
        });
        this.cjRewardVideo.showAd(activity);
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        String str = (String) map.get("appid");
        String str2 = (String) map.get("unitid");
        this.adId = str2;
        this.biddingId = str2;
        String str3 = (String) map2.get("user_id");
        HelpUtils.init(context, str);
        startLoad(context, this.adId, str3, aTBiddingListener);
        return true;
    }

    public void startLoad(Context context, final String str, String str2, final ATBiddingListener aTBiddingListener) {
        this.cjRewardVideo.setMainActivity(context).setIsPreLoad(false).setUserId(str2).setListener(new CJRewardListener() { // from class: cj.mobile.help.topon.LYRewardVideoAdapter.2
            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClick() {
                if (((CustomRewardVideoAdapter) LYRewardVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) LYRewardVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayClicked();
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClose() {
                if (((CustomRewardVideoAdapter) LYRewardVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) LYRewardVideoAdapter.this).mImpressionListener.onRewardedVideoAdClosed();
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onError(String str3, String str4) {
                if (((ATBaseAdInternalAdapter) LYRewardVideoAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) LYRewardVideoAdapter.this).mLoadListener.onAdLoadError(str3, str4);
                }
                if (aTBiddingListener != null) {
                    HelpUtils.cjRewardVideoMap.put(LYRewardVideoAdapter.this.adId, LYRewardVideoAdapter.this.cjRewardVideo);
                    HelpUtils.isLoadBidding.put(str, Boolean.FALSE);
                    aTBiddingListener.onC2SBidResult(ATBiddingResult.fail(str3));
                }
                LYRewardVideoAdapter.this.cjRewardVideo.destroy();
                if (HelpUtils.cjRewardVideoMap.get(LYRewardVideoAdapter.this.adId) != null) {
                    HelpUtils.cjRewardVideoMap.get(LYRewardVideoAdapter.this.adId).destroy();
                    HelpUtils.cjRewardVideoMap.remove(LYRewardVideoAdapter.this.adId);
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onLoad() {
                if (((ATBaseAdInternalAdapter) LYRewardVideoAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) LYRewardVideoAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
                if (aTBiddingListener != null) {
                    HelpUtils.cjRewardVideoMap.put(LYRewardVideoAdapter.this.adId, LYRewardVideoAdapter.this.cjRewardVideo);
                    HelpUtils.isLoadBidding.put(str, Boolean.TRUE);
                    aTBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(((double) LYRewardVideoAdapter.this.cjRewardVideo.getEcpm()) / 100.0d, "", null, ATAdConst.CURRENCY.RMB), null);
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onReward(String str3) {
                if (((CustomRewardVideoAdapter) LYRewardVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) LYRewardVideoAdapter.this).mImpressionListener.onReward();
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onShow() {
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onVideoEnd() {
                if (((CustomRewardVideoAdapter) LYRewardVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) LYRewardVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayEnd();
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onVideoStart() {
                if (((CustomRewardVideoAdapter) LYRewardVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) LYRewardVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayStart();
                }
            }
        });
        this.cjRewardVideo.loadAd(str);
    }
}
