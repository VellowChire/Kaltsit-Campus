package com.ubixnow.adtype.banner.api;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.ubixnow.adtype.banner.custom.UMNCustomBannerAdapter;
import com.ubixnow.core.api.UMNError;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.OooO;
import com.ubixnow.ooooo.OooO0o;
import com.ubixnow.ooooo.OooOO0;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o000O00O;
import com.ubixnow.ooooo.o000Oo0;
import com.ubixnow.ooooo.o0O0o;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o000;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
public class UMNBannerAd extends o000Oo0 {
    public static final String TAG = "----ubixBanner_DEV";
    public int adPosition;
    private final OooO exportCallBack;
    public boolean isUsedOriginViewGroup;
    private WeakReference<Context> mActivityWeakRef;
    private OooOO0 manager;

    public UMNBannerAd(Context context, UMNBannerParams uMNBannerParams, UMNBannerListener uMNBannerListener) {
        OooO oooO = new OooO();
        this.exportCallBack = oooO;
        this.isUsedOriginViewGroup = true;
        this.adPosition = 0;
        oO00o00O.OooO0OO(TAG, "pub_height:" + uMNBannerParams.height + "pub_width:" + uMNBannerParams.width + " slotId: " + uMNBannerParams.slotId);
        if (context != null) {
            this.mActivityWeakRef = new WeakReference<>(context);
            if (BaseUtils.getContext() == null) {
                BaseUtils.init(context.getApplicationContext());
            }
        }
        this.devConfig = uMNBannerParams;
        oooO.OooOOOO = uMNBannerListener;
        WeakReference<Context> weakReference = this.mActivityWeakRef;
        if (weakReference != null) {
            this.manager = new OooOO0(weakReference.get(), uMNBannerParams);
        } else {
            this.manager = new OooOO0(context, uMNBannerParams);
        }
        this.f73785ad = this.manager.OooO00o(getEcpmInfo());
        this.baseAdManager = this.manager;
    }

    public void destroy() {
        StringBuilder sb = new StringBuilder();
        sb.append("----destroy: ");
        sb.append(this.manager != null);
        oO00o00O.OooO0O0(TAG, sb.toString());
        OooOO0 oooOO0 = this.manager;
        if (oooOO0 != null) {
            oooOO0.OooO0o();
        }
    }

    public View getBannerView() {
        StringBuilder sb = new StringBuilder();
        sb.append("----getBannerView: ");
        sb.append(this.manager != null);
        oO00o00O.OooO0O0(TAG, sb.toString());
        OooOO0 oooOO0 = this.manager;
        if (oooOO0 != null) {
            return oooOO0.OooO0oO();
        }
        return null;
    }

    public boolean isValid() {
        StringBuilder sb = new StringBuilder();
        sb.append("----isValid: ");
        sb.append(this.manager != null);
        oO00o00O.OooO0O0(TAG, sb.toString());
        OooOO0 oooOO0 = this.manager;
        if (oooOO0 != null) {
            return oooOO0.OooO0oo();
        }
        return false;
    }

    public void loadAd() {
        if (BaseUtils.getContext() == null) {
            oO00o00O.OooO0O0("加载广告前请,请先确认context 状态");
            this.exportCallBack.OooOOOO.onError(new UMNError(o0O0o.OooOOOO, o0O0o.OooOOOo));
            return;
        }
        String[] strArrIsCanLoadAd = isCanLoadAd(this.manager.OooO0o0);
        oO00o00O.OooO0Oo("开始请求横幅广告 slot_id:" + this.devConfig.slotId);
        o000O00 o000o00 = new o000O00() { // from class: com.ubixnow.adtype.banner.api.UMNBannerAd.1
            @Override // com.ubixnow.ooooo.o000O00
            public void onAdCacheSuccess(o000O00O o000o00o) {
                oO00o00O.OooO0Oo("onAdCacheSuccess");
                UMNBannerAd.this.exportCallBack.OooO00o(UMNBannerAd.this.manager.OooO00o(), o000o00o);
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onAdDataLoaded(o000O00O o000o00o) {
                oO00o00O.OooO0OO(UMNBannerAd.TAG, "onAdLoaded");
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onAdRenderFail(ErrorInfo errorInfo) {
                oO00o00O.OooO0OO(UMNBannerAd.TAG, "onAdRenderFail");
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onNoAdError(ErrorInfo errorInfo) {
                if (errorInfo != null) {
                    oO00o00O.OooO0Oo("onNoAdError code:" + errorInfo.code + " msg:" + errorInfo.msg);
                }
                UMNBannerAd.this.exportCallBack.OooO00o(UMNBannerAd.this.manager.OooO00o(), errorInfo);
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onTimeout() {
                oO00o00O.OooO0O0(UMNBannerAd.TAG, "总超时时间到 达到检测条件");
                UMNBannerAd.this.manager.OooO0o0();
                o000O00O o000o00oOooO00o = UMNBannerAd.this.manager.OooO00o(new ErrorInfo(o0O0o.o0000oO, oO00o00.ubix_request_timeout_msg));
                if (o000o00oOooO00o == null) {
                    UMNBannerAd.this.exportCallBack.OooO00o(UMNBannerAd.this.manager.OooO00o(), new ErrorInfo(o0O0o.o0000oO, oO00o00.ubix_request_timeout_msg));
                    return;
                }
                try {
                    UMNBannerAd.this.exportCallBack.OooO00o(UMNBannerAd.this.manager.OooO00o(), ((UMNCustomBannerAdapter) o000o00oOooO00o.getAbsBaseAdapter()).absUbixInfo);
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                    UMNBannerAd.this.exportCallBack.OooO00o(UMNBannerAd.this.manager.OooO00o(), new ErrorInfo(o0O0o.o0000O0O, oO00o00.ubix_return_error_msg));
                }
            }
        };
        if (strArrIsCanLoadAd != null) {
            o000o00.onNoAdError(new ErrorInfo(strArrIsCanLoadAd[0], strArrIsCanLoadAd[1]));
        } else {
            this.manager.OooO00o(o000o00);
        }
    }

    public void show(final ViewGroup viewGroup) {
        oO00o00O.OooO0O0("Banner 广告 调用show方法 ");
        BaseUtils.runInMainThread(new Runnable() { // from class: com.ubixnow.adtype.banner.api.UMNBannerAd.2
            /* JADX WARN: Removed duplicated region for block: B:25:0x0094 A[Catch: Exception -> 0x0088, TryCatch #1 {Exception -> 0x0088, blocks: (B:14:0x005c, B:16:0x0073, B:18:0x0079, B:20:0x0085, B:24:0x008b, B:26:0x00ca, B:28:0x00d0, B:30:0x00d4, B:31:0x00d6, B:25:0x0094), top: B:38:0x005c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                ViewGroup viewGroup2;
                try {
                    UMNBannerAd.this.exportCallBack.OooO0OO(UMNBannerAd.this.manager.OooO0o0, UMNBannerAd.this.manager.OooO00o().OooOO0O);
                    if (UMNBannerAd.this.exportCallBack.OooO00o(1)) {
                        UMNBannerAd.this.exportCallBack.OooO0O0(UMNBannerAd.this.manager.OooO0o0, UMNBannerAd.this.manager.OooO00o().OooOO0O, UMNBannerAd.this.isValid() && (viewGroup2 = viewGroup) != null && viewGroup2.getVisibility() == 0);
                    }
                } catch (Exception unused) {
                }
                try {
                    final FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
                    if (UMNBannerAd.this.exportCallBack.OooO00o(1)) {
                        UMNBannerAd uMNBannerAd = UMNBannerAd.this;
                        if (uMNBannerAd.isShow) {
                            oO00o00O.OooO0O0("广告暂未加载成功");
                            oO00o00.OooO00o oooO00o = oO00o00.OooO00o.SHOW_ERROR;
                            ErrorInfo errorInfo = new ErrorInfo(oooO00o.OooO00o(), oooO00o.OooO0O0());
                            errorInfo.object = UMNBannerAd.this.manager.OooO00o().OooOO0O;
                            UMNBannerAd.this.exportCallBack.OooO0O0(UMNBannerAd.this.manager.OooO00o(), errorInfo);
                        } else {
                            uMNBannerAd.isShow = true;
                            uMNBannerAd.manager.OooO00o(UMNBannerAd.this.isUsedOriginViewGroup ? viewGroup : frameLayout, new OooO0o() { // from class: com.ubixnow.adtype.banner.api.UMNBannerAd.2.1
                                @Override // com.ubixnow.ooooo.OooO0o
                                public void onAdClick(o000O00O o000o00o) {
                                    oO00o00O.OooO0OO(UMNBannerAd.TAG, "Banner广告 onAdClick");
                                    UMNBannerAd.this.exportCallBack.OooO0OO(UMNBannerAd.this.manager.OooO00o(), o000o00o);
                                }

                                @Override // com.ubixnow.ooooo.OooO0o
                                public void onAdDismiss(o000O00O o000o00o) {
                                    oO00o00O.OooO0OO(UMNBannerAd.TAG, "Banner广告 onAdDismiss");
                                    UMNBannerAd.this.exportCallBack.OooO0Oo(UMNBannerAd.this.manager.OooO00o(), o000o00o);
                                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                                        try {
                                            if ((viewGroup.getChildAt(i) instanceof TextView) && "UBIX".equals(((TextView) viewGroup.getChildAt(i)).getText().toString())) {
                                                RunnableC234612 runnableC234612 = RunnableC234612.this;
                                                if (!UMNBannerAd.this.isUsedOriginViewGroup) {
                                                    frameLayout.removeView(viewGroup.getChildAt(i));
                                                    return;
                                                } else {
                                                    ViewGroup viewGroup3 = viewGroup;
                                                    viewGroup3.removeView(viewGroup3.getChildAt(i));
                                                    return;
                                                }
                                            }
                                        } catch (Exception unused2) {
                                            return;
                                        }
                                    }
                                }

                                @Override // com.ubixnow.ooooo.OooO0o
                                public void onAdShow(o000O00O o000o00o) {
                                    oO00o00O.OooO0OO(UMNBannerAd.TAG, "Banner广告 onAdShow");
                                    UMNBannerAd.this.exportCallBack.OooO0o0(UMNBannerAd.this.manager.OooO00o(), o000o00o);
                                }

                                @Override // com.ubixnow.ooooo.OooO0o
                                public void onShowError(ErrorInfo errorInfo2) {
                                    oO00o00O.OooO0OO(UMNBannerAd.TAG, "Banner广告 onShowError");
                                    UMNBannerAd.this.exportCallBack.OooO0O0(UMNBannerAd.this.manager.OooO00o(), errorInfo2);
                                }
                            });
                        }
                    }
                    UMNBannerAd uMNBannerAd2 = UMNBannerAd.this;
                    int i = uMNBannerAd2.adPosition;
                    if (i != 0) {
                        ViewGroup viewGroup3 = frameLayout;
                        if (uMNBannerAd2.isUsedOriginViewGroup) {
                            viewGroup3 = viewGroup;
                        }
                        oO00o000.OooO00o(viewGroup3, i);
                    }
                } catch (Exception e) {
                    Log.e("-----", "显示异常 " + e.getMessage());
                }
            }
        });
    }
}
