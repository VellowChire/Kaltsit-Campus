package p007cj.mobile.help.beizi;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import p007cj.mobile.CJNativeExpress;
import p007cj.mobile.listener.CJNativeExpressListener;
import xyz.adscope.amps.ad.nativead.adapter.AMPSNativeAdAdapterListener;
import xyz.adscope.amps.ad.nativead.adapter.AMPSNativeAdapter;
import xyz.adscope.amps.ad.nativead.inter.AMPSNativeAdExpressInfo;
import xyz.adscope.amps.common.AMPSError;
import xyz.adscope.amps.init.inter.IAMPSChannelInitCallBack;
import xyz.adscope.amps.inner.AMPSAdBiddingListener;
import xyz.adscope.amps.model.AMPSAdapterModel;

/* JADX INFO: loaded from: classes.dex */
public class LYNativeExpressAdapter extends AMPSNativeAdapter {
    public LYNativeExpressInfo adExpressInfo;
    public CJNativeExpress cjNativeExpress;

    public void destroy() {
        super.destroy();
        CJNativeExpress cJNativeExpress = this.cjNativeExpress;
        if (cJNativeExpress != null) {
            cJNativeExpress.destroy();
        }
    }

    public List<AMPSNativeAdExpressInfo> getNativeListInfo() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.adExpressInfo);
        return arrayList;
    }

    public void initSdk() {
        LYInitAdapter.getInstance().initSDK(((AMPSNativeAdapter) this).mInitAdapterConfig, new IAMPSChannelInitCallBack() { // from class: cj.mobile.help.beizi.LYNativeExpressAdapter.1
            public void failCallBack(AMPSError aMPSError) {
                LYNativeExpressAdapter.this.onAdFailed("init-error", aMPSError.getMessage());
            }

            public void successCallBack() {
                LYNativeExpressAdapter.this.loadAd();
            }
        });
    }

    public boolean isValid() {
        return this.adExpressInfo != null;
    }

    public void loadAd() {
        CJNativeExpress cJNativeExpress = new CJNativeExpress();
        this.cjNativeExpress = cJNativeExpress;
        cJNativeExpress.loadAd(((AMPSNativeAdapter) this).mContext, ((AMPSNativeAdapter) this).expressViewWidth, ((AMPSNativeAdapter) this).expressViewHeight, ((AMPSNativeAdapter) this).mSpaceId, new CJNativeExpressListener() { // from class: cj.mobile.help.beizi.LYNativeExpressAdapter.2
            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void loadSuccess(View view) {
                LYNativeExpressAdapter lYNativeExpressAdapter = LYNativeExpressAdapter.this;
                lYNativeExpressAdapter.adExpressInfo = new LYNativeExpressInfo(view, lYNativeExpressAdapter.cjNativeExpress.getEcpm());
                if (!((AMPSNativeAdapter) LYNativeExpressAdapter.this).isBidding) {
                    LYNativeExpressAdapter.this.onAdLoad();
                } else {
                    LYNativeExpressAdapter lYNativeExpressAdapter2 = LYNativeExpressAdapter.this;
                    lYNativeExpressAdapter2.onC2SBiddingSuccess(lYNativeExpressAdapter2.cjNativeExpress.getEcpm());
                }
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onClick(View view) {
                LYNativeExpressAdapter.this.onAdClicked();
                if (LYNativeExpressAdapter.this.adExpressInfo == null || LYNativeExpressAdapter.this.adExpressInfo.getListener() == null) {
                    return;
                }
                LYNativeExpressAdapter.this.adExpressInfo.getListener().onAdClicked();
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onClose(View view) {
                LYNativeExpressAdapter.this.onAdDismiss();
                if (LYNativeExpressAdapter.this.adExpressInfo == null || LYNativeExpressAdapter.this.adExpressInfo.getListener() == null) {
                    return;
                }
                LYNativeExpressAdapter.this.adExpressInfo.getListener().onAdClosed(view);
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onError(String str, String str2) {
                LYNativeExpressAdapter.this.onAdFailed(str, str2);
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onShow(View view) {
                LYNativeExpressAdapter.this.onAdShow();
                if (LYNativeExpressAdapter.this.adExpressInfo == null || LYNativeExpressAdapter.this.adExpressInfo.getListener() == null) {
                    return;
                }
                LYNativeExpressAdapter.this.adExpressInfo.getListener().onAdShow();
            }
        });
    }

    public void startBid(Context context, AMPSAdapterModel aMPSAdapterModel, AMPSAdBiddingListener aMPSAdBiddingListener) {
        super.startBid(context, aMPSAdapterModel, aMPSAdBiddingListener);
        initSdk();
    }

    public void loadNetworkAd(Context context, AMPSAdapterModel aMPSAdapterModel, AMPSNativeAdAdapterListener aMPSNativeAdAdapterListener) {
        super.loadNetworkAd(context, aMPSAdapterModel, aMPSNativeAdAdapterListener);
        if (!((AMPSNativeAdapter) this).isBidding || this.cjNativeExpress == null) {
            initSdk();
        } else {
            onAdLoad();
        }
    }
}
