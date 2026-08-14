package p007cj.mobile.help.topon;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATCustomLoadListener;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.nativead.unitgroup.api.CustomNativeAdapter;
import java.util.Map;
import p007cj.mobile.CJMobileAd;
import p007cj.mobile.CJNativeExpress;
import p007cj.mobile.CJRenderNative;
import p007cj.mobile.listener.CJMediaListener;
import p007cj.mobile.listener.CJNativeExpressListener;
import p007cj.mobile.listener.CJRenderListener;

/* JADX INFO: loaded from: classes.dex */
public class LYNativeExpressAdapter extends CustomNativeAdapter {
    public String adId;
    public String biddingId;
    public CJNativeExpress cjNativeExpress = new CJNativeExpress();
    public CJRenderNative cjRenderNative = new CJRenderNative();

    /* JADX INFO: renamed from: ad */
    public NativeAdExt f3007ad = new NativeAdExt();
    public boolean isNativeExpress = true;

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        if (!this.isNativeExpress) {
            if (HelpUtils.cjNativeRenderMap.get(this.adId) != null) {
                HelpUtils.cjNativeRenderMap.get(this.adId).destroy();
                HelpUtils.cjNativeRenderMap.remove(this.adId);
                return;
            }
            return;
        }
        this.cjNativeExpress.destroy();
        if (HelpUtils.cjNativeExpressMap.get(this.adId) != null) {
            HelpUtils.cjNativeExpressMap.get(this.adId).destroy();
            HelpUtils.cjNativeExpressMap.remove(this.adId);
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
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        String str = (String) map.get("appid");
        this.adId = (String) map.get("unitid");
        Object obj = map.get("type");
        if (obj != null && obj.toString().equals("native")) {
            this.isNativeExpress = false;
        }
        HelpUtils.init(context, str);
        int i = map2.containsKey(ATAdConst.KEY.AD_WIDTH) ? Integer.parseInt(map2.get(ATAdConst.KEY.AD_WIDTH).toString()) : 0;
        int i2 = map2.containsKey(ATAdConst.KEY.AD_HEIGHT) ? Integer.parseInt(map2.get(ATAdConst.KEY.AD_HEIGHT).toString()) : 0;
        if (this.isNativeExpress) {
            if (!HelpUtils.isLoadBidding.containsKey(this.adId)) {
                startLoadExpress(context, this.adId, i, i2, null);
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
            this.cjNativeExpress = HelpUtils.cjNativeExpressMap.get(this.adId);
            HelpUtils.isLoadBidding.remove(this.adId);
            return;
        }
        if (!HelpUtils.isLoadBidding.containsKey(this.adId)) {
            startLoadNative(context, this.adId, i, i2, null);
            return;
        }
        if (HelpUtils.isLoadBidding.get(this.adId).booleanValue()) {
            ATCustomLoadListener aTCustomLoadListener3 = this.mLoadListener;
            if (aTCustomLoadListener3 != null) {
                aTCustomLoadListener3.onAdCacheLoaded(new BaseAd[0]);
            }
        } else {
            ATCustomLoadListener aTCustomLoadListener4 = this.mLoadListener;
            if (aTCustomLoadListener4 != null) {
                aTCustomLoadListener4.onAdLoadError("", "bidding ad no cache");
            }
        }
        this.cjRenderNative = HelpUtils.cjNativeRenderMap.get(this.adId);
        HelpUtils.isLoadBidding.remove(this.adId);
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        String str = (String) map.get("appid");
        this.adId = (String) map.get("unitid");
        Object obj = map.get("type");
        if (obj != null && obj.toString().equals("native")) {
            this.isNativeExpress = false;
        }
        this.biddingId = this.adId;
        int i = map2.containsKey(ATAdConst.KEY.AD_WIDTH) ? Integer.parseInt(map2.get(ATAdConst.KEY.AD_WIDTH).toString()) : 0;
        int i2 = map2.containsKey(ATAdConst.KEY.AD_HEIGHT) ? Integer.parseInt(map2.get(ATAdConst.KEY.AD_HEIGHT).toString()) : 0;
        HelpUtils.init(context, str);
        if (this.isNativeExpress) {
            startLoadExpress(context, this.adId, i, i2, aTBiddingListener);
            return true;
        }
        startLoadNative(context, this.adId, i, i2, aTBiddingListener);
        return true;
    }

    public void startLoadExpress(Context context, final String str, int i, int i2, final ATBiddingListener aTBiddingListener) {
        this.cjNativeExpress.loadAd(context, i, i2, str, new CJNativeExpressListener() { // from class: cj.mobile.help.topon.LYNativeExpressAdapter.1
            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void loadSuccess(View view) {
                LYNativeExpressAdapter.this.f3007ad.setView(view);
                if (((ATBaseAdInternalAdapter) LYNativeExpressAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) LYNativeExpressAdapter.this).mLoadListener.onAdCacheLoaded(LYNativeExpressAdapter.this.f3007ad);
                }
                if (aTBiddingListener != null) {
                    HelpUtils.cjNativeExpressMap.put(LYNativeExpressAdapter.this.adId, LYNativeExpressAdapter.this.cjNativeExpress);
                    HelpUtils.isLoadBidding.put(str, Boolean.TRUE);
                    aTBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(((double) LYNativeExpressAdapter.this.cjNativeExpress.getEcpm()) / 100.0d, "", null, ATAdConst.CURRENCY.RMB), LYNativeExpressAdapter.this.f3007ad);
                }
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onClick(View view) {
                LYNativeExpressAdapter.this.f3007ad.notifyAdClicked();
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onClose(View view) {
                LYNativeExpressAdapter.this.f3007ad.notifyAdDislikeClick();
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onError(String str2, String str3) {
                if (((ATBaseAdInternalAdapter) LYNativeExpressAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) LYNativeExpressAdapter.this).mLoadListener.onAdLoadError(str2, str3);
                }
                if (aTBiddingListener != null) {
                    HelpUtils.cjNativeExpressMap.put(LYNativeExpressAdapter.this.adId, LYNativeExpressAdapter.this.cjNativeExpress);
                    HelpUtils.isLoadBidding.put(str, Boolean.FALSE);
                    aTBiddingListener.onC2SBidResult(ATBiddingResult.fail(str2));
                }
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onShow(View view) {
                LYNativeExpressAdapter.this.f3007ad.notifyAdImpression();
            }
        });
    }

    public void startLoadNative(final Context context, final String str, int i, int i2, final ATBiddingListener aTBiddingListener) {
        this.cjRenderNative.loadAd(context, str, new CJRenderListener() { // from class: cj.mobile.help.topon.LYNativeExpressAdapter.2
            @Override // p007cj.mobile.listener.CJRenderListener
            public void onClick() {
                LYNativeExpressAdapter.this.f3007ad.notifyAdClicked();
            }

            @Override // p007cj.mobile.listener.CJRenderListener
            public void onError(String str2, String str3) {
                if (((ATBaseAdInternalAdapter) LYNativeExpressAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) LYNativeExpressAdapter.this).mLoadListener.onAdLoadError(str2, str3);
                }
                if (aTBiddingListener != null) {
                    HelpUtils.cjNativeRenderMap.put(LYNativeExpressAdapter.this.adId, LYNativeExpressAdapter.this.cjRenderNative);
                    HelpUtils.isLoadBidding.put(str, Boolean.FALSE);
                    aTBiddingListener.onC2SBidResult(ATBiddingResult.fail(str2));
                }
            }

            @Override // p007cj.mobile.listener.CJRenderListener
            public void onLoad() {
                LYNativeExpressAdapter lYNativeExpressAdapter = LYNativeExpressAdapter.this;
                lYNativeExpressAdapter.f3007ad.setCjRenderNative(lYNativeExpressAdapter.cjRenderNative);
                LYNativeExpressAdapter.this.f3007ad.setContext(context);
                LYNativeExpressAdapter lYNativeExpressAdapter2 = LYNativeExpressAdapter.this;
                lYNativeExpressAdapter2.f3007ad.setIsNativeExpress(lYNativeExpressAdapter2.isNativeExpress);
                LYNativeExpressAdapter lYNativeExpressAdapter3 = LYNativeExpressAdapter.this;
                lYNativeExpressAdapter3.f3007ad.setImageUrlList(lYNativeExpressAdapter3.cjRenderNative.getRenderAdInfo().getImgListUrls());
                LYNativeExpressAdapter lYNativeExpressAdapter4 = LYNativeExpressAdapter.this;
                lYNativeExpressAdapter4.f3007ad.setIconImageUrl(lYNativeExpressAdapter4.cjRenderNative.getRenderAdInfo().getAppIconUrl());
                LYNativeExpressAdapter lYNativeExpressAdapter5 = LYNativeExpressAdapter.this;
                lYNativeExpressAdapter5.f3007ad.setAdChoiceIconUrl(lYNativeExpressAdapter5.cjRenderNative.getRenderAdInfo().getAdIconUrl());
                LYAppInfo lYAppInfo = new LYAppInfo();
                lYAppInfo.setAppName(LYNativeExpressAdapter.this.cjRenderNative.getRenderAdInfo().getAppName());
                lYAppInfo.setAppVersion(LYNativeExpressAdapter.this.cjRenderNative.getRenderAdInfo().getAppVersionName());
                lYAppInfo.setPublisher(LYNativeExpressAdapter.this.cjRenderNative.getRenderAdInfo().getAppAuthorName());
                LYNativeExpressAdapter.this.f3007ad.setAdAppInfo(lYAppInfo);
                LYNativeExpressAdapter lYNativeExpressAdapter6 = LYNativeExpressAdapter.this;
                lYNativeExpressAdapter6.f3007ad.setMainImageWidth(lYNativeExpressAdapter6.cjRenderNative.getRenderAdInfo().getImgWidth());
                LYNativeExpressAdapter lYNativeExpressAdapter7 = LYNativeExpressAdapter.this;
                lYNativeExpressAdapter7.f3007ad.setMainImageHeight(lYNativeExpressAdapter7.cjRenderNative.getRenderAdInfo().getImgHeight());
                LYNativeExpressAdapter lYNativeExpressAdapter8 = LYNativeExpressAdapter.this;
                lYNativeExpressAdapter8.f3007ad.setMainImageUrl(lYNativeExpressAdapter8.cjRenderNative.getRenderAdInfo().getImgUrl());
                LYNativeExpressAdapter lYNativeExpressAdapter9 = LYNativeExpressAdapter.this;
                lYNativeExpressAdapter9.f3007ad.setTitle(lYNativeExpressAdapter9.cjRenderNative.getRenderAdInfo().getTitle());
                LYNativeExpressAdapter lYNativeExpressAdapter10 = LYNativeExpressAdapter.this;
                lYNativeExpressAdapter10.f3007ad.setDescriptionText(lYNativeExpressAdapter10.cjRenderNative.getRenderAdInfo().getDesc());
                LYNativeExpressAdapter lYNativeExpressAdapter11 = LYNativeExpressAdapter.this;
                lYNativeExpressAdapter11.f3007ad.setCallToActionText(lYNativeExpressAdapter11.cjRenderNative.getRenderAdInfo().getButtonText());
                if (LYNativeExpressAdapter.this.cjRenderNative.getRenderAdInfo().getAdType() == 3) {
                    FrameLayout frameLayout = new FrameLayout(context);
                    LYNativeExpressAdapter.this.cjRenderNative.bindMediaView(context, frameLayout, new CJMediaListener() { // from class: cj.mobile.help.topon.LYNativeExpressAdapter.2.1
                        @Override // p007cj.mobile.listener.CJMediaListener
                        public void onVideoClicked() {
                        }

                        @Override // p007cj.mobile.listener.CJMediaListener
                        public void onVideoCompleted() {
                            LYNativeExpressAdapter.this.f3007ad.notifyAdVideoEnd();
                        }

                        @Override // p007cj.mobile.listener.CJMediaListener
                        public void onVideoError(String str2, String str3) {
                        }

                        @Override // p007cj.mobile.listener.CJMediaListener
                        public void onVideoInit() {
                        }

                        @Override // p007cj.mobile.listener.CJMediaListener
                        public void onVideoLoaded(int i3) {
                        }

                        @Override // p007cj.mobile.listener.CJMediaListener
                        public void onVideoLoading() {
                        }

                        @Override // p007cj.mobile.listener.CJMediaListener
                        public void onVideoPause() {
                        }

                        @Override // p007cj.mobile.listener.CJMediaListener
                        public void onVideoReady() {
                        }

                        @Override // p007cj.mobile.listener.CJMediaListener
                        public void onVideoResume() {
                        }

                        @Override // p007cj.mobile.listener.CJMediaListener
                        public void onVideoStart() {
                            LYNativeExpressAdapter.this.f3007ad.notifyAdVideoEnd();
                        }

                        @Override // p007cj.mobile.listener.CJMediaListener
                        public void onVideoStop() {
                        }
                    });
                    LYNativeExpressAdapter.this.f3007ad.setFlMedia(frameLayout);
                }
                if (((ATBaseAdInternalAdapter) LYNativeExpressAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) LYNativeExpressAdapter.this).mLoadListener.onAdCacheLoaded(LYNativeExpressAdapter.this.f3007ad);
                }
                if (aTBiddingListener != null) {
                    HelpUtils.cjNativeRenderMap.put(LYNativeExpressAdapter.this.adId, LYNativeExpressAdapter.this.cjRenderNative);
                    HelpUtils.isLoadBidding.put(str, Boolean.TRUE);
                    aTBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(((double) LYNativeExpressAdapter.this.cjRenderNative.getEcpm()) / 100.0d, "", null, ATAdConst.CURRENCY.RMB), LYNativeExpressAdapter.this.f3007ad);
                }
            }

            @Override // p007cj.mobile.listener.CJRenderListener
            public void onShow() {
                LYNativeExpressAdapter.this.f3007ad.notifyAdImpression();
            }
        });
    }
}
