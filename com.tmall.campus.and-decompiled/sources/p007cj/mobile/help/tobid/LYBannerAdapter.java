package p007cj.mobile.help.tobid;

import android.content.Context;
import android.view.View;
import com.windmill.sdk.base.WMAdapterError;
import com.windmill.sdk.custom.WMCustomBannerAdapter;
import com.windmill.sdk.models.BidPrice;
import java.util.Map;
import p007cj.mobile.CJNativeExpress;
import p007cj.mobile.listener.CJNativeExpressListener;
import p007cj.mobile.utils.Utils;

/* JADX INFO: loaded from: classes.dex */
public class LYBannerAdapter extends WMCustomBannerAdapter {
    public CJNativeExpress express = new CJNativeExpress();
    public View expressView;

    public void destroyAd() {
        this.express.destroy();
    }

    public View getBannerView() {
        return this.expressView;
    }

    public boolean isReady() {
        return this.expressView != null;
    }

    public void loadAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.express.loadAd(context, Utils.dpToPx(context, ((Integer) map.get("ad_key_width")).intValue()), Utils.dpToPx(context, ((Integer) map.get("ad_key_height")).intValue()), map2.get("placementId").toString(), new CJNativeExpressListener() { // from class: cj.mobile.help.tobid.LYBannerAdapter.1
            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void loadSuccess(View view) {
                LYBannerAdapter.this.expressView = view;
                if (LYBannerAdapter.this.getBiddingType() == 1) {
                    LYBannerAdapter.this.callLoadBiddingSuccess(new BidPrice(LYBannerAdapter.this.express.getEcpm() + "", BidPrice.CNY));
                }
                LYBannerAdapter.this.callLoadSuccess();
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onClick(View view) {
                LYBannerAdapter.this.callBannerAdClick();
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onClose(View view) {
                LYBannerAdapter.this.callBannerAdClosed();
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onError(String str, String str2) {
                LYBannerAdapter.this.callLoadFail(new WMAdapterError(10004, str2));
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onShow(View view) {
                LYBannerAdapter.this.callBannerAdShow();
            }
        });
    }
}
