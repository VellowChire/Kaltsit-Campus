package p007cj.mobile.p010ad;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.qlick.adx.sdk.api.QlickAdSlot;
import com.qlick.adx.sdk.api.QlickNative;
import com.qlick.adx.sdk.api.QlickSDKConfig;
import com.qlick.adx.sdk.api.QlickSdk;
import com.qlick.adx.sdk.interf.QlickAdDislike;
import com.qlick.adx.sdk.interf.QlickInteractionAd;
import com.qlick.adx.sdk.interf.QlickNativeExpressAd;
import com.qlick.adx.sdk.interf.QlickRewardVideoAd;
import com.qlick.adx.sdk.interf.QlickSplashAd;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.listener.CJNativeExpressListener;
import p007cj.mobile.listener.CJRewardListener;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.Utils;

/* JADX INFO: loaded from: classes.dex */
public class QXSDK {
    public int adType;
    public String adTypeStr;
    public String cjPosId;
    public Context context;
    public int deduct;
    public String extend;
    public QlickInteractionAd interactionAd;
    public boolean isBidding;
    public boolean isCallBack;
    public boolean isServiceShow;
    public NewLoadItemListener loadItemListener;
    public QlickNativeExpressAd nativeExpressAd;
    public View nativeExpressView;
    public String posId;
    public int priceCpm;
    public String requestId;
    public QlickRewardVideoAd rewardVideoAd;
    public QlickSplashAd splashAd;
    public String userId;
    public final String plat = Common.qxStr;
    public boolean isVideoSound = true;
    public String prid = "";
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.QXSDK.2
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            String str = (String) message.obj;
            if (QXSDK.this.isCallBack) {
                return;
            }
            QXSDK.this.isCallBack = true;
            LogUtils.logV(QXSDK.this.adTypeStr, "qx-" + str + "----timeOut");
            HttpUtils.httpTaskError(Common.qxStr, str, QXSDK.this.requestId, "timeOut");
            QXSDK.this.loadItemListener.onError(Common.qxStr, str);
        }
    };

    /* JADX INFO: renamed from: cj.mobile.ad.QXSDK$3 */
    public class RunnableC17893 implements Runnable {
        public final /* synthetic */ String val$cjPosId;
        public final /* synthetic */ Context val$context;
        public final /* synthetic */ CJSplashListener val$listener;
        public final /* synthetic */ NewLoadItemListener val$loadListener;
        public final /* synthetic */ String val$posId;
        public final /* synthetic */ String val$requestId;

        /* JADX INFO: renamed from: cj.mobile.ad.QXSDK$3$1, reason: invalid class name */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC17893 runnableC17893 = RunnableC17893.this;
                Context context = runnableC17893.val$context;
                if (context == null) {
                    HttpUtils.httpTaskError(Common.qxStr, runnableC17893.val$posId, runnableC17893.val$requestId, "context=null");
                    LogUtils.logV(QXSDK.this.adTypeStr, "qx-" + RunnableC17893.this.val$posId + "-context=null");
                    RunnableC17893 runnableC178932 = RunnableC17893.this;
                    NewLoadItemListener newLoadItemListener = runnableC178932.val$loadListener;
                    if (newLoadItemListener != null) {
                        newLoadItemListener.onError(Common.qxStr, runnableC178932.val$posId);
                        return;
                    }
                    return;
                }
                if (context instanceof Activity) {
                    QXSDK.this.isCallBack = false;
                    Message message = new Message();
                    RunnableC17893 runnableC178933 = RunnableC17893.this;
                    message.obj = runnableC178933.val$posId;
                    QXSDK.this.handler.sendMessageDelayed(message, C3774b.f5560a);
                    QlickSdk.get().loadSplashAd((Activity) context, new QlickAdSlot.Builder().setSlotId(RunnableC17893.this.val$posId).build(), new QlickNative.SplashAdListener() { // from class: cj.mobile.ad.QXSDK.3.1.1
                        public void onError(int i, String str) {
                            if (QXSDK.this.isCallBack) {
                                return;
                            }
                            QXSDK.this.isCallBack = true;
                            RunnableC17893 runnableC178934 = RunnableC17893.this;
                            HttpUtils.httpTaskError(Common.qxStr, runnableC178934.val$posId, runnableC178934.val$requestId, i + "-" + str);
                            RunnableC17893 runnableC178935 = RunnableC17893.this;
                            NewLoadItemListener newLoadItemListener2 = runnableC178935.val$loadListener;
                            if (newLoadItemListener2 != null) {
                                newLoadItemListener2.onError(Common.qxStr, runnableC178935.val$posId);
                            }
                            LogUtils.logV(QXSDK.this.adTypeStr, "qx-" + RunnableC17893.this.val$posId + "-" + i + "-" + str);
                        }

                        public void onSplashAdLoad(QlickSplashAd qlickSplashAd) {
                            int i;
                            if (QXSDK.this.isCallBack) {
                                return;
                            }
                            QXSDK.this.isCallBack = true;
                            if (qlickSplashAd == null) {
                                RunnableC17893 runnableC178934 = RunnableC17893.this;
                                HttpUtils.httpTaskError(Common.qxStr, runnableC178934.val$posId, runnableC178934.val$requestId, "ad=null");
                                LogUtils.logV(QXSDK.this.adTypeStr, "qx-" + RunnableC17893.this.val$posId + "-ad=null");
                                RunnableC17893 runnableC178935 = RunnableC17893.this;
                                NewLoadItemListener newLoadItemListener2 = runnableC178935.val$loadListener;
                                if (newLoadItemListener2 != null) {
                                    newLoadItemListener2.onError(Common.qxStr, runnableC178935.val$posId);
                                    return;
                                }
                                return;
                            }
                            QXSDK.this.splashAd = qlickSplashAd;
                            if (QXSDK.this.isBidding) {
                                try {
                                    i = Integer.parseInt(qlickSplashAd.getPrice());
                                } catch (Exception unused) {
                                    i = 0;
                                }
                                if (i < QXSDK.this.priceCpm) {
                                    RunnableC17893 runnableC178936 = RunnableC17893.this;
                                    HttpUtils.httpTaskError(Common.qxStr, runnableC178936.val$posId, runnableC178936.val$requestId, "bidding-eCpm<后台设定:" + qlickSplashAd.getPrice());
                                    LogUtils.logV(QXSDK.this.adTypeStr, "qx-" + RunnableC17893.this.val$posId + "-bidding-eCpm<后台设定");
                                    RunnableC17893 runnableC178937 = RunnableC17893.this;
                                    NewLoadItemListener newLoadItemListener3 = runnableC178937.val$loadListener;
                                    if (newLoadItemListener3 != null) {
                                        newLoadItemListener3.onError(Common.qxStr, runnableC178937.val$posId);
                                        return;
                                    }
                                    return;
                                }
                                QXSDK.this.priceCpm = i;
                            }
                            QXSDK.this.splashAd.setSplashInteractionListener(new QlickSplashAd.AdInteractionListener() { // from class: cj.mobile.ad.QXSDK.3.1.1.1
                                public void onAdClicked(View view, int i2) {
                                    RunnableC17893 runnableC178938 = RunnableC17893.this;
                                    HttpUtils.httpTaskClick(runnableC178938.val$context, runnableC178938.val$cjPosId, Common.qxStr, runnableC178938.val$posId, QXSDK.this.priceCpm, QXSDK.this.deduct, QXSDK.this.userId, RunnableC17893.this.val$requestId);
                                    CJSplashListener cJSplashListener = RunnableC17893.this.val$listener;
                                    if (cJSplashListener != null) {
                                        cJSplashListener.onClick();
                                    }
                                }

                                public void onAdShow(View view, int i2) {
                                    RunnableC17893 runnableC178938 = RunnableC17893.this;
                                    Context context2 = runnableC178938.val$context;
                                    String str = runnableC178938.val$cjPosId;
                                    String str2 = runnableC178938.val$posId;
                                    int i3 = QXSDK.this.priceCpm;
                                    int i4 = QXSDK.this.deduct;
                                    String str3 = QXSDK.this.userId;
                                    RunnableC17893 runnableC178939 = RunnableC17893.this;
                                    HttpUtils.httpTaskShow(context2, str, Common.qxStr, str2, i3, i4, str3, runnableC178939.val$requestId, QXSDK.this.prid, "", "");
                                    CJSplashListener cJSplashListener = RunnableC17893.this.val$listener;
                                    if (cJSplashListener != null) {
                                        cJSplashListener.onShow();
                                    }
                                }

                                public void onAdSkip() {
                                    CJSplashListener cJSplashListener = RunnableC17893.this.val$listener;
                                    if (cJSplashListener != null) {
                                        cJSplashListener.onClose();
                                    }
                                }

                                public void onAdTimeOver() {
                                    CJSplashListener cJSplashListener = RunnableC17893.this.val$listener;
                                    if (cJSplashListener != null) {
                                        cJSplashListener.onClose();
                                    }
                                }
                            });
                            QXSDK qxsdk = QXSDK.this;
                            qxsdk.prid = qxsdk.splashAd.getCreative_id();
                            int i2 = QXSDK.this.priceCpm;
                            int i3 = QXSDK.this.deduct;
                            RunnableC17893 runnableC178938 = RunnableC17893.this;
                            HttpUtils.httpTaskSuccess(Common.qxStr, i2, i3, runnableC178938.val$posId, runnableC178938.val$requestId, "", "");
                            RunnableC17893 runnableC178939 = RunnableC17893.this;
                            NewLoadItemListener newLoadItemListener4 = runnableC178939.val$loadListener;
                            if (newLoadItemListener4 != null) {
                                newLoadItemListener4.onLoad(Common.qxStr, runnableC178939.val$posId, QXSDK.this.priceCpm);
                            }
                        }
                    });
                    return;
                }
                HttpUtils.httpTaskError(Common.qxStr, runnableC17893.val$posId, runnableC17893.val$requestId, "context no activity");
                LogUtils.logV(QXSDK.this.adTypeStr, "qx-" + RunnableC17893.this.val$posId + "-context no activity");
                RunnableC17893 runnableC178934 = RunnableC17893.this;
                NewLoadItemListener newLoadItemListener2 = runnableC178934.val$loadListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError(Common.qxStr, runnableC178934.val$posId);
                }
            }
        }

        public RunnableC17893(String str, String str2, NewLoadItemListener newLoadItemListener, Context context, String str3, CJSplashListener cJSplashListener) {
            this.val$posId = str;
            this.val$requestId = str2;
            this.val$loadListener = newLoadItemListener;
            this.val$context = context;
            this.val$cjPosId = str3;
            this.val$listener = cJSplashListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = 0;
            while (true) {
                int i2 = Common.isInitSuccessQX;
                if (i2 != 0) {
                    if (i2 != 2) {
                        Message message = new Message();
                        message.obj = this.val$posId;
                        QXSDK.this.handler.sendMessageDelayed(message, C3774b.f5560a);
                        QXSDK.this.handler.post(new AnonymousClass1());
                        return;
                    }
                    HttpUtils.httpTaskError(Common.qxStr, this.val$posId, this.val$requestId, "InitError");
                    LogUtils.logV(QXSDK.this.adTypeStr, "qx-" + this.val$posId + "-InitError");
                    NewLoadItemListener newLoadItemListener = this.val$loadListener;
                    if (newLoadItemListener != null) {
                        newLoadItemListener.onError(Common.qxStr, this.val$posId);
                        return;
                    }
                    return;
                }
                i++;
                if (i > 40) {
                    HttpUtils.httpTaskError(Common.qxStr, this.val$posId, this.val$requestId, "InitLoading-2000");
                    LogUtils.logV(QXSDK.this.adTypeStr, "qx-" + this.val$posId + "-InitLoading-2000");
                    NewLoadItemListener newLoadItemListener2 = this.val$loadListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.qxStr, this.val$posId);
                        return;
                    }
                    return;
                }
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.ad.QXSDK$6 */
    public class C17926 implements QlickNative.RewardVideoAdListener {
        public final /* synthetic */ String val$cjPosId;
        public final /* synthetic */ Context val$context;
        public final /* synthetic */ CJRewardListener val$listener;
        public final /* synthetic */ NewLoadItemListener val$loadListener;
        public final /* synthetic */ String val$posId;
        public final /* synthetic */ String val$requestId;

        public C17926(String str, String str2, NewLoadItemListener newLoadItemListener, Context context, String str3, CJRewardListener cJRewardListener) {
            this.val$posId = str;
            this.val$requestId = str2;
            this.val$loadListener = newLoadItemListener;
            this.val$context = context;
            this.val$cjPosId = str3;
            this.val$listener = cJRewardListener;
        }

        public void onError(int i, String str) {
            if (QXSDK.this.isCallBack) {
                return;
            }
            QXSDK.this.isCallBack = true;
            HttpUtils.httpTaskError(Common.qxStr, this.val$posId, this.val$requestId, i + "-" + str);
            NewLoadItemListener newLoadItemListener = this.val$loadListener;
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.qxStr, this.val$posId);
            }
            LogUtils.logV(QXSDK.this.adTypeStr, "qx-" + this.val$posId + "-" + i + "-" + str);
        }

        public void onRewardVideoAdLoad(QlickRewardVideoAd qlickRewardVideoAd) {
            int i;
            if (QXSDK.this.isCallBack) {
                return;
            }
            QXSDK.this.isCallBack = true;
            if (qlickRewardVideoAd == null) {
                HttpUtils.httpTaskError(Common.qxStr, this.val$posId, this.val$requestId, "ad=null");
                LogUtils.logV(QXSDK.this.adTypeStr, "qx-" + this.val$posId + "-ad=null");
                NewLoadItemListener newLoadItemListener = this.val$loadListener;
                if (newLoadItemListener != null) {
                    newLoadItemListener.onError(Common.qxStr, this.val$posId);
                    return;
                }
                return;
            }
            QXSDK.this.rewardVideoAd = qlickRewardVideoAd;
            if (QXSDK.this.isBidding) {
                try {
                    i = Integer.parseInt(QXSDK.this.rewardVideoAd.getPrice());
                } catch (Exception unused) {
                    i = 0;
                }
                if (i < QXSDK.this.priceCpm) {
                    HttpUtils.httpTaskError(Common.qxStr, this.val$posId, this.val$requestId, "bidding-eCpm<后台设定:" + QXSDK.this.rewardVideoAd.getPrice());
                    LogUtils.logV(QXSDK.this.adTypeStr, "qx-" + this.val$posId + "-bidding-eCpm<后台设定");
                    NewLoadItemListener newLoadItemListener2 = this.val$loadListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.qxStr, this.val$posId);
                        return;
                    }
                    return;
                }
                QXSDK.this.priceCpm = i;
            }
            QXSDK qxsdk = QXSDK.this;
            qxsdk.prid = qxsdk.rewardVideoAd.getCreative_id();
            QXSDK.this.rewardVideoAd.setRewardAdInteractionListener(new QlickRewardVideoAd.RewardAdInteractionListener() { // from class: cj.mobile.ad.QXSDK.6.1
                public void onAdClick() {
                    C17926 c17926 = C17926.this;
                    HttpUtils.httpTaskClick(c17926.val$context, c17926.val$cjPosId, Common.qxStr, c17926.val$posId, QXSDK.this.priceCpm, QXSDK.this.deduct, QXSDK.this.userId, C17926.this.val$requestId);
                    CJRewardListener cJRewardListener = C17926.this.val$listener;
                    if (cJRewardListener != null) {
                        cJRewardListener.onClick();
                    }
                }

                public void onAdClose() {
                    CJRewardListener cJRewardListener = C17926.this.val$listener;
                    if (cJRewardListener != null) {
                        cJRewardListener.onClose();
                    }
                }

                public void onAdShow() {
                    C17926 c17926 = C17926.this;
                    Context context = c17926.val$context;
                    String str = c17926.val$cjPosId;
                    String str2 = c17926.val$posId;
                    int i2 = QXSDK.this.priceCpm;
                    int i3 = QXSDK.this.deduct;
                    String str3 = QXSDK.this.userId;
                    C17926 c179262 = C17926.this;
                    HttpUtils.httpTaskShow(context, str, Common.qxStr, str2, i2, i3, str3, c179262.val$requestId, QXSDK.this.prid, "", "");
                    CJRewardListener cJRewardListener = C17926.this.val$listener;
                    if (cJRewardListener != null) {
                        cJRewardListener.onShow();
                        C17926.this.val$listener.onVideoStart();
                    }
                    if (!QXSDK.this.isServiceShow || QXSDK.this.userId == null || QXSDK.this.userId.equals("")) {
                        return;
                    }
                    Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.QXSDK.6.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException unused2) {
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                            String md5 = Utils.getMD5(C17926.this.val$cjPosId + C17926.this.val$requestId + jCurrentTimeMillis + QXSDK.this.userId + Common.getSecret());
                            HttpUtils httpUtils = new HttpUtils();
                            C17926 c179263 = C17926.this;
                            httpUtils.httpRewardService(c179263.val$context, jCurrentTimeMillis, c179263.val$cjPosId, QXSDK.this.userId, QXSDK.this.extend, C17926.this.val$requestId, md5);
                        }
                    });
                }

                public void onRewardVerify(boolean z, int i2, String str) {
                    if (!QXSDK.this.isServiceShow && QXSDK.this.userId != null && !QXSDK.this.userId.equals("")) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        String md5 = Utils.getMD5(C17926.this.val$cjPosId + C17926.this.val$requestId + jCurrentTimeMillis + QXSDK.this.userId + Common.getSecret());
                        HttpUtils httpUtils = new HttpUtils();
                        C17926 c17926 = C17926.this;
                        httpUtils.httpRewardService(c17926.val$context, jCurrentTimeMillis, c17926.val$cjPosId, QXSDK.this.userId, QXSDK.this.extend, C17926.this.val$requestId, md5);
                    }
                    CJRewardListener cJRewardListener = C17926.this.val$listener;
                    if (cJRewardListener != null) {
                        cJRewardListener.onReward(Utils.getMD5(C17926.this.val$requestId + Common.getSecret()));
                    }
                }

                public void onSkippedVideo() {
                    CJRewardListener cJRewardListener = C17926.this.val$listener;
                    if (cJRewardListener != null) {
                        cJRewardListener.onClose();
                    }
                }

                public void onVideoComplete() {
                    CJRewardListener cJRewardListener = C17926.this.val$listener;
                    if (cJRewardListener != null) {
                        cJRewardListener.onVideoEnd();
                    }
                }

                public void onVideoError() {
                }
            });
            HttpUtils.httpTaskSuccess(Common.qxStr, QXSDK.this.priceCpm, QXSDK.this.deduct, this.val$posId, this.val$requestId, "", "");
            NewLoadItemListener newLoadItemListener3 = this.val$loadListener;
            if (newLoadItemListener3 != null) {
                newLoadItemListener3.onLoad(Common.qxStr, this.val$posId, QXSDK.this.priceCpm);
            }
        }
    }

    public void destroyInterstitial() {
        QlickInteractionAd qlickInteractionAd = this.interactionAd;
        if (qlickInteractionAd != null) {
            qlickInteractionAd.destroy();
        }
    }

    public void destroySplash() {
        QlickSplashAd qlickSplashAd = this.splashAd;
        if (qlickSplashAd != null) {
            qlickSplashAd.destroy();
        }
    }

    public View getNativeExpressView() {
        return this.nativeExpressView;
    }

    public void init(Context context, String str, String str2, String str3) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        QlickSdk.init(context, new QlickSDKConfig.Builder().setMediaId(str2).setMediaSecret(str3).setAppId(str).setAllowGetInstalledAppList(Common.isCanUseAppList).build(), new QlickNative.QLickSDKInitListener() { // from class: cj.mobile.ad.QXSDK.1
            public void onInitError(int i, String str4) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Common.isInitSuccessQX = 2;
                LogUtils.logV("init-qx", "error-code:" + i + "-msg:" + str4 + "-time:" + (jCurrentTimeMillis2 - jCurrentTimeMillis));
            }

            public void onInitSuccess() {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Common.isInitSuccessQX = 1;
                LogUtils.logV("init-qx", "success-version-" + QlickSdk.getConfig().getSdkVersion() + SymbolExpUtil.SYMBOL_COLON + (jCurrentTimeMillis2 - jCurrentTimeMillis));
            }
        });
    }

    public void loadInterstitial(final Context context, final String str, final String str2, final String str3, final CJInterstitialListener cJInterstitialListener, final NewLoadItemListener newLoadItemListener) {
        this.loadItemListener = newLoadItemListener;
        this.cjPosId = str;
        this.posId = str2;
        this.requestId = str3;
        this.context = context;
        this.adType = AdType.Interstitial;
        this.adTypeStr = MediationConstant.RIT_TYPE_INTERSTITIAL;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "qx-" + str2);
        HttpUtils.httpTaskRequest(Common.qxStr, str2, str3);
        if (context == null) {
            HttpUtils.httpTaskError(Common.qxStr, str2, str3, "context=null");
            LogUtils.logV(this.adTypeStr, "qx-" + str2 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.qxStr, str2);
                return;
            }
            return;
        }
        if (context instanceof Activity) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            QlickSdk.get().loadInterstitialAd((Activity) context, new QlickAdSlot.Builder().setSlotId(str2).setExpressViewAcceptedDpSize(Utils.px2dip(context, (float) (((double) Common.width) * 0.7d)), 0.0f).build(), new QlickNative.InteractionExpressAdListener() { // from class: cj.mobile.ad.QXSDK.4
                public void onError(int i, String str5) {
                    if (QXSDK.this.isCallBack) {
                        return;
                    }
                    QXSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.qxStr, str2, str3, i + "-" + str5);
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.qxStr, str2);
                    }
                    LogUtils.logV(QXSDK.this.adTypeStr, "qx-" + str2 + "-" + i + "-" + str5);
                }

                public void onInteractionAdLoad(QlickInteractionAd qlickInteractionAd) {
                    int i;
                    if (QXSDK.this.isCallBack) {
                        return;
                    }
                    QXSDK.this.isCallBack = true;
                    if (qlickInteractionAd == null) {
                        HttpUtils.httpTaskError(Common.qxStr, str2, str3, "ad=null");
                        LogUtils.logV(QXSDK.this.adTypeStr, "qx-" + str2 + "-ad=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.qxStr, str2);
                            return;
                        }
                        return;
                    }
                    QXSDK.this.interactionAd = qlickInteractionAd;
                    if (QXSDK.this.isBidding) {
                        try {
                            i = Integer.parseInt(QXSDK.this.interactionAd.getPrice());
                        } catch (Exception unused) {
                            i = 0;
                        }
                        if (i < QXSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(Common.qxStr, str2, str3, "bidding-eCpm<后台设定:" + QXSDK.this.interactionAd.getPrice());
                            LogUtils.logV(QXSDK.this.adTypeStr, "qx-" + str2 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError(Common.qxStr, str2);
                                return;
                            }
                            return;
                        }
                        QXSDK.this.priceCpm = i;
                    }
                    QXSDK.this.interactionAd.setAdInteractionListener(new QlickInteractionAd.AdInteractionListener() { // from class: cj.mobile.ad.QXSDK.4.1
                        public void onAdClicked() {
                            C17904 c17904 = C17904.this;
                            HttpUtils.httpTaskClick(context, str, Common.qxStr, str2, QXSDK.this.priceCpm, QXSDK.this.deduct, QXSDK.this.userId, str3);
                            CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                            if (cJInterstitialListener2 != null) {
                                cJInterstitialListener2.onClick();
                            }
                        }

                        public void onAdDismiss() {
                            CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                            if (cJInterstitialListener2 != null) {
                                cJInterstitialListener2.onClose();
                            }
                        }

                        public void onAdShow() {
                            C17904 c17904 = C17904.this;
                            Context context2 = context;
                            String str5 = str;
                            String str6 = str2;
                            int i2 = QXSDK.this.priceCpm;
                            int i3 = QXSDK.this.deduct;
                            String str7 = QXSDK.this.userId;
                            C17904 c179042 = C17904.this;
                            HttpUtils.httpTaskShow(context2, str5, Common.qxStr, str6, i2, i3, str7, str3, QXSDK.this.prid, "", "");
                            CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                            if (cJInterstitialListener2 != null) {
                                cJInterstitialListener2.onShow();
                            }
                        }
                    });
                    QXSDK qxsdk = QXSDK.this;
                    qxsdk.prid = qxsdk.interactionAd.getCreative_id();
                    HttpUtils.httpTaskSuccess(Common.qxStr, QXSDK.this.priceCpm, QXSDK.this.deduct, str2, str3, "", "");
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad(Common.qxStr, str2, QXSDK.this.priceCpm);
                    }
                }
            });
            return;
        }
        HttpUtils.httpTaskError(Common.qxStr, str2, str3, "context no activity");
        LogUtils.logV(this.adTypeStr, "qx-" + str2 + "-context no activity");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.qxStr, str2);
        }
    }

    public void loadNativeExpress(final Context context, final String str, final String str2, final String str3, int i, int i2, final CJNativeExpressListener cJNativeExpressListener, final NewLoadItemListener newLoadItemListener) {
        this.loadItemListener = newLoadItemListener;
        this.cjPosId = str;
        this.posId = str2;
        this.requestId = str3;
        this.context = context;
        this.adType = AdType.NativeExpress;
        this.adTypeStr = "nativeExpress";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "qx-" + str2);
        HttpUtils.httpTaskRequest(Common.qxStr, str2, str3);
        if (context == null) {
            HttpUtils.httpTaskError(Common.qxStr, str2, str3, "context=null");
            LogUtils.logV(this.adTypeStr, "qx-" + str2 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.qxStr, str2);
                return;
            }
            return;
        }
        if (context instanceof Activity) {
            final Activity activity = (Activity) context;
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            QlickSdk.get().loadNativeExpressAd(context, new QlickAdSlot.Builder().setSlotId(str2).build(), new QlickNative.NativeExpressAdListener() { // from class: cj.mobile.ad.QXSDK.5
                public void onError(int i3, String str5) {
                    if (QXSDK.this.isCallBack) {
                        return;
                    }
                    QXSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.qxStr, str2, str3, i3 + "-" + str5);
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.qxStr, str2);
                    }
                    LogUtils.logV(QXSDK.this.adTypeStr, "qx-" + str2 + "-" + i3 + "-" + str5);
                }

                public void onNativeExpressAdLoad(QlickNativeExpressAd qlickNativeExpressAd) {
                    int i3;
                    if (QXSDK.this.isCallBack) {
                        return;
                    }
                    QXSDK.this.isCallBack = true;
                    if (qlickNativeExpressAd == null) {
                        HttpUtils.httpTaskError(Common.qxStr, str2, str3, "ad=null");
                        LogUtils.logV(QXSDK.this.adTypeStr, "qx-" + str2 + "-ad=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.qxStr, str2);
                            return;
                        }
                        return;
                    }
                    QXSDK.this.nativeExpressAd = qlickNativeExpressAd;
                    if (QXSDK.this.isBidding) {
                        try {
                            i3 = Integer.parseInt(QXSDK.this.nativeExpressAd.getPrice());
                        } catch (Exception unused) {
                            i3 = 0;
                        }
                        if (i3 < QXSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(Common.qxStr, str2, str3, "bidding-eCpm<后台设定:" + QXSDK.this.nativeExpressAd.getPrice());
                            LogUtils.logV(QXSDK.this.adTypeStr, "qx-" + str2 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError(Common.qxStr, str2);
                                return;
                            }
                            return;
                        }
                        QXSDK.this.priceCpm = i3;
                    }
                    QXSDK.this.nativeExpressAd.setExpressInteractionListener(new QlickNativeExpressAd.ExpressAdInteractionListener() { // from class: cj.mobile.ad.QXSDK.5.1
                        public void onAdClicked(View view) {
                            C17915 c17915 = C17915.this;
                            HttpUtils.httpTaskClick(context, str, Common.qxStr, str2, QXSDK.this.priceCpm, QXSDK.this.deduct, QXSDK.this.userId, str3);
                            C17915 c179152 = C17915.this;
                            CJNativeExpressListener cJNativeExpressListener2 = cJNativeExpressListener;
                            if (cJNativeExpressListener2 != null) {
                                cJNativeExpressListener2.onClick(QXSDK.this.nativeExpressView);
                            }
                        }

                        public void onAdShow(View view) {
                            C17915 c17915 = C17915.this;
                            Context context2 = context;
                            String str5 = str;
                            String str6 = str2;
                            int i4 = QXSDK.this.priceCpm;
                            int i5 = QXSDK.this.deduct;
                            String str7 = QXSDK.this.userId;
                            C17915 c179152 = C17915.this;
                            HttpUtils.httpTaskShow(context2, str5, Common.qxStr, str6, i4, i5, str7, str3, QXSDK.this.prid, "", "");
                            C17915 c179153 = C17915.this;
                            CJNativeExpressListener cJNativeExpressListener2 = cJNativeExpressListener;
                            if (cJNativeExpressListener2 != null) {
                                cJNativeExpressListener2.onShow(QXSDK.this.nativeExpressView);
                            }
                        }

                        public void onRenderFail(View view, String str5, int i4) {
                        }

                        public void onRenderSuccess(View view) {
                        }
                    });
                    QXSDK.this.nativeExpressAd.setDislikeCallback(activity, new QlickAdDislike.DislikeInteractionCallback() { // from class: cj.mobile.ad.QXSDK.5.2
                        public void onCancel() {
                        }

                        public void onSelected(int i4, String str5) {
                            C17915 c17915 = C17915.this;
                            CJNativeExpressListener cJNativeExpressListener2 = cJNativeExpressListener;
                            if (cJNativeExpressListener2 != null) {
                                cJNativeExpressListener2.onClose(QXSDK.this.nativeExpressView);
                            }
                        }
                    });
                    QXSDK.this.nativeExpressAd.render();
                    QXSDK qxsdk = QXSDK.this;
                    qxsdk.nativeExpressView = qxsdk.nativeExpressAd.getExpressAdView();
                    QXSDK qxsdk2 = QXSDK.this;
                    qxsdk2.prid = qxsdk2.nativeExpressAd.getCreative_id();
                    HttpUtils.httpTaskSuccess(Common.qxStr, QXSDK.this.priceCpm, QXSDK.this.deduct, str2, str3, "", "");
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad(Common.qxStr, str2, QXSDK.this.priceCpm);
                    }
                }
            });
            return;
        }
        HttpUtils.httpTaskError(Common.qxStr, str2, str3, "context no activity");
        LogUtils.logV(this.adTypeStr, "qx-" + str2 + "-context no activity");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.qxStr, str2);
        }
    }

    public void loadRewardVideo(Context context, String str, String str2, String str3, CJRewardListener cJRewardListener, NewLoadItemListener newLoadItemListener) {
        this.loadItemListener = newLoadItemListener;
        this.cjPosId = str;
        this.posId = str2;
        this.requestId = str3;
        this.context = context;
        this.adType = AdType.Reward;
        this.adTypeStr = "reward";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "qx-" + str2);
        HttpUtils.httpTaskRequest(Common.qxStr, str2, str3);
        if (context == null) {
            HttpUtils.httpTaskError(Common.qxStr, str2, str3, "context=null");
            LogUtils.logV(this.adTypeStr, "qx-" + str2 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.qxStr, str2);
                return;
            }
            return;
        }
        if (context instanceof Activity) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            QlickSdk.get().loadRewardVideoAd((Activity) context, new QlickAdSlot.Builder().setSlotId(str2).build(), new C17926(str2, str3, newLoadItemListener, context, str, cJRewardListener));
            return;
        }
        HttpUtils.httpTaskError(Common.qxStr, str2, str3, "context no activity");
        LogUtils.logV(this.adTypeStr, "qx-" + str2 + "-context no activity");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.qxStr, str2);
        }
    }

    public void loadSplash(Context context, String str, String str2, String str3, int i, int i2, CJSplashListener cJSplashListener, NewLoadItemListener newLoadItemListener) {
        this.posId = str3;
        this.loadItemListener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.context = context;
        this.adType = AdType.Splash;
        this.adTypeStr = MediationConstant.RIT_TYPE_SPLASH;
        LogUtils.logV(this.adTypeStr + "-load", "qx-" + str3);
        HttpUtils.httpTaskRequest(Common.qxStr, str3, str2);
        if (Common.isOpenShake) {
            Common.fixedThreadPool.execute(new RunnableC17893(str3, str2, newLoadItemListener, context, str, cJSplashListener));
            return;
        }
        HttpUtils.httpTaskError(Common.qxStr, str3, str2, "shake=false,off");
        LogUtils.logV(this.adTypeStr, "qx-" + str3 + "-shake=false,off");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.qxStr, str3);
        }
    }

    public QXSDK setDeduct(int i) {
        this.deduct = i;
        return this;
    }

    public QXSDK setInfo(String str, String str2) {
        this.userId = str;
        this.extend = str2;
        return this;
    }

    public QXSDK setIsBidding(boolean z) {
        this.isBidding = z;
        return this;
    }

    public QXSDK setIsServiceShow(boolean z) {
        this.isServiceShow = z;
        return this;
    }

    public QXSDK setIsVideoSound(boolean z) {
        this.isVideoSound = z;
        return this;
    }

    public QXSDK setPriceCpm(int i) {
        this.priceCpm = i;
        return this;
    }

    public void showInterstitial(Activity activity) {
        QlickInteractionAd qlickInteractionAd = this.interactionAd;
        if (qlickInteractionAd != null) {
            qlickInteractionAd.showInteractionAd(activity);
        }
    }

    public void showRewardVideo(Activity activity) {
        QlickRewardVideoAd qlickRewardVideoAd = this.rewardVideoAd;
        if (qlickRewardVideoAd != null) {
            qlickRewardVideoAd.showRewardVideoAd(activity);
        }
    }

    public void showSplash(ViewGroup viewGroup) {
        QlickSplashAd qlickSplashAd = this.splashAd;
        if (qlickSplashAd != null) {
            qlickSplashAd.show(viewGroup);
        }
    }
}
