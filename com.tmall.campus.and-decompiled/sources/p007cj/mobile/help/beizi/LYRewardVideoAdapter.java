package p007cj.mobile.help.beizi;

import android.app.Activity;
import android.content.Context;
import java.util.Map;
import p007cj.mobile.CJRewardVideo;
import p007cj.mobile.listener.CJRewardListener;
import xyz.adscope.amps.ad.reward.adapter.AMPSRewardAdapter;
import xyz.adscope.amps.ad.reward.adapter.AMPSRewardVideoAdAdapterListener;
import xyz.adscope.amps.common.AMPSError;
import xyz.adscope.amps.init.inter.IAMPSChannelInitCallBack;
import xyz.adscope.amps.inner.AMPSAdBiddingListener;
import xyz.adscope.amps.model.AMPSAdapterModel;

/* JADX INFO: loaded from: classes.dex */
public class LYRewardVideoAdapter extends AMPSRewardAdapter {
    public CJRewardVideo cjRewardVideo;

    public void destroy() {
        super.destroy();
        CJRewardVideo cJRewardVideo = this.cjRewardVideo;
        if (cJRewardVideo != null) {
            cJRewardVideo.destroy();
        }
    }

    public void initSdk() {
        LYInitAdapter.getInstance().initSDK(((AMPSRewardAdapter) this).mInitAdapterConfig, new IAMPSChannelInitCallBack() { // from class: cj.mobile.help.beizi.LYRewardVideoAdapter.1
            public void failCallBack(AMPSError aMPSError) {
                LYRewardVideoAdapter.this.onAdFailed("init-error", aMPSError.getMessage());
            }

            public void successCallBack() {
                LYRewardVideoAdapter.this.loadAd();
            }
        });
    }

    public boolean isValid() {
        CJRewardVideo cJRewardVideo = this.cjRewardVideo;
        if (cJRewardVideo != null) {
            return cJRewardVideo.isValid();
        }
        return false;
    }

    public void loadAd() {
        CJRewardVideo cJRewardVideo = new CJRewardVideo();
        this.cjRewardVideo = cJRewardVideo;
        cJRewardVideo.setMainActivity(((AMPSRewardAdapter) this).mContext);
        this.cjRewardVideo.setIsPreLoad(false);
        this.cjRewardVideo.setUserId(((AMPSRewardAdapter) this).mUserId);
        this.cjRewardVideo.setExtend(((AMPSRewardAdapter) this).mExtra);
        this.cjRewardVideo.setListener(new CJRewardListener() { // from class: cj.mobile.help.beizi.LYRewardVideoAdapter.2
            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClick() {
                LYRewardVideoAdapter.this.onAdClicked();
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClose() {
                LYRewardVideoAdapter.this.onAdDismiss();
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onError(String str, String str2) {
                LYRewardVideoAdapter.this.onAdFailed(str, str2);
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onLoad() {
                if (!((AMPSRewardAdapter) LYRewardVideoAdapter.this).isBidding) {
                    LYRewardVideoAdapter.this.onAdLoad();
                } else {
                    LYRewardVideoAdapter lYRewardVideoAdapter = LYRewardVideoAdapter.this;
                    lYRewardVideoAdapter.onC2SBiddingSuccess(lYRewardVideoAdapter.cjRewardVideo.getEcpm());
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onReward(String str) {
                LYRewardVideoAdapter.this.onRewardArrived(true, 0, (Map) null);
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onShow() {
                LYRewardVideoAdapter.this.onAdShow();
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onVideoEnd() {
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onVideoStart() {
            }
        });
        this.cjRewardVideo.loadAd(((AMPSRewardAdapter) this).mSpaceId);
    }

    public void showAd(Activity activity) {
        this.cjRewardVideo.showAd(activity);
    }

    public void startBid(Context context, AMPSAdapterModel aMPSAdapterModel, AMPSAdBiddingListener aMPSAdBiddingListener) {
        super.startBid(context, aMPSAdapterModel, aMPSAdBiddingListener);
        initSdk();
    }

    public void loadNetworkAd(Context context, AMPSAdapterModel aMPSAdapterModel, AMPSRewardVideoAdAdapterListener aMPSRewardVideoAdAdapterListener) {
        super.loadNetworkAd(context, aMPSAdapterModel, aMPSRewardVideoAdAdapterListener);
        if (!((AMPSRewardAdapter) this).isBidding || this.cjRewardVideo == null) {
            initSdk();
        } else {
            onAdLoad();
        }
    }
}
