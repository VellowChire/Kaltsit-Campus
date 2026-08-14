package p007cj.mobile.p010ad;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.qumeng.advlib.api.AiClkAdManager;
import com.qumeng.advlib.core.AdRequestParam;
import com.qumeng.advlib.core.IMultiAdObject;
import com.qumeng.advlib.core.IMultiAdRequest;
import com.qumeng.advlib.core.QMConfig;
import com.qumeng.advlib.core.QMCustomControl;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.CJMobileAd;
import p007cj.mobile.constants.RenderAdInfo;
import p007cj.mobile.listener.CJBannerListener;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.listener.CJMediaListener;
import p007cj.mobile.listener.CJNativeExpressListener;
import p007cj.mobile.listener.CJRenderListener;
import p007cj.mobile.listener.CJRewardListener;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.PhoneUtils;
import p007cj.mobile.utils.Utils;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class QuMengSDK {
    public IMultiAdObject adObject;
    public int adType;
    public String adTypeStr;
    public CJBannerListener bannerListener;
    public String biddingErrorCode;
    public String cjPosId;
    public Context context;
    public int deduct;
    public String desc;
    public String extend;
    public int height;
    public String imageUrl;
    public CJInterstitialListener interstitialListener;
    public boolean isBidding;
    public Boolean isCallBack;
    public boolean isServiceShow;
    public NewLoadItemListener listener;
    public CJNativeExpressListener nativeExpressListener;
    public String posId;
    public int priceCpm;
    public CJRenderListener renderListener;
    public IMultiAdRequest request;
    public String requestId;
    public AdRequestParam requestParam;
    public String resId;
    public CJRewardListener rewardListener;
    public CJSplashListener splashListener;
    public String title;
    public String userId;
    public int width;
    public RenderAdInfo renderAdInfo = new RenderAdInfo();
    public final String plat = Common.qumengStr;
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.QuMengSDK.1
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            if (QuMengSDK.this.isCallBack.booleanValue()) {
                return;
            }
            if (message.what == 111) {
                QuMengSDK.this.request = AiClkAdManager.getInstance().createAdRequest();
                if (QuMengSDK.this.request != null) {
                    QuMengSDK.this.request.invokeADV(QuMengSDK.this.requestParam);
                    return;
                }
                Message message2 = new Message();
                message2.what = 111;
                QuMengSDK.this.handler.sendMessageDelayed(message2, 300L);
                return;
            }
            String str = (String) message.obj;
            QuMengSDK.this.isCallBack = Boolean.TRUE;
            QuMengSDK.this.biddingErrorCode = "104";
            LogUtils.logV(QuMengSDK.this.adTypeStr, "qm-" + str + "----timeOut");
            HttpUtils.httpTaskError(Common.qumengStr, str, QuMengSDK.this.requestId, "timeOut");
            QuMengSDK.this.listener.onError(Common.qumengStr, str);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void setBean(IMultiAdObject iMultiAdObject) {
        this.renderAdInfo.setTitle(iMultiAdObject.getTitle());
        this.renderAdInfo.setDesc(iMultiAdObject.getDesc());
        this.renderAdInfo.setImgListUrls(iMultiAdObject.getImageUrls());
        if (iMultiAdObject.getImageUrls() != null && iMultiAdObject.getImageUrls().size() > 0) {
            this.renderAdInfo.setImgUrl(iMultiAdObject.getImageUrls().get(0));
        }
        this.renderAdInfo.setAdIconUrl(iMultiAdObject.getQMLogo());
        int materialType = iMultiAdObject.getMaterialType();
        if (materialType == 3) {
            this.renderAdInfo.setAdType(2);
        } else if (materialType == 4 || materialType == 9) {
            this.renderAdInfo.setAdType(3);
        } else {
            this.renderAdInfo.setAdType(1);
        }
        if (iMultiAdObject.getInteractionType() == 1) {
            this.renderAdInfo.setButtonText("去查看");
        } else {
            this.renderAdInfo.setButtonText("下载");
        }
        this.renderAdInfo.setAppName(iMultiAdObject.getAppName());
        if (iMultiAdObject.getAppInformation() != null) {
            this.renderAdInfo.setAppAuthorName(iMultiAdObject.getAppInformation().getDevelopers());
            this.renderAdInfo.setAppVersionName("");
        }
        this.renderAdInfo.setAppIconUrl(iMultiAdObject.getAppLogoUrl());
    }

    public void biddingFail(int i, String str) {
        String str2;
        if (!this.isBidding || this.adObject == null) {
            return;
        }
        str.hashCode();
        str2 = "gdt";
        switch (str) {
            case "bd":
                str2 = "baidu";
                break;
            case "ks":
                str2 = "kuaishou";
                break;
            case "qm":
                str2 = "qumeng";
                break;
            case "csj":
                str2 = "toutiao";
                break;
            case "gdt":
                break;
            case "sig":
                str2 = "sigmob";
                break;
            default:
                str2 = "other";
                break;
        }
        this.adObject.lossNotice((int) (((double) i) / ((10000.0d - ((double) this.deduct)) / 10000.0d)), this.biddingErrorCode, str2);
    }

    public void biddingSuccess(int i) {
        IMultiAdObject iMultiAdObject;
        if (!this.isBidding || (iMultiAdObject = this.adObject) == null) {
            return;
        }
        iMultiAdObject.winNotice((int) (((double) i) / ((10000.0d - ((double) this.deduct)) / 10000.0d)));
    }

    public void bindMediaView(Context context, ViewGroup viewGroup, final CJMediaListener cJMediaListener) {
        View videoView = this.adObject.getVideoView(context);
        this.adObject.setOnMediaStateListener(new IMultiAdObject.MediaStateListener() { // from class: cj.mobile.ad.QuMengSDK.17
            @Override // com.qumeng.advlib.core.IMultiAdObject.MediaStateListener
            public void onVideoCompleted() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoCompleted();
                }
            }

            @Override // com.qumeng.advlib.core.IMultiAdObject.MediaStateListener
            public void onVideoPause() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoPause();
                }
            }

            @Override // com.qumeng.advlib.core.IMultiAdObject.MediaStateListener
            public void onVideoReady() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoReady();
                }
            }

            @Override // com.qumeng.advlib.core.IMultiAdObject.MediaStateListener
            public void onVideoResume() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoResume();
                }
            }

            @Override // com.qumeng.advlib.core.IMultiAdObject.MediaStateListener
            public void onVideoStart() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoStart();
                }
            }

            @Override // com.qumeng.advlib.core.IMultiAdObject.MediaStateListener
            public void onVideoStop() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoStop();
                }
            }
        });
        viewGroup.addView(videoView);
    }

    public View bindRenderView(final Context context, ViewGroup viewGroup, List<View> list, final String str, final int i, final int i2, final CJRenderListener cJRenderListener) {
        this.adObject.bindEvent(viewGroup, list, new IMultiAdObject.ADEventListener() { // from class: cj.mobile.ad.QuMengSDK.16
            @Override // com.qumeng.advlib.core.IMultiAdObject.ADEventListener
            public void onADExposed() {
                HttpUtils.httpTaskShow(context, QuMengSDK.this.cjPosId, Common.qumengStr, str, i, i2, "", QuMengSDK.this.requestId, QuMengSDK.this.adObject.getRequestId(), "", "");
                CJRenderListener cJRenderListener2 = cJRenderListener;
                if (cJRenderListener2 != null) {
                    cJRenderListener2.onShow();
                }
            }

            @Override // com.qumeng.advlib.core.IMultiAdObject.ADEventListener
            public void onAdClick() {
                HttpUtils.httpTaskClick(context, QuMengSDK.this.cjPosId, Common.qumengStr, str, i, i2, "", QuMengSDK.this.requestId);
                CJRenderListener cJRenderListener2 = cJRenderListener;
                if (cJRenderListener2 != null) {
                    cJRenderListener2.onClick();
                }
            }

            @Override // com.qumeng.advlib.core.IMultiAdObject.ADEventListener
            public void onAdFailed(String str2) {
            }
        });
        return viewGroup;
    }

    public void destroy() {
        IMultiAdObject iMultiAdObject = this.adObject;
        if (iMultiAdObject != null) {
            iMultiAdObject.destroy();
            if (this.adType == AdType.Interstitial) {
                AiClkAdManager.getInstance().closeInteractionAd(this.adObject);
            }
        }
    }

    public String getDesc() {
        return this.desc;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public View getNativeExpressView() {
        if (this.adObject == null) {
            return null;
        }
        final ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.context).inflate(C1244R.layout.ly_hailiang_native_express, (ViewGroup) null).findViewById(C1244R.id.rl_native);
        this.adObject.setADStateListener(new IMultiAdObject.ADStateListener() { // from class: cj.mobile.ad.QuMengSDK.10
            @Override // com.qumeng.advlib.core.IMultiAdObject.ADStateListener
            public void onAdEvent(int i, @NonNull Bundle bundle) {
                if (i == 2) {
                    QuMengSDK.this.nativeExpressListener.onClose(viewGroup);
                }
            }
        });
        this.adObject.bindView(viewGroup, new IMultiAdObject.ADEventListener() { // from class: cj.mobile.ad.QuMengSDK.11
            @Override // com.qumeng.advlib.core.IMultiAdObject.ADEventListener
            public void onADExposed() {
                Context context = QuMengSDK.this.context;
                String str = QuMengSDK.this.cjPosId;
                String str2 = QuMengSDK.this.posId;
                int i = QuMengSDK.this.priceCpm;
                int i2 = QuMengSDK.this.deduct;
                String str3 = QuMengSDK.this.userId;
                String str4 = QuMengSDK.this.requestId;
                QuMengSDK quMengSDK = QuMengSDK.this;
                HttpUtils.httpTaskShow(context, str, Common.qumengStr, str2, i, i2, str3, str4, quMengSDK.getPrid(quMengSDK.adObject), QuMengSDK.this.imageUrl, QuMengSDK.this.resId);
                QuMengSDK.this.nativeExpressListener.onShow(viewGroup);
            }

            @Override // com.qumeng.advlib.core.IMultiAdObject.ADEventListener
            public void onAdClick() {
                HttpUtils.httpTaskClick(QuMengSDK.this.context, QuMengSDK.this.cjPosId, Common.qumengStr, QuMengSDK.this.posId, QuMengSDK.this.priceCpm, QuMengSDK.this.deduct, QuMengSDK.this.userId, QuMengSDK.this.requestId);
                QuMengSDK.this.nativeExpressListener.onClick(viewGroup);
            }

            @Override // com.qumeng.advlib.core.IMultiAdObject.ADEventListener
            public void onAdFailed(String str) {
            }
        });
        return viewGroup;
    }

    public int getPriceCpm() {
        return this.priceCpm;
    }

    public String getPrid(IMultiAdObject iMultiAdObject) {
        try {
            return iMultiAdObject.getRequestId();
        } catch (Exception unused) {
            return "unknown";
        }
    }

    public RenderAdInfo getRenderAdInfo() {
        return this.renderAdInfo;
    }

    public IMultiAdObject getRenderNativeData() {
        return this.adObject;
    }

    public String getResId() {
        return this.resId;
    }

    public String getTitle() {
        return this.title;
    }

    public void init(final Context context) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.QuMengSDK.2
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                QuMengSDK.this.offPersonal(Common.offPersonal);
                AiClkAdManager.getInstance().init(new QMConfig.Builder().customControl(new QMCustomControl() { // from class: cj.mobile.ad.QuMengSDK.2.1
                    @Override // com.qumeng.advlib.core.QMCustomControl
                    public String getAndroidId() {
                        return Common.androidId;
                    }

                    @Override // com.qumeng.advlib.core.QMCustomControl
                    public List<PackageInfo> getAppList() {
                        if (Common.isCanUseAppList) {
                            return null;
                        }
                        return CJMobileAd.getAppList();
                    }

                    @Override // com.qumeng.advlib.core.QMCustomControl
                    public Map<String, Object> getCustomConfig() {
                        HashMap map = new HashMap();
                        map.put("lt_bt", "1");
                        return map;
                    }

                    @Override // com.qumeng.advlib.core.QMCustomControl
                    public String getDevImei() {
                        return PhoneUtils.getImei(context);
                    }

                    @Override // com.qumeng.advlib.core.QMCustomControl
                    public String getOaid() {
                        return PhoneUtils.getOaid(context);
                    }

                    @Override // com.qumeng.advlib.core.QMCustomControl
                    public boolean isCanUseAndroidId() {
                        return !Common.privacyCompliance;
                    }

                    @Override // com.qumeng.advlib.core.QMCustomControl
                    public boolean isCanUseAppList() {
                        return Common.isCanUseAppList;
                    }

                    @Override // com.qumeng.advlib.core.QMCustomControl
                    public boolean isCanUseBootId() {
                        return false;
                    }

                    @Override // com.qumeng.advlib.core.QMCustomControl
                    public boolean isCanUsePhoneState() {
                        return !Common.privacyCompliance;
                    }
                }).build(context));
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Common.isInitSuccessQM = 1;
                AiClkAdManager.getInstance().setTwistSwitch(Common.isOpenShake);
                LogUtils.logV("init-qm", "version-" + AiClkAdManager.getSdkVersion() + SymbolExpUtil.SYMBOL_COLON + (jCurrentTimeMillis2 - jCurrentTimeMillis));
            }
        });
    }

    public void loadBanner(Context context, String str, final String str2, final String str3, int i, int i2, CJBannerListener cJBannerListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str3;
        this.bannerListener = cJBannerListener;
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.context = context;
        this.adType = AdType.Banner;
        this.adTypeStr = "banner";
        this.width = i;
        this.height = i2;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "qm-" + str3);
        HttpUtils.httpTaskRequest(Common.qumengStr, str3, str2);
        if (context == null) {
            HttpUtils.httpTaskError(Common.qumengStr, str3, str2, "context=null");
            LogUtils.logV(this.adTypeStr, "qm-" + str3 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.qumengStr, str3);
                return;
            }
            return;
        }
        this.isCallBack = Boolean.FALSE;
        Message message = new Message();
        message.obj = str3;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        this.biddingErrorCode = "101";
        this.request = AiClkAdManager.getInstance().createAdRequest();
        AdRequestParam adRequestParamBuild = new AdRequestParam.Builder().adslotID(str3).adType(3).adLoadListener(new AdRequestParam.ADLoadListener() { // from class: cj.mobile.ad.QuMengSDK.12
            @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
            public void onADLoaded(IMultiAdObject iMultiAdObject) {
                if (QuMengSDK.this.isCallBack.booleanValue()) {
                    return;
                }
                QuMengSDK.this.isCallBack = Boolean.TRUE;
                QuMengSDK.this.adObject = iMultiAdObject;
                if (QuMengSDK.this.isBidding && QuMengSDK.this.adObject.getECPM() > 0) {
                    int ecpm = QuMengSDK.this.adObject.getECPM();
                    if (ecpm < QuMengSDK.this.priceCpm) {
                        QuMengSDK.this.biddingErrorCode = "100";
                        HttpUtils.httpTaskError(Common.qumengStr, str3, str2, "bidding-eCpm<后台设定");
                        LogUtils.logV(QuMengSDK.this.adTypeStr, "qm-" + str3 + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.qumengStr, str3);
                            return;
                        }
                        return;
                    }
                    QuMengSDK.this.priceCpm = ecpm;
                }
                QuMengSDK quMengSDK = QuMengSDK.this;
                quMengSDK.priceCpm = (int) (((double) quMengSDK.priceCpm) * (((double) (10000 - QuMengSDK.this.deduct)) / 10000.0d));
                if (QuMengSDK.this.adObject.getImageUrls() != null && QuMengSDK.this.adObject.getImageUrls().size() > 0) {
                    QuMengSDK quMengSDK2 = QuMengSDK.this;
                    quMengSDK2.imageUrl = quMengSDK2.adObject.getImageUrls().get(0);
                }
                QuMengSDK quMengSDK3 = QuMengSDK.this;
                quMengSDK3.title = quMengSDK3.adObject.getTitle();
                QuMengSDK quMengSDK4 = QuMengSDK.this;
                quMengSDK4.desc = quMengSDK4.adObject.getDesc();
                QuMengSDK.this.resId = QuMengSDK.this.adObject.getIdeaId() + "";
                HttpUtils.httpTaskSuccess(Common.qumengStr, QuMengSDK.this.priceCpm, QuMengSDK.this.deduct, str3, str2, QuMengSDK.this.imageUrl, QuMengSDK.this.resId);
                NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                if (newLoadItemListener3 != null) {
                    newLoadItemListener3.onLoad(Common.qumengStr, str3, QuMengSDK.this.priceCpm);
                }
            }

            @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
            public void onAdFailed(String str5) {
                if (QuMengSDK.this.isCallBack.booleanValue()) {
                    return;
                }
                QuMengSDK.this.isCallBack = Boolean.TRUE;
                HttpUtils.httpTaskError(Common.qumengStr, str3, str2, str5);
                LogUtils.logV(QuMengSDK.this.adTypeStr, "qm-" + str3 + "-" + str5);
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError(Common.qumengStr, str3);
                }
            }
        }).build();
        IMultiAdRequest iMultiAdRequest = this.request;
        if (iMultiAdRequest != null) {
            iMultiAdRequest.invokeADV(adRequestParamBuild);
            return;
        }
        this.isCallBack = Boolean.TRUE;
        HttpUtils.httpTaskError(Common.qumengStr, str3, str2, "IMultiAdRequest=null");
        LogUtils.logV(this.adTypeStr, "qm-" + str3 + "-IMultiAdRequest=null");
        newLoadItemListener.onError(Common.qumengStr, str3);
    }

    public void loadInterstitial(Context context, String str, final String str2, final String str3, CJInterstitialListener cJInterstitialListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str2;
        this.interstitialListener = cJInterstitialListener;
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str3;
        this.context = context;
        this.adType = AdType.Interstitial;
        this.adTypeStr = MediationConstant.RIT_TYPE_INTERSTITIAL;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "qm-" + str2);
        HttpUtils.httpTaskRequest(Common.qumengStr, str2, str3);
        if (context == null) {
            HttpUtils.httpTaskError(Common.qumengStr, str2, str3, "context=null");
            LogUtils.logV(this.adTypeStr, "qm-" + str2 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.qumengStr, str2);
                return;
            }
            return;
        }
        this.isCallBack = Boolean.FALSE;
        Message message = new Message();
        message.obj = str2;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        this.biddingErrorCode = "101";
        this.request = AiClkAdManager.getInstance().createAdRequest();
        AdRequestParam adRequestParamBuild = new AdRequestParam.Builder().adslotID(str2).adType(2).adLoadListener(new AdRequestParam.ADLoadListener() { // from class: cj.mobile.ad.QuMengSDK.5
            @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
            public void onADLoaded(IMultiAdObject iMultiAdObject) {
                if (QuMengSDK.this.isCallBack.booleanValue()) {
                    return;
                }
                QuMengSDK.this.isCallBack = Boolean.TRUE;
                QuMengSDK.this.adObject = iMultiAdObject;
                if (QuMengSDK.this.adObject == null) {
                    HttpUtils.httpTaskError(Common.qumengStr, str2, str3, "AD=null");
                    LogUtils.logV(QuMengSDK.this.adTypeStr, "qm-" + str2 + "-AD=null");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.qumengStr, str2);
                        return;
                    }
                    return;
                }
                if (QuMengSDK.this.isBidding && QuMengSDK.this.adObject.getECPM() > 0) {
                    int ecpm = QuMengSDK.this.adObject.getECPM();
                    if (ecpm < QuMengSDK.this.priceCpm) {
                        QuMengSDK.this.biddingErrorCode = "100";
                        HttpUtils.httpTaskError(Common.qumengStr, str2, str3, "bidding-eCpm<后台设定");
                        LogUtils.logV(QuMengSDK.this.adTypeStr, "qm-" + str2 + "-bidding-eCpm<后台设定");
                        newLoadItemListener.onError(Common.qumengStr, str2);
                        return;
                    }
                    QuMengSDK.this.priceCpm = ecpm;
                }
                if (QuMengSDK.this.adObject.getImageUrls() != null && QuMengSDK.this.adObject.getImageUrls().size() > 0) {
                    QuMengSDK quMengSDK = QuMengSDK.this;
                    quMengSDK.imageUrl = quMengSDK.adObject.getImageUrls().get(0);
                }
                QuMengSDK quMengSDK2 = QuMengSDK.this;
                quMengSDK2.title = quMengSDK2.adObject.getTitle();
                QuMengSDK quMengSDK3 = QuMengSDK.this;
                quMengSDK3.desc = quMengSDK3.adObject.getDesc();
                QuMengSDK.this.resId = QuMengSDK.this.adObject.getIdeaId() + "";
                QuMengSDK quMengSDK4 = QuMengSDK.this;
                quMengSDK4.priceCpm = (int) (((double) quMengSDK4.priceCpm) * (((double) (10000 - QuMengSDK.this.deduct)) / 10000.0d));
                HttpUtils.httpTaskSuccess(Common.qumengStr, QuMengSDK.this.priceCpm, QuMengSDK.this.deduct, str2, str3, QuMengSDK.this.imageUrl, QuMengSDK.this.resId);
                newLoadItemListener.onLoad(Common.qumengStr, str2, QuMengSDK.this.priceCpm);
            }

            @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
            public void onAdFailed(String str5) {
                if (QuMengSDK.this.isCallBack.booleanValue()) {
                    return;
                }
                QuMengSDK.this.isCallBack = Boolean.TRUE;
                HttpUtils.httpTaskError(Common.qumengStr, str2, str3, str5);
                LogUtils.logV(MediationConstant.RIT_TYPE_INTERSTITIAL, "qm-" + str2 + "-" + str5);
                newLoadItemListener.onError(Common.qumengStr, str2);
            }
        }).build();
        this.requestParam = adRequestParamBuild;
        IMultiAdRequest iMultiAdRequest = this.request;
        if (iMultiAdRequest != null) {
            iMultiAdRequest.invokeADV(adRequestParamBuild);
            return;
        }
        Message message2 = new Message();
        message2.what = 111;
        this.handler.sendMessageDelayed(message2, 300L);
    }

    public void loadNativeExpress(Context context, String str, final String str2, final String str3, int i, int i2, CJNativeExpressListener cJNativeExpressListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str3;
        this.nativeExpressListener = cJNativeExpressListener;
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.context = context;
        this.adType = AdType.NativeExpress;
        this.adTypeStr = "nativeExpress";
        this.width = i;
        this.height = i2;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "qm-" + str3);
        HttpUtils.httpTaskRequest(Common.qumengStr, str3, str2);
        if (context == null) {
            HttpUtils.httpTaskError(Common.qumengStr, str3, str2, "context=null");
            LogUtils.logV(this.adTypeStr, "qm-" + str3 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.qumengStr, str3);
                return;
            }
            return;
        }
        this.isCallBack = Boolean.FALSE;
        Message message = new Message();
        message.obj = str3;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        this.biddingErrorCode = "101";
        this.request = AiClkAdManager.getInstance().createAdRequest();
        AdRequestParam adRequestParamBuild = new AdRequestParam.Builder().adslotID(str3).adType(3).adLoadListener(new AdRequestParam.ADLoadListener() { // from class: cj.mobile.ad.QuMengSDK.9
            @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
            public void onADLoaded(IMultiAdObject iMultiAdObject) {
                if (QuMengSDK.this.isCallBack.booleanValue()) {
                    return;
                }
                QuMengSDK.this.isCallBack = Boolean.TRUE;
                QuMengSDK.this.adObject = iMultiAdObject;
                if (QuMengSDK.this.adObject == null) {
                    HttpUtils.httpTaskError(Common.qumengStr, str3, str2, "AD=null");
                    LogUtils.logV(QuMengSDK.this.adTypeStr, "qm-" + str3 + "-AD=null");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.qumengStr, str3);
                        return;
                    }
                    return;
                }
                if (QuMengSDK.this.isBidding && QuMengSDK.this.adObject.getECPM() > 0) {
                    int ecpm = QuMengSDK.this.adObject.getECPM();
                    if (ecpm < QuMengSDK.this.priceCpm) {
                        QuMengSDK.this.biddingErrorCode = "100";
                        HttpUtils.httpTaskError(Common.qumengStr, str3, str2, "bidding-eCpm<后台设定");
                        LogUtils.logV(QuMengSDK.this.adTypeStr, "qm-" + str3 + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                        if (newLoadItemListener3 != null) {
                            newLoadItemListener3.onError(Common.qumengStr, str3);
                            return;
                        }
                        return;
                    }
                    QuMengSDK.this.priceCpm = ecpm;
                }
                QuMengSDK quMengSDK = QuMengSDK.this;
                quMengSDK.priceCpm = (int) (((double) quMengSDK.priceCpm) * (((double) (10000 - QuMengSDK.this.deduct)) / 10000.0d));
                if (QuMengSDK.this.adObject.getImageUrls() != null && QuMengSDK.this.adObject.getImageUrls().size() > 0) {
                    QuMengSDK quMengSDK2 = QuMengSDK.this;
                    quMengSDK2.imageUrl = quMengSDK2.adObject.getImageUrls().get(0);
                }
                QuMengSDK quMengSDK3 = QuMengSDK.this;
                quMengSDK3.title = quMengSDK3.adObject.getTitle();
                QuMengSDK quMengSDK4 = QuMengSDK.this;
                quMengSDK4.desc = quMengSDK4.adObject.getDesc();
                QuMengSDK.this.resId = QuMengSDK.this.adObject.getIdeaId() + "";
                HttpUtils.httpTaskSuccess(Common.qumengStr, QuMengSDK.this.priceCpm, QuMengSDK.this.deduct, str3, str2, QuMengSDK.this.imageUrl, QuMengSDK.this.resId);
                NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                if (newLoadItemListener4 != null) {
                    newLoadItemListener4.onLoad(Common.qumengStr, str3, QuMengSDK.this.priceCpm);
                }
            }

            @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
            public void onAdFailed(String str5) {
                if (QuMengSDK.this.isCallBack.booleanValue()) {
                    return;
                }
                QuMengSDK.this.isCallBack = Boolean.TRUE;
                HttpUtils.httpTaskError(Common.qumengStr, str3, str2, str5);
                LogUtils.logV(QuMengSDK.this.adTypeStr, "qm-" + str3 + "-" + str5);
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError(Common.qumengStr, str3);
                }
            }
        }).build();
        IMultiAdRequest iMultiAdRequest = this.request;
        if (iMultiAdRequest != null) {
            iMultiAdRequest.invokeADV(adRequestParamBuild);
            return;
        }
        this.isCallBack = Boolean.TRUE;
        HttpUtils.httpTaskError(Common.qumengStr, str3, str2, "IMultiAdRequest=null");
        LogUtils.logV(this.adTypeStr, "qm-" + str3 + "-IMultiAdRequest=null");
        newLoadItemListener.onError(Common.qumengStr, str3);
    }

    public void loadRenderNative(Context context, String str, final String str2, final String str3, CJRenderListener cJRenderListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str2;
        this.renderListener = cJRenderListener;
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str3;
        this.context = context;
        this.adType = AdType.RenderNative;
        this.adTypeStr = "renderNative";
        this.width = this.width;
        this.height = this.height;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "qm-" + str2);
        HttpUtils.httpTaskRequest(Common.qumengStr, str2, str3);
        if (context == null) {
            HttpUtils.httpTaskError(Common.qumengStr, str2, str3, "context=null");
            LogUtils.logV(this.adTypeStr, "qm-" + str2 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.qumengStr, str2);
                return;
            }
            return;
        }
        this.isCallBack = Boolean.FALSE;
        Message message = new Message();
        message.obj = str2;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        this.biddingErrorCode = "101";
        this.request = AiClkAdManager.getInstance().createAdRequest();
        AdRequestParam adRequestParamBuild = new AdRequestParam.Builder().adslotID(str2).adType(3).adLoadListener(new AdRequestParam.ADLoadListener() { // from class: cj.mobile.ad.QuMengSDK.15
            @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
            public void onADLoaded(IMultiAdObject iMultiAdObject) {
                if (QuMengSDK.this.isCallBack.booleanValue()) {
                    return;
                }
                QuMengSDK.this.isCallBack = Boolean.TRUE;
                QuMengSDK.this.adObject = iMultiAdObject;
                if (QuMengSDK.this.isBidding && QuMengSDK.this.adObject.getECPM() > 0) {
                    int ecpm = QuMengSDK.this.adObject.getECPM();
                    if (ecpm < QuMengSDK.this.priceCpm) {
                        QuMengSDK.this.biddingErrorCode = "100";
                        HttpUtils.httpTaskError(Common.qumengStr, str2, str3, "bidding-eCpm<后台设定");
                        LogUtils.logV(QuMengSDK.this.adTypeStr, "qm-" + str2 + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.qumengStr, str2);
                            return;
                        }
                        return;
                    }
                    QuMengSDK.this.priceCpm = ecpm;
                }
                QuMengSDK quMengSDK = QuMengSDK.this;
                quMengSDK.priceCpm = (int) (((double) quMengSDK.priceCpm) * (((double) (10000 - QuMengSDK.this.deduct)) / 10000.0d));
                if (QuMengSDK.this.adObject.getImageUrls() != null && QuMengSDK.this.adObject.getImageUrls().size() > 0) {
                    QuMengSDK quMengSDK2 = QuMengSDK.this;
                    quMengSDK2.imageUrl = quMengSDK2.adObject.getImageUrls().get(0);
                }
                QuMengSDK quMengSDK3 = QuMengSDK.this;
                quMengSDK3.title = quMengSDK3.adObject.getTitle();
                QuMengSDK quMengSDK4 = QuMengSDK.this;
                quMengSDK4.desc = quMengSDK4.adObject.getDesc();
                QuMengSDK.this.resId = QuMengSDK.this.adObject.getIdeaId() + "";
                HttpUtils.httpTaskSuccess(Common.qumengStr, QuMengSDK.this.priceCpm, QuMengSDK.this.deduct, str2, str3, QuMengSDK.this.imageUrl, QuMengSDK.this.resId);
                QuMengSDK quMengSDK5 = QuMengSDK.this;
                quMengSDK5.setBean(quMengSDK5.adObject);
                NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                if (newLoadItemListener3 != null) {
                    newLoadItemListener3.onLoad(Common.qumengStr, str2, QuMengSDK.this.priceCpm);
                }
            }

            @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
            public void onAdFailed(String str5) {
                if (QuMengSDK.this.isCallBack.booleanValue()) {
                    return;
                }
                QuMengSDK.this.isCallBack = Boolean.TRUE;
                HttpUtils.httpTaskError(Common.qumengStr, str2, str3, str5);
                LogUtils.logV(QuMengSDK.this.adTypeStr, "qm-" + str2 + "-" + str5);
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError(Common.qumengStr, str2);
                }
            }
        }).build();
        IMultiAdRequest iMultiAdRequest = this.request;
        if (iMultiAdRequest != null) {
            iMultiAdRequest.invokeADV(adRequestParamBuild);
            return;
        }
        this.isCallBack = Boolean.TRUE;
        HttpUtils.httpTaskError(Common.qumengStr, str2, str3, "IMultiAdRequest=null");
        LogUtils.logV(this.adTypeStr, "qm-" + str2 + "-IMultiAdRequest=null");
        newLoadItemListener.onError(Common.qumengStr, str2);
    }

    public void loadRewardVideo(Context context, final String str, String str2, final String str3, CJRewardListener cJRewardListener, final NewLoadItemListener newLoadItemListener) {
        this.cjPosId = str2;
        this.posId = str;
        this.requestId = str3;
        this.rewardListener = cJRewardListener;
        this.listener = newLoadItemListener;
        this.context = context;
        this.adType = AdType.Reward;
        this.adTypeStr = "reward";
        String str4 = "reward-load";
        if (this.isBidding) {
            str4 = "reward-load-bidding";
        }
        LogUtils.logV(str4, "qm-" + str);
        HttpUtils.httpTaskRequest(Common.qumengStr, str, str3);
        if (context == null) {
            HttpUtils.httpTaskError(Common.qumengStr, str, str3, "context=null");
            LogUtils.logV(this.adTypeStr, "qm-" + str + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.qumengStr, str);
                return;
            }
            return;
        }
        this.biddingErrorCode = "101";
        this.isCallBack = Boolean.FALSE;
        Message message = new Message();
        message.obj = str;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        IMultiAdRequest iMultiAdRequestCreateAdRequest = AiClkAdManager.getInstance().createAdRequest();
        AdRequestParam adRequestParamBuild = new AdRequestParam.Builder().adslotID(str).adType(4).adLoadListener(new AdRequestParam.ADLoadListener() { // from class: cj.mobile.ad.QuMengSDK.7
            @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
            public void onADLoaded(IMultiAdObject iMultiAdObject) {
                if (QuMengSDK.this.isCallBack.booleanValue()) {
                    return;
                }
                QuMengSDK.this.isCallBack = Boolean.TRUE;
                QuMengSDK.this.adObject = iMultiAdObject;
                if (QuMengSDK.this.adObject == null) {
                    HttpUtils.httpTaskError(Common.qumengStr, str, str3, "AD=null");
                    LogUtils.logV(QuMengSDK.this.adTypeStr, "qm-" + str + "-AD=null");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.qumengStr, str);
                        return;
                    }
                    return;
                }
                if (QuMengSDK.this.isBidding && QuMengSDK.this.adObject.getECPM() > 0) {
                    int ecpm = QuMengSDK.this.adObject.getECPM();
                    if (ecpm < QuMengSDK.this.priceCpm) {
                        QuMengSDK.this.biddingErrorCode = "100";
                        HttpUtils.httpTaskError(Common.qumengStr, str, str3, "bidding-eCpm<后台设定");
                        LogUtils.logV(QuMengSDK.this.adTypeStr, "qm-" + str + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                        if (newLoadItemListener3 != null) {
                            newLoadItemListener3.onError(Common.qumengStr, str);
                            return;
                        }
                        return;
                    }
                    QuMengSDK.this.priceCpm = ecpm;
                }
                QuMengSDK quMengSDK = QuMengSDK.this;
                quMengSDK.priceCpm = (int) (((double) quMengSDK.priceCpm) * (((double) (10000 - QuMengSDK.this.deduct)) / 10000.0d));
                if (QuMengSDK.this.adObject.getImageUrls() != null && QuMengSDK.this.adObject.getImageUrls().size() > 0) {
                    QuMengSDK quMengSDK2 = QuMengSDK.this;
                    quMengSDK2.imageUrl = quMengSDK2.adObject.getImageUrls().get(0);
                }
                QuMengSDK quMengSDK3 = QuMengSDK.this;
                quMengSDK3.title = quMengSDK3.adObject.getTitle();
                QuMengSDK quMengSDK4 = QuMengSDK.this;
                quMengSDK4.desc = quMengSDK4.adObject.getDesc();
                QuMengSDK.this.resId = QuMengSDK.this.adObject.getIdeaId() + "";
                HttpUtils.httpTaskSuccess(Common.qumengStr, QuMengSDK.this.priceCpm, QuMengSDK.this.deduct, str, str3, QuMengSDK.this.imageUrl, QuMengSDK.this.resId);
                NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                if (newLoadItemListener4 != null) {
                    newLoadItemListener4.onLoad(Common.qumengStr, str, QuMengSDK.this.priceCpm);
                }
            }

            @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
            public void onAdFailed(String str5) {
                if (QuMengSDK.this.isCallBack.booleanValue()) {
                    return;
                }
                QuMengSDK.this.isCallBack = Boolean.TRUE;
                HttpUtils.httpTaskError(Common.qumengStr, str, str3, str5);
                LogUtils.logV(QuMengSDK.this.adTypeStr, "qm-" + str + "-" + str5);
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError(Common.qumengStr, str);
                }
            }
        }).build();
        if (iMultiAdRequestCreateAdRequest != null) {
            iMultiAdRequestCreateAdRequest.invokeADV(adRequestParamBuild);
            return;
        }
        this.isCallBack = Boolean.TRUE;
        HttpUtils.httpTaskError(Common.qumengStr, str, str3, "IMultiAdRequest=null");
        LogUtils.logV(this.adTypeStr, "qm-" + str + "-IMultiAdRequest=null");
        newLoadItemListener.onError(Common.qumengStr, str);
    }

    public void loadSplash(Context context, String str, final String str2, final String str3, CJSplashListener cJSplashListener, final NewLoadItemListener newLoadItemListener) {
        this.splashListener = cJSplashListener;
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.posId = str2;
        this.requestId = str3;
        this.context = context;
        this.adType = AdType.Splash;
        this.adTypeStr = MediationConstant.RIT_TYPE_SPLASH;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "qm-" + str2);
        HttpUtils.httpTaskRequest(Common.qumengStr, str2, str3);
        if (this.context == null) {
            HttpUtils.httpTaskError(Common.qumengStr, str2, str3, "context=null");
            LogUtils.logV(this.adTypeStr, "qm-" + str2 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.qumengStr, str2);
                return;
            }
            return;
        }
        this.isCallBack = Boolean.FALSE;
        Message message = new Message();
        message.obj = str2;
        this.biddingErrorCode = "101";
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        this.request = AiClkAdManager.getInstance().createAdRequest();
        AdRequestParam adRequestParamBuild = new AdRequestParam.Builder().adslotID(str2).adType(6).adLoadListener(new AdRequestParam.ADLoadListener() { // from class: cj.mobile.ad.QuMengSDK.3
            @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
            public void onADLoaded(IMultiAdObject iMultiAdObject) {
                if (QuMengSDK.this.isCallBack.booleanValue()) {
                    return;
                }
                QuMengSDK.this.isCallBack = Boolean.TRUE;
                QuMengSDK.this.adObject = iMultiAdObject;
                if (QuMengSDK.this.adObject == null) {
                    HttpUtils.httpTaskError(Common.qumengStr, str2, str3, "AD=null");
                    LogUtils.logV(QuMengSDK.this.adTypeStr, "qm-" + str2 + "-AD=null");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.qumengStr, str2);
                        return;
                    }
                    return;
                }
                if (QuMengSDK.this.isBidding && QuMengSDK.this.adObject.getECPM() > 0) {
                    int ecpm = QuMengSDK.this.adObject.getECPM();
                    if (ecpm < QuMengSDK.this.priceCpm) {
                        QuMengSDK.this.biddingErrorCode = "100";
                        HttpUtils.httpTaskError(Common.qumengStr, str2, str3, "bidding-eCpm<后台设定");
                        LogUtils.logV(QuMengSDK.this.adTypeStr, "qm-" + str2 + "-bidding-eCpm<后台设定");
                        newLoadItemListener.onError(Common.qumengStr, str2);
                        return;
                    }
                    QuMengSDK.this.priceCpm = ecpm;
                }
                QuMengSDK quMengSDK = QuMengSDK.this;
                quMengSDK.priceCpm = (int) (((double) quMengSDK.priceCpm) * (((double) (10000 - QuMengSDK.this.deduct)) / 10000.0d));
                if (QuMengSDK.this.adObject.getImageUrls() != null && QuMengSDK.this.adObject.getImageUrls().size() > 0) {
                    QuMengSDK quMengSDK2 = QuMengSDK.this;
                    quMengSDK2.imageUrl = quMengSDK2.adObject.getImageUrls().get(0);
                }
                QuMengSDK quMengSDK3 = QuMengSDK.this;
                quMengSDK3.title = quMengSDK3.adObject.getTitle();
                QuMengSDK quMengSDK4 = QuMengSDK.this;
                quMengSDK4.desc = quMengSDK4.adObject.getDesc();
                QuMengSDK.this.resId = QuMengSDK.this.adObject.getIdeaId() + "";
                HttpUtils.httpTaskSuccess(Common.qumengStr, QuMengSDK.this.priceCpm, QuMengSDK.this.deduct, str2, str3, QuMengSDK.this.imageUrl, QuMengSDK.this.resId);
                NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                if (newLoadItemListener3 != null) {
                    newLoadItemListener3.onLoad(Common.qumengStr, str2, QuMengSDK.this.priceCpm);
                }
            }

            @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
            public void onAdFailed(String str5) {
                if (QuMengSDK.this.isCallBack.booleanValue()) {
                    return;
                }
                QuMengSDK.this.isCallBack = Boolean.TRUE;
                HttpUtils.httpTaskError(Common.qumengStr, str2, str3, str5);
                LogUtils.logV(QuMengSDK.this.adTypeStr, "qm-" + str2 + "-" + str5);
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError(Common.qumengStr, str2);
                }
            }
        }).build();
        this.requestParam = adRequestParamBuild;
        IMultiAdRequest iMultiAdRequest = this.request;
        if (iMultiAdRequest != null) {
            iMultiAdRequest.invokeADV(adRequestParamBuild);
            return;
        }
        Message message2 = new Message();
        message2.what = 111;
        this.handler.sendMessageDelayed(message2, 300L);
    }

    public void offPersonal(boolean z) {
        AiClkAdManager.getInstance().setPersonalRecommend(!z);
    }

    public QuMengSDK setDeduct(int i) {
        this.deduct = i;
        return this;
    }

    public QuMengSDK setInfo(String str, String str2) {
        this.userId = str;
        this.extend = str2;
        return this;
    }

    public QuMengSDK setIsBidding(boolean z) {
        this.isBidding = z;
        return this;
    }

    public QuMengSDK setIsServiceShow(boolean z) {
        this.isServiceShow = z;
        return this;
    }

    public QuMengSDK setPriceCpm(int i) {
        this.priceCpm = i;
        return this;
    }

    public void showBanner(final ViewGroup viewGroup) {
        IMultiAdObject iMultiAdObject = this.adObject;
        if (iMultiAdObject == null) {
            return;
        }
        iMultiAdObject.setADStateListener(new IMultiAdObject.ADStateListener() { // from class: cj.mobile.ad.QuMengSDK.13
            @Override // com.qumeng.advlib.core.IMultiAdObject.ADStateListener
            public void onAdEvent(int i, @NonNull Bundle bundle) {
                if (i == 2) {
                    ViewGroup viewGroup2 = viewGroup;
                    if (viewGroup2 != null) {
                        viewGroup2.removeAllViews();
                    }
                    QuMengSDK.this.bannerListener.onClose();
                }
            }
        });
        this.adObject.bindView(viewGroup, new IMultiAdObject.ADEventListener() { // from class: cj.mobile.ad.QuMengSDK.14
            @Override // com.qumeng.advlib.core.IMultiAdObject.ADEventListener
            public void onADExposed() {
                Context context = QuMengSDK.this.context;
                String str = QuMengSDK.this.cjPosId;
                String str2 = QuMengSDK.this.posId;
                int i = QuMengSDK.this.priceCpm;
                int i2 = QuMengSDK.this.deduct;
                String str3 = QuMengSDK.this.userId;
                String str4 = QuMengSDK.this.requestId;
                QuMengSDK quMengSDK = QuMengSDK.this;
                HttpUtils.httpTaskShow(context, str, Common.qumengStr, str2, i, i2, str3, str4, quMengSDK.getPrid(quMengSDK.adObject), QuMengSDK.this.imageUrl, QuMengSDK.this.resId);
                QuMengSDK.this.bannerListener.onShow();
            }

            @Override // com.qumeng.advlib.core.IMultiAdObject.ADEventListener
            public void onAdClick() {
                HttpUtils.httpTaskClick(QuMengSDK.this.context, QuMengSDK.this.cjPosId, Common.qumengStr, QuMengSDK.this.posId, QuMengSDK.this.priceCpm, QuMengSDK.this.deduct, QuMengSDK.this.userId, QuMengSDK.this.requestId);
                QuMengSDK.this.bannerListener.onClick();
            }

            @Override // com.qumeng.advlib.core.IMultiAdObject.ADEventListener
            public void onAdFailed(String str) {
            }
        });
    }

    public void showInterstitial(final Activity activity) {
        IMultiAdObject iMultiAdObject = this.adObject;
        if (iMultiAdObject != null) {
            iMultiAdObject.showInteractionAd(activity, new AdRequestParam.ADInteractionListener() { // from class: cj.mobile.ad.QuMengSDK.6
                @Override // com.qumeng.advlib.core.IMultiAdObject.ADEventListener
                public void onADExposed() {
                    Activity activity2 = activity;
                    String str = QuMengSDK.this.cjPosId;
                    String str2 = QuMengSDK.this.posId;
                    int i = QuMengSDK.this.priceCpm;
                    int i2 = QuMengSDK.this.deduct;
                    String str3 = QuMengSDK.this.userId;
                    String str4 = QuMengSDK.this.requestId;
                    QuMengSDK quMengSDK = QuMengSDK.this;
                    HttpUtils.httpTaskShow(activity2, str, Common.qumengStr, str2, i, i2, str3, str4, quMengSDK.getPrid(quMengSDK.adObject), QuMengSDK.this.imageUrl, QuMengSDK.this.resId);
                    if (QuMengSDK.this.interstitialListener != null) {
                        QuMengSDK.this.interstitialListener.onShow();
                    }
                }

                @Override // com.qumeng.advlib.core.IMultiAdObject.ADEventListener
                public void onAdClick() {
                    HttpUtils.httpTaskClick(activity, QuMengSDK.this.cjPosId, Common.qumengStr, QuMengSDK.this.posId, QuMengSDK.this.priceCpm, QuMengSDK.this.deduct, QuMengSDK.this.userId, QuMengSDK.this.requestId);
                    if (QuMengSDK.this.interstitialListener != null) {
                        QuMengSDK.this.interstitialListener.onClick();
                    }
                }

                @Override // com.qumeng.advlib.core.AdRequestParam.ADInteractionListener
                public void onAdClose(Bundle bundle) {
                    if (QuMengSDK.this.interstitialListener != null) {
                        QuMengSDK.this.interstitialListener.onClose();
                    }
                }

                @Override // com.qumeng.advlib.core.IMultiAdObject.ADEventListener
                public void onAdFailed(String str) {
                }
            });
        }
    }

    public void showReward(final Activity activity) {
        IMultiAdObject iMultiAdObject = this.adObject;
        if (iMultiAdObject != null) {
            iMultiAdObject.showRewardVideo(activity, new AdRequestParam.ADRewardVideoListener() { // from class: cj.mobile.ad.QuMengSDK.8
                @Override // com.qumeng.advlib.core.AdRequestParam.ADRewardVideoListener
                public void onAdClick(Bundle bundle) {
                    HttpUtils.httpTaskClick(activity, QuMengSDK.this.cjPosId, Common.qumengStr, QuMengSDK.this.posId, QuMengSDK.this.priceCpm, QuMengSDK.this.deduct, QuMengSDK.this.userId, QuMengSDK.this.requestId);
                    if (QuMengSDK.this.rewardListener != null) {
                        QuMengSDK.this.rewardListener.onClick();
                    }
                }

                @Override // com.qumeng.advlib.core.AdRequestParam.ADRewardVideoListener
                public void onAdClose(Bundle bundle) {
                    if (QuMengSDK.this.rewardListener != null) {
                        QuMengSDK.this.rewardListener.onClose();
                    }
                }

                @Override // com.qumeng.advlib.core.AdRequestParam.ADRewardVideoListener
                public void onAdShow(Bundle bundle) {
                    Activity activity2 = activity;
                    String str = QuMengSDK.this.cjPosId;
                    String str2 = QuMengSDK.this.posId;
                    int i = QuMengSDK.this.priceCpm;
                    int i2 = QuMengSDK.this.deduct;
                    String str3 = QuMengSDK.this.userId;
                    String str4 = QuMengSDK.this.requestId;
                    QuMengSDK quMengSDK = QuMengSDK.this;
                    HttpUtils.httpTaskShow(activity2, str, Common.qumengStr, str2, i, i2, str3, str4, quMengSDK.getPrid(quMengSDK.adObject), QuMengSDK.this.imageUrl, QuMengSDK.this.resId);
                    if (QuMengSDK.this.rewardListener != null) {
                        QuMengSDK.this.rewardListener.onShow();
                        QuMengSDK.this.rewardListener.onVideoStart();
                    }
                    if (!QuMengSDK.this.isServiceShow || QuMengSDK.this.userId == null || QuMengSDK.this.userId.equals("")) {
                        return;
                    }
                    Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.QuMengSDK.8.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException unused) {
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                            String md5 = Utils.getMD5(QuMengSDK.this.cjPosId + QuMengSDK.this.requestId + jCurrentTimeMillis + QuMengSDK.this.userId + Common.getSecret());
                            HttpUtils httpUtils = new HttpUtils();
                            C18088 c18088 = C18088.this;
                            httpUtils.httpRewardService(activity, jCurrentTimeMillis, QuMengSDK.this.cjPosId, QuMengSDK.this.userId, QuMengSDK.this.extend, QuMengSDK.this.requestId, md5);
                        }
                    });
                }

                @Override // com.qumeng.advlib.core.AdRequestParam.ADRewardVideoListener
                public void onReward(Bundle bundle) {
                    if (!QuMengSDK.this.isServiceShow && QuMengSDK.this.userId != null && !QuMengSDK.this.userId.equals("")) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        new HttpUtils().httpRewardService(activity, jCurrentTimeMillis, QuMengSDK.this.cjPosId, QuMengSDK.this.userId, QuMengSDK.this.extend, QuMengSDK.this.requestId, Utils.getMD5(QuMengSDK.this.cjPosId + QuMengSDK.this.requestId + jCurrentTimeMillis + QuMengSDK.this.userId + Common.getSecret()));
                    }
                    if (QuMengSDK.this.rewardListener != null) {
                        QuMengSDK.this.rewardListener.onReward(Utils.getMD5(QuMengSDK.this.requestId + Common.getSecret()));
                    }
                }

                @Override // com.qumeng.advlib.core.AdRequestParam.ADRewardVideoListener
                public void onSkippedVideo(Bundle bundle) {
                }

                @Override // com.qumeng.advlib.core.AdRequestParam.ADRewardVideoListener
                public void onVideoComplete(Bundle bundle) {
                    if (QuMengSDK.this.rewardListener != null) {
                        QuMengSDK.this.rewardListener.onVideoEnd();
                    }
                }

                @Override // com.qumeng.advlib.core.AdRequestParam.ADRewardVideoListener
                public void onVideoError(Bundle bundle) {
                }
            });
        }
    }

    public void showSplash(final ViewGroup viewGroup) {
        IMultiAdObject iMultiAdObject = this.adObject;
        if (iMultiAdObject != null) {
            iMultiAdObject.showSplashView(viewGroup, new IMultiAdObject.SplashEventListener() { // from class: cj.mobile.ad.QuMengSDK.4
                @Override // com.qumeng.advlib.core.IMultiAdObject.SplashEventListener
                public void onObClicked() {
                    HttpUtils.httpTaskClick(viewGroup.getContext(), QuMengSDK.this.cjPosId, Common.qumengStr, QuMengSDK.this.posId, QuMengSDK.this.priceCpm, QuMengSDK.this.deduct, QuMengSDK.this.userId, QuMengSDK.this.requestId);
                    if (QuMengSDK.this.splashListener != null) {
                        QuMengSDK.this.splashListener.onClick();
                    }
                }

                @Override // com.qumeng.advlib.core.IMultiAdObject.SplashEventListener
                public void onObShow() {
                    Context context = viewGroup.getContext();
                    String str = QuMengSDK.this.cjPosId;
                    String str2 = QuMengSDK.this.posId;
                    int i = QuMengSDK.this.priceCpm;
                    int i2 = QuMengSDK.this.deduct;
                    String str3 = QuMengSDK.this.userId;
                    String str4 = QuMengSDK.this.requestId;
                    QuMengSDK quMengSDK = QuMengSDK.this;
                    HttpUtils.httpTaskShow(context, str, Common.qumengStr, str2, i, i2, str3, str4, quMengSDK.getPrid(quMengSDK.adObject), QuMengSDK.this.imageUrl, QuMengSDK.this.resId);
                    if (QuMengSDK.this.splashListener != null) {
                        QuMengSDK.this.splashListener.onShow();
                    }
                }

                @Override // com.qumeng.advlib.core.IMultiAdObject.SplashEventListener
                public void onObSkip() {
                    if (QuMengSDK.this.splashListener != null) {
                        QuMengSDK.this.splashListener.onClose();
                    }
                }

                @Override // com.qumeng.advlib.core.IMultiAdObject.SplashEventListener
                public void onObTimeOver() {
                    if (QuMengSDK.this.splashListener != null) {
                        QuMengSDK.this.splashListener.onClose();
                    }
                }
            });
        }
    }
}
