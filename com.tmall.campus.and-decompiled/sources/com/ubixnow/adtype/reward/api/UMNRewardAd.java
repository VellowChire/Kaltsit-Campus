package com.ubixnow.adtype.reward.api;

import android.app.Activity;
import android.content.Context;
import com.ubixnow.adtype.reward.custom.UMNCustomRewardAdapter;
import com.ubixnow.core.api.UMNError;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o000O00O;
import com.ubixnow.ooooo.o000OOo;
import com.ubixnow.ooooo.o000Oo0;
import com.ubixnow.ooooo.o0O0O00;
import com.ubixnow.ooooo.o0O0o;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.ooooo.oo0o0Oo;
import com.ubixnow.utils.BaseUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
public class UMNRewardAd extends o000Oo0 {
    public static final String TAG = "----ubixreward_dev";
    private UMNRewardParams adParams;
    private final o0O0O00 exportCallBack;
    private WeakReference<Context> mActivityWeakRef;
    private o000OOo manager;

    public UMNRewardAd(Context context, UMNRewardParams uMNRewardParams, UMNRewardListener uMNRewardListener) {
        o0O0O00 o0o0o00 = new o0O0O00();
        this.exportCallBack = o0o0o00;
        if (context != null) {
            this.mActivityWeakRef = new WeakReference<>(context);
            if (BaseUtils.getContext() == null) {
                BaseUtils.init(context.getApplicationContext());
            }
        }
        this.adParams = uMNRewardParams;
        this.devConfig = uMNRewardParams;
        o0o0o00.OooOOOO = uMNRewardListener;
        WeakReference<Context> weakReference = this.mActivityWeakRef;
        if (weakReference != null) {
            this.manager = new o000OOo(weakReference.get(), uMNRewardParams);
        } else {
            this.manager = new o000OOo(context, uMNRewardParams);
        }
        this.f73785ad = this.manager.OooO00o(getEcpmInfo());
        this.baseAdManager = this.manager;
    }

    public void destroy() {
        oO00o00O.OooO0OO(TAG, "开发者调用destroy方法");
        o000OOo o000ooo = this.manager;
        if (o000ooo != null) {
            o000ooo.OooO0o();
        }
    }

    public boolean isValid() {
        oO00o00O.OooO0OO(TAG, "开发者调用isValid方法");
        o000OOo o000ooo = this.manager;
        if (o000ooo != null) {
            return o000ooo.OooO0oO();
        }
        return false;
    }

    public void loadAd() {
        if (BaseUtils.getContext() == null) {
            oO00o00O.OooO0O0("加载广告前请,请先确认context 状态");
            this.exportCallBack.OooOOOO.onError(new UMNError(o0O0o.OooOOOO, o0O0o.OooOOOo));
            return;
        }
        oO00o00O.OooO0Oo("开始请求激励视频广告 slot_id:" + this.adParams.slotId);
        String[] strArrIsCanLoadAd = isCanLoadAd(this.manager.OooO0o0);
        o000O00 o000o00 = new o000O00() { // from class: com.ubixnow.adtype.reward.api.UMNRewardAd.1
            @Override // com.ubixnow.ooooo.o000O00
            public void onAdCacheSuccess(o000O00O o000o00o) {
                oO00o00O.OooO0Oo("onAdCacheSuccess");
                UMNRewardAd.this.exportCallBack.OooO00o(UMNRewardAd.this.manager.OooO00o(), o000o00o);
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onAdDataLoaded(o000O00O o000o00o) {
                oO00o00O.OooO0OO(UMNRewardAd.TAG, "onAdLoaded");
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onAdRenderFail(ErrorInfo errorInfo) {
                oO00o00O.OooO0OO(UMNRewardAd.TAG, "onAdRenderFail");
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onNoAdError(ErrorInfo errorInfo) {
                if (errorInfo != null) {
                    oO00o00O.OooO0Oo("onNoAdError code:" + errorInfo.code + " msg:" + errorInfo.msg);
                }
                UMNRewardAd.this.exportCallBack.OooO00o(UMNRewardAd.this.manager.OooO00o(), errorInfo);
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onTimeout() {
                oO00o00O.OooO0O0(UMNRewardAd.TAG, "总超时时间到 达到检测条件");
                UMNRewardAd.this.manager.OooO0o0();
                o000O00O o000o00oOooO00o = UMNRewardAd.this.manager.OooO00o(new ErrorInfo(o0O0o.o0000oO, oO00o00.ubix_request_timeout_msg));
                if (o000o00oOooO00o == null) {
                    UMNRewardAd.this.exportCallBack.OooO00o(UMNRewardAd.this.manager.OooO00o(), new ErrorInfo(o0O0o.o0000oO, oO00o00.ubix_request_timeout_msg));
                    return;
                }
                try {
                    UMNRewardAd.this.exportCallBack.OooO00o(UMNRewardAd.this.manager.OooO00o(), ((UMNCustomRewardAdapter) o000o00oOooO00o.getAbsBaseAdapter()).absUbixInfo);
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                    UMNRewardAd.this.exportCallBack.OooO00o(UMNRewardAd.this.manager.OooO00o(), new ErrorInfo(o0O0o.o0000O0O, oO00o00.ubix_return_error_msg));
                }
            }
        };
        if (strArrIsCanLoadAd != null) {
            o000o00.onNoAdError(new ErrorInfo(strArrIsCanLoadAd[0], strArrIsCanLoadAd[1]));
        } else {
            this.manager.OooO00o(o000o00);
        }
    }

    public void show(Activity activity) {
        try {
            oO00o00O.OooO0Oo("RewardAd 调用show方法");
            o0O0O00 o0o0o00 = this.exportCallBack;
            o000OOo o000ooo = this.manager;
            o0o0o00.OooO0OO(o000ooo.OooO0o0, o000ooo.OooO00o().OooOO0O);
            if (this.exportCallBack.OooO00o(1)) {
                boolean z = (activity == null || activity.isFinishing() || !isValid()) ? false : true;
                o0O0O00 o0o0o002 = this.exportCallBack;
                o000OOo o000ooo2 = this.manager;
                o0o0o002.OooO0O0(o000ooo2.OooO0o0, o000ooo2.OooO00o().OooOO0O, z);
            }
            if (this.exportCallBack.OooO00o(1) && !this.isShow) {
                this.isShow = true;
                this.manager.OooO00o(activity, new oo0o0Oo() { // from class: com.ubixnow.adtype.reward.api.UMNRewardAd.2
                    @Override // com.ubixnow.ooooo.oo0o0Oo
                    public void onAdClick(o000O00O o000o00o) {
                        oO00o00O.OooO0OO(UMNRewardAd.TAG, "RewardAd onAdClick");
                        UMNRewardAd.this.manager.OooO00o(true);
                        UMNRewardAd.this.exportCallBack.OooO0OO(UMNRewardAd.this.manager.OooO00o(), o000o00o);
                    }

                    @Override // com.ubixnow.ooooo.oo0o0Oo
                    public void onAdDismiss(o000O00O o000o00o) {
                        oO00o00O.OooO0OO(UMNRewardAd.TAG, "RewardAd onAdDismiss");
                        UMNRewardAd.this.exportCallBack.OooO0Oo(UMNRewardAd.this.manager.OooO00o(), o000o00o);
                    }

                    @Override // com.ubixnow.ooooo.oo0o0Oo
                    public void onAdShow(o000O00O o000o00o) {
                        oO00o00O.OooO0OO(UMNRewardAd.TAG, "RewardAd onAdShow");
                        UMNRewardAd.this.manager.OooO00o(false);
                        UMNRewardAd.this.exportCallBack.OooO0o0(UMNRewardAd.this.manager.OooO00o(), o000o00o);
                    }

                    @Override // com.ubixnow.ooooo.oo0o0Oo
                    public void onRewardVerify(o000O00O o000o00o) {
                        oO00o00O.OooO0OO(UMNRewardAd.TAG, "RewardAd onRewardVerify");
                        UMNRewardAd.this.exportCallBack.OooO0o(UMNRewardAd.this.manager.OooO00o(), o000o00o);
                    }

                    @Override // com.ubixnow.ooooo.oo0o0Oo
                    public void onShowError(ErrorInfo errorInfo) {
                        oO00o00O.OooO0OO(UMNRewardAd.TAG, "RewardAd onShowError");
                        UMNRewardAd.this.exportCallBack.OooO0O0(UMNRewardAd.this.manager.OooO00o(), errorInfo);
                    }

                    @Override // com.ubixnow.ooooo.oo0o0Oo
                    public void onVideoPlayComplete(o000O00O o000o00o) {
                        oO00o00O.OooO0OO(UMNRewardAd.TAG, "RewardAd onVideoPlayComplete");
                        UMNRewardAd.this.exportCallBack.OooO0oO(UMNRewardAd.this.manager.OooO00o(), o000o00o);
                    }

                    @Override // com.ubixnow.ooooo.oo0o0Oo
                    public void onVideoPlayStart(o000O00O o000o00o) {
                        oO00o00O.OooO0OO(UMNRewardAd.TAG, "RewardAd onVideoPlayStart");
                        UMNRewardAd.this.exportCallBack.OooO0oo(UMNRewardAd.this.manager.OooO00o(), o000o00o);
                    }

                    @Override // com.ubixnow.ooooo.oo0o0Oo
                    public void onVideoSkip(o000O00O o000o00o) {
                        oO00o00O.OooO0OO(UMNRewardAd.TAG, "RewardAd onVideoSkip");
                        UMNRewardAd.this.exportCallBack.OooO(UMNRewardAd.this.manager.OooO00o(), o000o00o);
                    }
                });
                return;
            }
            oO00o00O.OooO0O0("广告暂未加载成功");
            oO00o00.OooO00o oooO00o = oO00o00.OooO00o.SHOW_ERROR;
            ErrorInfo errorInfo = new ErrorInfo(oooO00o.OooO00o(), oooO00o.OooO0O0());
            errorInfo.object = this.manager.OooO00o().OooOO0O;
            this.exportCallBack.OooO0O0(this.manager.OooO00o(), errorInfo);
        } catch (Exception e) {
            oO00o00O.OooO0O0(TAG, "RewardAd show异常 " + e.getMessage());
        }
    }
}
