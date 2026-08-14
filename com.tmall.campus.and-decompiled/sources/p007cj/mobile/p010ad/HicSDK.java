package p007cj.mobile.p010ad;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.hxad.sdk.ling.ic.bh.BHAdSdk;
import com.hxad.sdk.ling.ic.bh.ad.bean.BHAdInfo;
import com.hxad.sdk.ling.ic.bh.ad.impl.BHServiceAd;
import com.hxad.sdk.ling.ic.bh.ad.listener.BHBannerAdListener;
import com.hxad.sdk.ling.ic.bh.exception.BHAdError;
import p007cj.mobile.listener.CJIconListener;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;

/* JADX INFO: loaded from: classes.dex */
public class HicSDK {
    public int adType;
    public String adTypeStr;
    public String cjPosId;
    public Context context;
    public int deduct;
    public FrameLayout iconView;
    public boolean isBidding;
    public boolean isCallBack;
    public boolean isError;
    public boolean isShowClose;
    public NewLoadItemListener listener;
    public String posId;
    public int priceCpm;
    public String requestId;
    public final String plat = Common.hicStr;
    public boolean isShowFull = true;
    public boolean isVerticalPage = true;
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.HicSDK.1
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            String str = (String) message.obj;
            if (HicSDK.this.isCallBack) {
                return;
            }
            HicSDK.this.isError = true;
            HicSDK.this.isCallBack = true;
            LogUtils.logV(HicSDK.this.adTypeStr, "hic-" + str + "----timeOut");
            HttpUtils.httpTaskError(Common.hicStr, str, HicSDK.this.requestId, "timeOut");
            if (HicSDK.this.listener != null) {
                HicSDK.this.listener.onError(Common.hicStr, str);
            }
        }
    };

    public View getIconView() {
        return this.iconView;
    }

    public void init(Context context, String str, String str2) {
        if (str2 == null || str2.equals("")) {
            BHAdSdk.getInstance().setBHBaseHttp("http://ad.baihemob.com");
        } else {
            BHAdSdk.getInstance().setBHBaseHttp(str2);
        }
        BHAdSdk.getInstance().initBH(context, str);
    }

    public void loadIcon(Activity activity, final String str, final String str2, final String str3, final CJIconListener cJIconListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str2;
        String str4 = "Icon-load";
        if (this.isBidding) {
            str4 = "Icon-load-bidding";
        }
        LogUtils.logV(str4, "hic-" + str2);
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str3;
        this.context = activity;
        this.adType = AdType.Icon;
        this.adTypeStr = "Icon";
        HttpUtils.httpTaskRequest(Common.hicStr, str2, str3);
        if (this.context == null) {
            HttpUtils.httpTaskError(Common.hicStr, str2, str3, "context=null");
            LogUtils.logV(this.adTypeStr, "hic-" + str2 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.hicStr, str2);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str2;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        this.iconView = new FrameLayout(activity);
        final BHServiceAd bHServiceAd = new BHServiceAd(activity, this.iconView);
        bHServiceAd.setBHAdId(str2);
        if (this.isShowClose) {
            bHServiceAd.showCloseView();
        }
        bHServiceAd.setToggleFullLandingPage(this.isShowFull);
        bHServiceAd.setLandingPageDirection(this.isVerticalPage);
        bHServiceAd.setBHAdListener(new BHBannerAdListener() { // from class: cj.mobile.ad.HicSDK.2
            public void onAdClick(BHAdInfo bHAdInfo) {
                HttpUtils.httpTaskClick(HicSDK.this.context, str, Common.hicStr, str2, HicSDK.this.priceCpm, HicSDK.this.deduct, "", str3);
                CJIconListener cJIconListener2 = cJIconListener;
                if (cJIconListener2 != null) {
                    cJIconListener2.onClick();
                }
            }

            public void onAdClick(BHAdInfo bHAdInfo, String str5) {
            }

            public void onAdClose(BHAdInfo bHAdInfo) {
                CJIconListener cJIconListener2 = cJIconListener;
                if (cJIconListener2 != null) {
                    cJIconListener2.onClose();
                }
            }

            public void onAdExpose(BHAdInfo bHAdInfo) {
                HttpUtils.httpTaskShow(HicSDK.this.context, str, Common.hicStr, str2, HicSDK.this.priceCpm, HicSDK.this.deduct, "", str3, "", "", "");
                CJIconListener cJIconListener2 = cJIconListener;
                if (cJIconListener2 != null) {
                    cJIconListener2.onShow();
                }
            }

            public void onAdFailed(BHAdError bHAdError) {
                if (HicSDK.this.isCallBack) {
                    return;
                }
                HicSDK.this.isCallBack = true;
                HttpUtils.httpTaskError(Common.hicStr, str2, str3, Integer.valueOf(bHAdError.errorCode()));
                LogUtils.logV(HicSDK.this.adTypeStr, "hic-" + str2 + "-" + bHAdError.errorCode() + "---" + bHAdError.errorMsg());
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError(Common.hicStr, str2);
                }
            }

            public void onAdReceive(BHAdInfo bHAdInfo) {
                if (HicSDK.this.isCallBack) {
                    return;
                }
                HicSDK.this.isCallBack = true;
                if (bHServiceAd == null) {
                    HttpUtils.httpTaskError(Common.hicStr, str2, str3, "ad=null");
                    LogUtils.logV(HicSDK.this.adTypeStr, "hic-" + str2 + "-ad=null");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.hicStr, str2);
                        return;
                    }
                    return;
                }
                if (HicSDK.this.isBidding) {
                    if (bHServiceAd.getBHBidPrice() < HicSDK.this.priceCpm) {
                        HttpUtils.httpTaskError(Common.hicStr, str2, str3, "bidding-eCpm<后台设定");
                        LogUtils.logV(HicSDK.this.adTypeStr, "hic-" + str2 + "-" + bHServiceAd.getBHBidPrice() + "-bidding-eCpm<后台设定");
                        newLoadItemListener.onError(Common.hicStr, str2);
                        return;
                    }
                    HicSDK.this.priceCpm = bHServiceAd.getBHBidPrice();
                }
                HicSDK hicSDK = HicSDK.this;
                hicSDK.priceCpm = (int) (((double) hicSDK.priceCpm) * (((double) (10000 - HicSDK.this.deduct)) / 10000.0d));
                HttpUtils.httpTaskSuccess(Common.hicStr, HicSDK.this.priceCpm, HicSDK.this.deduct, str2, str3, "", "");
                NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                if (newLoadItemListener3 != null) {
                    newLoadItemListener3.onLoad(Common.hicStr, str2, HicSDK.this.priceCpm);
                }
            }
        });
        bHServiceAd.loadBHAd();
    }

    public HicSDK setDeduct(int i) {
        this.deduct = i;
        return this;
    }

    public HicSDK setInfo(boolean z, boolean z2, boolean z3) {
        this.isShowClose = z;
        this.isShowFull = z2;
        this.isVerticalPage = z3;
        return this;
    }

    public HicSDK setIsBidding(boolean z) {
        this.isBidding = z;
        return this;
    }

    public HicSDK setPriceCpm(int i) {
        this.priceCpm = i;
        return this;
    }
}
