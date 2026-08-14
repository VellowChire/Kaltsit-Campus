package p007cj.mobile.p010ad;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import p007cj.mobile.listener.CJAppAdListener;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.listener.CJRewardListener;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.p010ad.supply.interstitial.Interstitial;
import p007cj.mobile.p010ad.supply.interstitial.InterstitialListener;
import p007cj.mobile.p010ad.supply.reward.Reward;
import p007cj.mobile.p010ad.supply.reward.RewardListener;
import p007cj.mobile.p010ad.supply.splash.Splash;
import p007cj.mobile.p010ad.supply.splash.SplashListener;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.Utils;

/* JADX INFO: loaded from: classes.dex */
public class SupplySDK {
    public String extend;
    public int full_padding;
    public Interstitial interstitial;
    public boolean isServiceShow;
    public Reward reward;
    public Splash splash;
    public String userId;
    public final String plat = "sup";
    public boolean isVideoSound = true;

    public void loadInterstitial(final Context context, final String str, final String str2, final CJInterstitialListener cJInterstitialListener, final NewLoadItemListener newLoadItemListener) {
        this.interstitial = new Interstitial();
        HttpUtils.httpTaskRequest("sup", "sup", str);
        this.interstitial.loadInterstitial(context, str2, str, new InterstitialListener() { // from class: cj.mobile.ad.SupplySDK.2
            @Override // p007cj.mobile.p010ad.supply.interstitial.InterstitialListener
            public void onClick(int i, String str3) {
                CJAppAdListener cJAppAdListener;
                HttpUtils.httpTaskClick(context, str2, "sup", "sup", 0, 0, SupplySDK.this.userId, str);
                cJInterstitialListener.onClick();
                if (i != 3 || (cJAppAdListener = Common.appClickListener) == null) {
                    return;
                }
                cJAppAdListener.onClick(str2, str3);
            }

            @Override // p007cj.mobile.p010ad.supply.interstitial.InterstitialListener
            public void onClose() {
                cJInterstitialListener.onClose();
            }

            @Override // p007cj.mobile.p010ad.supply.interstitial.InterstitialListener
            public void onError(String str3, String str4) {
                HttpUtils.httpTaskError("sup", "sup", str, str3);
                LogUtils.logV(MediationConstant.RIT_TYPE_INTERSTITIAL, "sup" + str3 + "---" + str4);
                newLoadItemListener.onError("sup", "sup");
            }

            @Override // p007cj.mobile.p010ad.supply.interstitial.InterstitialListener
            public void onLoad() {
                HttpUtils.httpTaskSuccess("sup", 0, 0, "sup", str, "", "");
                newLoadItemListener.onLoad("sup", "sup", 0);
            }

            @Override // p007cj.mobile.p010ad.supply.interstitial.InterstitialListener
            public void onShow(int i, String str3) {
                CJAppAdListener cJAppAdListener;
                HttpUtils.httpTaskShow(context, str2, "sup", "sup", 0, 0, SupplySDK.this.userId, str, "", "", "");
                cJInterstitialListener.onShow();
                if (i != 3 || (cJAppAdListener = Common.appClickListener) == null) {
                    return;
                }
                cJAppAdListener.onShow(str2, str3);
            }
        });
    }

    public void loadReward(final Context context, final String str, final String str2, final CJRewardListener cJRewardListener, final NewLoadItemListener newLoadItemListener) {
        HttpUtils.httpTaskRequest("sup", "sup", str2);
        Reward reward = new Reward();
        this.reward = reward;
        reward.setFullPadding(this.full_padding);
        this.reward.setIsVideoSound(this.isVideoSound);
        this.reward.loadReward(context, str, str2, new RewardListener() { // from class: cj.mobile.ad.SupplySDK.3
            @Override // p007cj.mobile.p010ad.supply.reward.RewardListener
            public void onClick(int i, String str3) {
                CJAppAdListener cJAppAdListener;
                HttpUtils.httpTaskClick(context, str, "sup", "sup", 0, 0, SupplySDK.this.userId, str2);
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onClick();
                }
                if (i != 3 || (cJAppAdListener = Common.appClickListener) == null) {
                    return;
                }
                cJAppAdListener.onClick(str, str3);
            }

            @Override // p007cj.mobile.p010ad.supply.reward.RewardListener
            public void onClose() {
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onClose();
                }
            }

            @Override // p007cj.mobile.p010ad.supply.reward.RewardListener
            public void onLoad() {
                HttpUtils.httpTaskSuccess("sup", 0, 0, "sup", str2, "", "");
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onLoad("sup", "", 0);
                }
            }

            @Override // p007cj.mobile.p010ad.supply.reward.RewardListener
            public void onReward() {
                if (!SupplySDK.this.isServiceShow && SupplySDK.this.userId != null && !SupplySDK.this.userId.equals("")) {
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    new HttpUtils().httpRewardService(context, jCurrentTimeMillis, str, SupplySDK.this.userId, SupplySDK.this.extend, str2, Utils.getMD5(str + str2 + jCurrentTimeMillis + SupplySDK.this.userId + Common.getSecret()));
                }
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onReward(Utils.getMD5(str2 + Common.getSecret()));
                }
            }

            @Override // p007cj.mobile.p010ad.supply.reward.RewardListener
            public void onShow(int i, String str3) {
                CJAppAdListener cJAppAdListener;
                HttpUtils.httpTaskShow(context, str, "sup", "sup", 0, 0, SupplySDK.this.userId, str2, "", "", "");
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onShow();
                }
                if (i == 3 && (cJAppAdListener = Common.appClickListener) != null) {
                    cJAppAdListener.onShow(str, str3);
                }
                if (!SupplySDK.this.isServiceShow || SupplySDK.this.userId == null || SupplySDK.this.userId.equals("")) {
                    return;
                }
                Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.SupplySDK.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException unused) {
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        String md5 = Utils.getMD5(str + str2 + jCurrentTimeMillis + SupplySDK.this.userId + Common.getSecret());
                        HttpUtils httpUtils = new HttpUtils();
                        C18193 c18193 = C18193.this;
                        httpUtils.httpRewardService(context, jCurrentTimeMillis, str, SupplySDK.this.userId, SupplySDK.this.extend, str2, md5);
                    }
                });
            }

            @Override // p007cj.mobile.p010ad.supply.reward.RewardListener
            public void onVideoEnd() {
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onVideoEnd();
                }
            }

            @Override // p007cj.mobile.p010ad.supply.reward.RewardListener
            public void onVideoStart() {
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onVideoStart();
                }
            }
        });
    }

    public void loadSplash(final Context context, final String str, final String str2, final CJSplashListener cJSplashListener, final NewLoadItemListener newLoadItemListener) {
        this.splash = new Splash();
        HttpUtils.httpTaskRequest("sup", "sup", str2);
        this.splash.loadSplash(context, str, str2, new SplashListener() { // from class: cj.mobile.ad.SupplySDK.1
            @Override // p007cj.mobile.p010ad.supply.splash.SplashListener
            public void onClick(int i, String str3) {
                CJAppAdListener cJAppAdListener;
                HttpUtils.httpTaskClick(context, str, "sup", "sup", 0, 0, SupplySDK.this.userId, str2);
                CJSplashListener cJSplashListener2 = cJSplashListener;
                if (cJSplashListener2 != null) {
                    cJSplashListener2.onClick();
                }
                if (i != 3 || (cJAppAdListener = Common.appClickListener) == null) {
                    return;
                }
                cJAppAdListener.onClick(str, str3);
            }

            @Override // p007cj.mobile.p010ad.supply.splash.SplashListener
            public void onClose() {
                CJSplashListener cJSplashListener2 = cJSplashListener;
                if (cJSplashListener2 != null) {
                    cJSplashListener2.onClose();
                }
            }

            @Override // p007cj.mobile.p010ad.supply.splash.SplashListener
            public void onError(String str3, String str4) {
                HttpUtils.httpTaskError("sup", "sup", str2, str4);
                LogUtils.logV("Splash", "sup" + str3 + "---" + str4);
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError("sup", "");
                }
            }

            @Override // p007cj.mobile.p010ad.supply.splash.SplashListener
            public void onLoad() {
                HttpUtils.httpTaskSuccess("sup", 0, 0, "sup", str2, "", "");
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onLoad("sup", "", 0);
                }
            }

            @Override // p007cj.mobile.p010ad.supply.splash.SplashListener
            public void onShow(int i, String str3) {
                CJAppAdListener cJAppAdListener;
                HttpUtils.httpTaskShow(context, str, "sup", "sup", 0, 0, SupplySDK.this.userId, str2, "", "", "");
                CJSplashListener cJSplashListener2 = cJSplashListener;
                if (cJSplashListener2 != null) {
                    cJSplashListener2.onShow();
                }
                if (i != 3 || (cJAppAdListener = Common.appClickListener) == null) {
                    return;
                }
                cJAppAdListener.onShow(str, str3);
            }
        });
    }

    public SupplySDK setFullPadding(int i) {
        this.full_padding = i;
        return this;
    }

    public SupplySDK setInfo(String str, String str2) {
        this.userId = str;
        this.extend = str2;
        return this;
    }

    public SupplySDK setIsServiceShow(boolean z) {
        this.isServiceShow = z;
        return this;
    }

    public SupplySDK setIsVideoSound(boolean z) {
        this.isVideoSound = z;
        return this;
    }

    public void showInterstitial(Activity activity) {
        Interstitial interstitial = this.interstitial;
        if (interstitial != null) {
            interstitial.show(activity);
        }
    }

    public void showReward(Activity activity) {
        Reward reward = this.reward;
        if (reward != null) {
            reward.showReward(activity);
        }
    }

    public void showSplash(ViewGroup viewGroup) {
        Splash splash = this.splash;
        if (splash != null) {
            splash.show(viewGroup);
        }
    }
}
