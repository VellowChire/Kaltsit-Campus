package p007cj.mobile.help.beizi;

import android.view.View;
import xyz.adscope.amps.ad.nativead.adapter.AMPSNativeAdExpressListener;
import xyz.adscope.amps.ad.nativead.inter.AMPSNativeAdExpressInfo;

/* JADX INFO: loaded from: classes.dex */
public class LYNativeExpressInfo implements AMPSNativeAdExpressInfo {
    public View adView;
    public AMPSNativeAdExpressListener listener;
    public int price;

    public LYNativeExpressInfo(View view, int i) {
        this.adView = view;
        this.price = i;
    }

    public void destroy() {
        this.adView = null;
    }

    public int getECPM() {
        return this.price;
    }

    public AMPSNativeAdExpressListener getListener() {
        return this.listener;
    }

    public View getNativeExpressAdView() {
        return this.adView;
    }

    public void render() {
        this.listener.onRenderSuccess(this.adView, 0.0f, 0.0f);
    }

    public void setAMPSNativeAdExpressListener(AMPSNativeAdExpressListener aMPSNativeAdExpressListener) {
        this.listener = aMPSNativeAdExpressListener;
    }
}
