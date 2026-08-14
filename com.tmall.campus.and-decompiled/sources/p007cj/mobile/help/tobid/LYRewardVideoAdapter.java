package p007cj.mobile.help.tobid;

import android.app.Activity;
import android.content.Context;
import com.windmill.sdk.base.WMAdapterError;
import com.windmill.sdk.custom.WMCustomRewardAdapter;
import com.windmill.sdk.models.BidPrice;
import java.util.HashMap;
import java.util.Map;
import p007cj.mobile.CJRewardVideo;
import p007cj.mobile.listener.CJRewardListener;

/* JADX INFO: loaded from: classes.dex */
public class LYRewardVideoAdapter extends WMCustomRewardAdapter {
    public CJRewardVideo rewardVideo = new CJRewardVideo();

    public void destroyAd() {
        this.rewardVideo.destroy();
    }

    public boolean isReady() {
        return this.rewardVideo.isValid();
    }

    public void loadAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        String string = map2.get("placementId").toString();
        this.rewardVideo.setMainActivity(context).setIsPreLoad(false);
        this.rewardVideo.setListener(new CJRewardListener() { // from class: cj.mobile.help.tobid.LYRewardVideoAdapter.1
            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClick() {
                LYRewardVideoAdapter.this.callVideoAdClick();
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClose() {
                LYRewardVideoAdapter.this.callVideoAdClosed();
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onError(String str, String str2) {
                LYRewardVideoAdapter.this.callLoadFail(new WMAdapterError(10004, str2));
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onLoad() {
                if (LYRewardVideoAdapter.this.getBiddingType() == 1) {
                    LYRewardVideoAdapter.this.callLoadBiddingSuccess(new BidPrice(LYRewardVideoAdapter.this.rewardVideo.getEcpm() + "", BidPrice.CNY));
                }
                LYRewardVideoAdapter.this.callLoadSuccess();
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onReward(String str) {
                LYRewardVideoAdapter.this.callVideoAdReward(true);
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onShow() {
                LYRewardVideoAdapter.this.callVideoAdShow();
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onVideoEnd() {
                LYRewardVideoAdapter.this.callVideoAdPlayComplete();
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onVideoStart() {
            }
        });
        this.rewardVideo.loadAd(string);
    }

    public void showAd(Activity activity, HashMap<String, String> map, Map<String, Object> map2) {
        this.rewardVideo.showAd(activity);
    }
}
