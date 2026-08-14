package p007cj.mobile.help.beizi;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import p007cj.mobile.CJSplash;
import p007cj.mobile.listener.CJSplashListener;
import xyz.adscope.amps.ad.splash.adapter.AMPSSplashAdAdapterListener;
import xyz.adscope.amps.ad.splash.adapter.AMPSSplashAdapter;
import xyz.adscope.amps.common.AMPSError;
import xyz.adscope.amps.init.inter.IAMPSChannelInitCallBack;
import xyz.adscope.amps.inner.AMPSAdBiddingListener;
import xyz.adscope.amps.model.AMPSAdapterModel;

/* JADX INFO: loaded from: classes.dex */
public class LYSplashAdapter extends AMPSSplashAdapter {
    public CJSplash cjSplash;

    public void destroy() {
        super.destroy();
        CJSplash cJSplash = this.cjSplash;
        if (cJSplash != null) {
            cJSplash.destroy();
        }
    }

    public void initSdk() {
        LYInitAdapter.getInstance().initSDK(((AMPSSplashAdapter) this).mInitAdapterConfig, new IAMPSChannelInitCallBack() { // from class: cj.mobile.help.beizi.LYSplashAdapter.1
            public void failCallBack(AMPSError aMPSError) {
                LYSplashAdapter.this.onAdFailed("init-error", aMPSError.getMessage());
            }

            public void successCallBack() {
                LYSplashAdapter.this.loadAd();
            }
        });
    }

    public boolean isValid() {
        CJSplash cJSplash = this.cjSplash;
        if (cJSplash != null) {
            return cJSplash.isValid();
        }
        return false;
    }

    public void loadAd() {
        CJSplash cJSplash = new CJSplash();
        this.cjSplash = cJSplash;
        cJSplash.loadAd(((AMPSSplashAdapter) this).mContext, ((AMPSSplashAdapter) this).mSpaceId, ((AMPSSplashAdapter) this).viewWidthPx, ((AMPSSplashAdapter) this).viewHeightPx, new CJSplashListener() { // from class: cj.mobile.help.beizi.LYSplashAdapter.2
            @Override // p007cj.mobile.listener.CJSplashListener
            public void onClick() {
                LYSplashAdapter.this.onAdClicked();
            }

            @Override // p007cj.mobile.listener.CJSplashListener
            public void onClose() {
                LYSplashAdapter.this.onAdDismiss();
            }

            @Override // p007cj.mobile.listener.CJSplashListener
            public void onError(String str, String str2) {
                LYSplashAdapter.this.onAdFailed(str, str2);
            }

            @Override // p007cj.mobile.listener.CJSplashListener
            public void onLoad() {
                if (!((AMPSSplashAdapter) LYSplashAdapter.this).isBidding) {
                    LYSplashAdapter.this.onAdLoad();
                } else {
                    LYSplashAdapter lYSplashAdapter = LYSplashAdapter.this;
                    lYSplashAdapter.onC2SBiddingSuccess(lYSplashAdapter.cjSplash.getEcpm());
                }
            }

            @Override // p007cj.mobile.listener.CJSplashListener
            public void onShow() {
                LYSplashAdapter.this.onAdShow();
            }
        });
    }

    public void showAd(ViewGroup viewGroup) {
        this.cjSplash.showAd(((AMPSSplashAdapter) this).mContext instanceof Activity ? (Activity) ((AMPSSplashAdapter) this).mContext : null, viewGroup);
    }

    public void startBid(Context context, AMPSAdapterModel aMPSAdapterModel, AMPSAdBiddingListener aMPSAdBiddingListener) {
        super.startBid(context, aMPSAdapterModel, aMPSAdBiddingListener);
        initSdk();
    }

    public void loadNetworkAd(Context context, AMPSAdapterModel aMPSAdapterModel, AMPSSplashAdAdapterListener aMPSSplashAdAdapterListener) {
        super.loadNetworkAd(context, aMPSAdapterModel, aMPSSplashAdAdapterListener);
        if (!((AMPSSplashAdapter) this).isBidding || this.cjSplash == null) {
            initSdk();
        } else {
            onAdLoad();
        }
    }
}
