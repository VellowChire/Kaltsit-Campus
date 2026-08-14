package com.ubixnow.network.gdt;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.p1274qq.p1275e.ads.rewardvideo.RewardVideoAD;
import com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener;
import com.p1274qq.p1275e.comm.util.AdError;
import com.ubixnow.adtype.reward.custom.UMNCustomRewardAdapter;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.o00O000o;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class GdtRewardAdapter extends UMNCustomRewardAdapter {
    private RewardVideoAD OooO00o;
    private final String OooO0O0 = this.customTag + GdtInitManager.getInstance().getName();

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        showLog(this.OooO0O0, "destory");
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public boolean isValid() {
        RewardVideoAD rewardVideoAD = this.OooO00o;
        if (rewardVideoAD != null) {
            return rewardVideoAD.isValid();
        }
        return false;
    }

    public void loadAd(Context context) {
        showLog(this.OooO0O0, "loadAd SlotId: " + this.adsSlotid + " isMute: " + this.isMute);
        RewardVideoAD rewardVideoAD = new RewardVideoAD(context, this.adsSlotid, new RewardVideoADListener() { // from class: com.ubixnow.network.gdt.GdtRewardAdapter.2
            @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
            public void onADClick() {
                GdtRewardAdapter gdtRewardAdapter = GdtRewardAdapter.this;
                gdtRewardAdapter.showLog(gdtRewardAdapter.OooO0O0, "onADClick");
                if (GdtRewardAdapter.this.eventListener != null) {
                    GdtRewardAdapter.this.eventListener.onAdClick(GdtRewardAdapter.this.absUbixInfo);
                }
            }

            @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
            public void onADClose() {
                GdtRewardAdapter gdtRewardAdapter = GdtRewardAdapter.this;
                gdtRewardAdapter.showLog(gdtRewardAdapter.OooO0O0, "onADClose");
                if (GdtRewardAdapter.this.eventListener != null) {
                    GdtRewardAdapter.this.eventListener.onAdDismiss(GdtRewardAdapter.this.absUbixInfo);
                }
            }

            @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
            public void onADExpose() {
                GdtRewardAdapter gdtRewardAdapter = GdtRewardAdapter.this;
                gdtRewardAdapter.showLog(gdtRewardAdapter.OooO0O0, "onADExpose");
                if (GdtRewardAdapter.this.eventListener != null) {
                    GdtRewardAdapter.this.eventListener.onAdShow(GdtRewardAdapter.this.absUbixInfo);
                    GdtRewardAdapter.this.eventListener.onVideoPlayStart(GdtRewardAdapter.this.absUbixInfo);
                }
            }

            @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
            public void onADLoad() {
                try {
                    GdtRewardAdapter gdtRewardAdapter = GdtRewardAdapter.this;
                    gdtRewardAdapter.showLog(gdtRewardAdapter.OooO0O0, "onADLoad");
                    GdtRewardAdapter gdtRewardAdapter2 = GdtRewardAdapter.this;
                    if (gdtRewardAdapter2.loadListener != null) {
                        if (gdtRewardAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                            gdtRewardAdapter2.showLog(o00O000o.TAG, "price:" + GdtRewardAdapter.this.OooO00o.getECPM());
                            GdtRewardAdapter gdtRewardAdapter3 = GdtRewardAdapter.this;
                            gdtRewardAdapter3.absUbixInfo.setBiddingEcpm(gdtRewardAdapter3.OooO00o.getECPM());
                        }
                        GdtRewardAdapter gdtRewardAdapter4 = GdtRewardAdapter.this;
                        gdtRewardAdapter4.loadListener.onAdCacheSuccess(gdtRewardAdapter4.absUbixInfo);
                        GdtRewardAdapter.this.isLoadSuc = true;
                    }
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
            }

            @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
            public void onADShow() {
                GdtRewardAdapter gdtRewardAdapter = GdtRewardAdapter.this;
                gdtRewardAdapter.showLog(gdtRewardAdapter.OooO0O0, "onADShow");
            }

            @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
            public void onError(AdError adError) {
                GdtRewardAdapter gdtRewardAdapter = GdtRewardAdapter.this;
                gdtRewardAdapter.showLog(gdtRewardAdapter.OooO0O0, "onError code:" + adError.getErrorCode() + ",msg:" + adError.getErrorMsg());
                GdtRewardAdapter gdtRewardAdapter2 = GdtRewardAdapter.this;
                if (gdtRewardAdapter2.loadListener != null) {
                    if (!gdtRewardAdapter2.isLoadSuc || GdtRewardAdapter.this.eventListener == null) {
                        GdtRewardAdapter.this.onAdDataLoadFailed(adError.getErrorCode(), adError.getErrorMsg());
                        return;
                    }
                    GdtRewardAdapter.this.eventListener.onShowError(new ErrorInfo(oO00o00.ubix_show_error, oO00o00.ubix_videoshow_error_msg, adError.getErrorCode() + "", GdtInitManager.getInstance().getName() + adError.getErrorMsg()).setInfo((Object) GdtRewardAdapter.this.absUbixInfo));
                }
            }

            @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
            public void onReward(Map<String, Object> map) {
                GdtRewardAdapter gdtRewardAdapter = GdtRewardAdapter.this;
                gdtRewardAdapter.showLog(gdtRewardAdapter.OooO0O0, "onReward");
                if (GdtRewardAdapter.this.eventListener != null) {
                    GdtRewardAdapter.this.eventListener.onRewardVerify(GdtRewardAdapter.this.absUbixInfo);
                }
            }

            @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
            public void onVideoCached() {
                GdtRewardAdapter gdtRewardAdapter = GdtRewardAdapter.this;
                gdtRewardAdapter.showLog(gdtRewardAdapter.OooO0O0, "onVideoCached");
            }

            @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
            public void onVideoComplete() {
                GdtRewardAdapter gdtRewardAdapter = GdtRewardAdapter.this;
                gdtRewardAdapter.showLog(gdtRewardAdapter.OooO0O0, "onVideoComplete");
                if (GdtRewardAdapter.this.eventListener != null) {
                    GdtRewardAdapter.this.eventListener.onVideoPlayComplete(GdtRewardAdapter.this.absUbixInfo);
                }
            }
        }, this.isMute ^ true);
        this.OooO00o = rewardVideoAD;
        rewardVideoAD.loadAD();
    }

    @Override // com.ubixnow.adtype.reward.custom.UMNCustomRewardAdapter
    public void loadRewardAd(final Context context, o0000O o0000o) {
        createADInfo(o0000o);
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(this.adsSlotid)) {
            GdtInitManager.getInstance().initSDK(context.getApplicationContext(), o0000o, new o000O() { // from class: com.ubixnow.network.gdt.GdtRewardAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = GdtRewardAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo("500041", GdtInitManager.getInstance().getName() + oO00o00.ubix_initError_msg + th.getMessage()).setInfo((Object) GdtRewardAdapter.this.absUbixInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    GdtRewardAdapter.this.loadAd(context);
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, GdtInitManager.getInstance().getName() + oO00o00.ubix_appIdorPlaceIdNull_msg).setInfo((Object) this.absUbixInfo));
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyLoss(o00O00 o00o00) {
        try {
            RewardVideoAD rewardVideoAD = this.OooO00o;
            if (rewardVideoAD != null) {
                rewardVideoAD.sendLossNotification(GdtBiddingUtils.getFailInfo(o00o00));
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(o00O000o.TAG, "竞价回传_notifyLoss:" + GdtBiddingUtils.getFailInfo(o00o00));
                }
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyWin(o00O00 o00o00) {
        try {
            RewardVideoAD rewardVideoAD = this.OooO00o;
            if (rewardVideoAD != null) {
                rewardVideoAD.sendWinNotification(GdtBiddingUtils.getSuccMap(o00o00));
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(o00O000o.TAG, "竞价回传_notifyWin:" + GdtBiddingUtils.getSuccMap(o00o00));
                }
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.adtype.reward.custom.UMNCustomRewardAdapter
    public void show(Activity activity) {
        showLog(this.OooO0O0, "show() ");
        RewardVideoAD rewardVideoAD = this.OooO00o;
        if (rewardVideoAD == null || activity == null) {
            return;
        }
        rewardVideoAD.showAD(activity);
    }
}
