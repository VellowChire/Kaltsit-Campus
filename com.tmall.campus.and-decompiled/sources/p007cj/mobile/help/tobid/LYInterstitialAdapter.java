package p007cj.mobile.help.tobid;

import android.app.Activity;
import android.content.Context;
import com.windmill.sdk.base.WMAdapterError;
import com.windmill.sdk.custom.WMCustomInterstitialAdapter;
import com.windmill.sdk.models.BidPrice;
import java.util.HashMap;
import java.util.Map;
import p007cj.mobile.CJInterstitial;
import p007cj.mobile.listener.CJInterstitialListener;

/* JADX INFO: loaded from: classes.dex */
public class LYInterstitialAdapter extends WMCustomInterstitialAdapter {
    public CJInterstitial interstitial = new CJInterstitial();

    public void destroyAd() {
        this.interstitial.destroy();
    }

    public boolean isReady() {
        return this.interstitial.isValid();
    }

    public void loadAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.interstitial.loadAd(context, map2.get("placementId").toString(), new CJInterstitialListener() { // from class: cj.mobile.help.tobid.LYInterstitialAdapter.1
            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onClick() {
                LYInterstitialAdapter.this.callVideoAdClick();
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onClose() {
                LYInterstitialAdapter.this.callVideoAdClosed();
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onError(String str, String str2) {
                LYInterstitialAdapter.this.callLoadFail(new WMAdapterError(10004, str2));
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onLoad() {
                if (LYInterstitialAdapter.this.getBiddingType() == 1) {
                    LYInterstitialAdapter.this.callLoadBiddingSuccess(new BidPrice(LYInterstitialAdapter.this.interstitial.getEcpm() + "", BidPrice.CNY));
                }
                LYInterstitialAdapter.this.callLoadSuccess();
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onShow() {
                LYInterstitialAdapter.this.callVideoAdShow();
            }
        });
    }

    public void showAd(Activity activity, HashMap<String, String> map, Map<String, Object> map2) {
        this.interstitial.showAd(activity);
    }
}
