package p007cj.mobile.help.beizi;

import android.app.Activity;
import android.content.Context;
import p007cj.mobile.CJInterstitial;
import p007cj.mobile.listener.CJInterstitialListener;
import xyz.adscope.amps.ad.interstitial.adapter.AMPSInterstitialAdAdapterListener;
import xyz.adscope.amps.ad.interstitial.adapter.AMPSInterstitialAdapter;
import xyz.adscope.amps.common.AMPSError;
import xyz.adscope.amps.init.inter.IAMPSChannelInitCallBack;
import xyz.adscope.amps.inner.AMPSAdBiddingListener;
import xyz.adscope.amps.model.AMPSAdapterModel;

/* JADX INFO: loaded from: classes.dex */
public class LYInterstitialAdapter extends AMPSInterstitialAdapter {
    public CJInterstitial cjInterstitial;

    public void destroy() {
        super.destroy();
        CJInterstitial cJInterstitial = this.cjInterstitial;
        if (cJInterstitial != null) {
            cJInterstitial.destroy();
        }
    }

    public void initSdk() {
        LYInitAdapter.getInstance().initSDK(((AMPSInterstitialAdapter) this).mInitAdapterConfig, new IAMPSChannelInitCallBack() { // from class: cj.mobile.help.beizi.LYInterstitialAdapter.1
            public void failCallBack(AMPSError aMPSError) {
                LYInterstitialAdapter.this.onAdFailed("init-error", aMPSError.getMessage());
            }

            public void successCallBack() {
                LYInterstitialAdapter.this.loadAd();
            }
        });
    }

    public boolean isValid() {
        CJInterstitial cJInterstitial = this.cjInterstitial;
        if (cJInterstitial != null) {
            return cJInterstitial.isValid();
        }
        return false;
    }

    public void loadAd() {
        CJInterstitial cJInterstitial = new CJInterstitial();
        this.cjInterstitial = cJInterstitial;
        cJInterstitial.loadAd(((AMPSInterstitialAdapter) this).mContext, ((AMPSInterstitialAdapter) this).mSpaceId, new CJInterstitialListener() { // from class: cj.mobile.help.beizi.LYInterstitialAdapter.2
            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onClick() {
                LYInterstitialAdapter.this.onAdClicked();
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onClose() {
                LYInterstitialAdapter.this.onAdDismiss();
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onError(String str, String str2) {
                LYInterstitialAdapter.this.onAdFailed(str, str2);
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onLoad() {
                if (!((AMPSInterstitialAdapter) LYInterstitialAdapter.this).isBidding) {
                    LYInterstitialAdapter.this.onAdLoad();
                } else {
                    LYInterstitialAdapter lYInterstitialAdapter = LYInterstitialAdapter.this;
                    lYInterstitialAdapter.onC2SBiddingSuccess(lYInterstitialAdapter.cjInterstitial.getEcpm());
                }
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onShow() {
                LYInterstitialAdapter.this.onAdShow();
            }
        });
    }

    public void showAd(Activity activity) {
        this.cjInterstitial.showAd(activity);
    }

    public void startBid(Context context, AMPSAdapterModel aMPSAdapterModel, AMPSAdBiddingListener aMPSAdBiddingListener) {
        super.startBid(context, aMPSAdapterModel, aMPSAdBiddingListener);
        initSdk();
    }

    public void loadNetworkAd(Context context, AMPSAdapterModel aMPSAdapterModel, AMPSInterstitialAdAdapterListener aMPSInterstitialAdAdapterListener) {
        super.loadNetworkAd(context, aMPSAdapterModel, aMPSInterstitialAdAdapterListener);
        if (!((AMPSInterstitialAdapter) this).isBidding || this.cjInterstitial == null) {
            initSdk();
        } else {
            onAdLoad();
        }
    }
}
