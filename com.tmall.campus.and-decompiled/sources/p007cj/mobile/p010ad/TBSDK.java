package p007cj.mobile.p010ad;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.windmill.sdk.WMAdConfig;
import com.windmill.sdk.WMCustomController;
import com.windmill.sdk.WindMillAd;
import com.windmill.sdk.WindMillError;
import com.windmill.sdk.models.AdInfo;
import com.windmill.sdk.splash.IWMSplashEyeAd;
import com.windmill.sdk.splash.WMSplashAd;
import com.windmill.sdk.splash.WMSplashAdListener;
import com.windmill.sdk.splash.WMSplashAdRequest;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;

/* JADX INFO: loaded from: classes.dex */
public class TBSDK {
    public int adType;
    public String adTypeStr;
    public String cjPosId;
    public Context context;
    public int deduct;
    public boolean isBidding;
    public NewLoadItemListener listener;
    public WMSplashAd mWindSplashAD;
    public final String plat = Common.tbStr;
    public String posId;
    public int priceCpm;
    public String requestId;

    public void init(final Context context, final String str) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.TBSDK.1
            @Override // java.lang.Runnable
            public void run() {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                WindMillAd windMillAdSharedAds = WindMillAd.sharedAds();
                windMillAdSharedAds.setPersonalizedAdvertisingOn(!Common.offPersonal);
                windMillAdSharedAds.startWithAppId(context, str, new WMAdConfig.Builder().customController(new WMCustomController() { // from class: cj.mobile.ad.TBSDK.1.2
                    public boolean isCanUseAppList() {
                        return Common.isCanUseAppList;
                    }
                }).build(), new WindMillAd.WindMillAdInitListener() { // from class: cj.mobile.ad.TBSDK.1.1
                    public void onInitFailed(int i, String str2) {
                        LogUtils.logV("init-sig", "ec:" + i + "-em:" + str2 + "-version-" + WindMillAd.getVersion() + SymbolExpUtil.SYMBOL_COLON + (System.currentTimeMillis() - jCurrentTimeMillis));
                    }

                    public void onInitSuccess() {
                        LogUtils.logV("init-sig", "version-" + WindMillAd.getVersion() + SymbolExpUtil.SYMBOL_COLON + (System.currentTimeMillis() - jCurrentTimeMillis));
                    }
                });
            }
        });
    }

    public void loadSplash(final Context context, final String str, final String str2, final String str3, int i, int i2, final CJSplashListener cJSplashListener, final NewLoadItemListener newLoadItemListener) {
        HttpUtils.httpTaskRequest(Common.tbStr, str2, str3);
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str3;
        this.posId = str2;
        this.context = context;
        this.adType = AdType.Splash;
        this.adTypeStr = MediationConstant.RIT_TYPE_SPLASH;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "tb-" + str2);
        if (this.context == null) {
            HttpUtils.httpTaskError(Common.tbStr, str2, str3, "context=null");
            LogUtils.logV(this.adTypeStr, "tb-" + str2 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.tbStr, str2);
                return;
            }
            return;
        }
        if (context instanceof Activity) {
            HashMap map = new HashMap();
            map.put("ad_key_width", Integer.valueOf(i));
            map.put("ad_key_height", Integer.valueOf(i2));
            WMSplashAd wMSplashAd = new WMSplashAd((Activity) context, new WMSplashAdRequest(str2, "", map), new WMSplashAdListener() { // from class: cj.mobile.ad.TBSDK.2
                public void onSplashAdClicked(AdInfo adInfo) {
                    HttpUtils.httpTaskClick(context, str, Common.tbStr, str2, TBSDK.this.priceCpm, TBSDK.this.deduct, "", str3);
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onClick();
                    }
                }

                public void onSplashAdFailToLoad(WindMillError windMillError, String str5) {
                    HttpUtils.httpTaskError(Common.tbStr, str2, str3, Integer.valueOf(windMillError.getErrorCode()));
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.tbStr, str2);
                    }
                    LogUtils.logV(TBSDK.this.adTypeStr, "tb-" + str2 + "-" + windMillError.getErrorCode());
                }

                public void onSplashAdFailToPresent(WindMillError windMillError, String str5) {
                }

                public void onSplashAdSuccessLoad(String str5) {
                    HttpUtils.httpTaskSuccess(Common.tbStr, TBSDK.this.priceCpm, TBSDK.this.deduct, str2, str3, "", "");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onLoad(Common.tbStr, str2, TBSDK.this.priceCpm);
                    }
                }

                public void onSplashAdSuccessPresent(AdInfo adInfo) {
                    try {
                        TBSDK.this.priceCpm = Integer.parseInt(adInfo.geteCPM());
                    } catch (Exception unused) {
                    }
                    HttpUtils.httpTaskShow(context, str, Common.tbStr, str2, TBSDK.this.priceCpm, TBSDK.this.deduct, "", str3, "", "", "");
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onShow();
                    }
                }

                public void onSplashClosed(AdInfo adInfo, IWMSplashEyeAd iWMSplashEyeAd) {
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onClose();
                    }
                }
            });
            this.mWindSplashAD = wMSplashAd;
            wMSplashAd.loadAdOnly();
            return;
        }
        HttpUtils.httpTaskError(Common.tbStr, str2, str3, "context!=Activity");
        LogUtils.logV(this.adTypeStr, "tb-" + str2 + "-context!=Activity");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.tbStr, str2);
        }
    }

    public TBSDK setDeduct(int i) {
        this.deduct = i;
        return this;
    }

    public TBSDK setIsBidding(boolean z) {
        this.isBidding = z;
        return this;
    }

    public TBSDK setPriceCpm(int i) {
        this.priceCpm = i;
        return this;
    }

    public void showSplash(ViewGroup viewGroup) {
        WMSplashAd wMSplashAd = this.mWindSplashAD;
        if (wMSplashAd != null) {
            wMSplashAd.showAd(viewGroup);
        }
    }
}
