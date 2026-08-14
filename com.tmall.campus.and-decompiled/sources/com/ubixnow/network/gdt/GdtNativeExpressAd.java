package com.ubixnow.network.gdt;

import android.content.Context;
import android.view.View;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.p1274qq.p1275e.ads.cfg.VideoOption;
import com.p1274qq.p1275e.ads.nativ.ADSize;
import com.p1274qq.p1275e.ads.nativ.NativeExpressAD;
import com.p1274qq.p1275e.ads.nativ.NativeExpressADView;
import com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener;
import com.p1274qq.p1275e.comm.util.AdError;
import com.ubixnow.adtype.nativead.api.UMNNativeParams;
import com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.o0OO000o;
import com.ubixnow.ooooo.o0OoOo0;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class GdtNativeExpressAd extends UMNCustomNativeAd {
    private static final String OooO00o = InternalFrame.f52494ID + GdtNativeExpressAd.class.getSimpleName();
    public NativeExpressAD OooO0O0;
    public o000O00 OooO0OO;
    public NativeExpressADView OooO0Oo;

    public GdtNativeExpressAd(Context context, UMNNativeParams uMNNativeParams, String str, final o0OoOo0 o0oooo0) {
        String str2;
        boolean z;
        int i = uMNNativeParams.width;
        int iOooO00o = i > 0 ? o0OO000o.OooO00o(i) : -1;
        int i2 = uMNNativeParams.height;
        int iOooO00o2 = i2 > 0 ? o0OO000o.OooO00o(i2) : -2;
        this.configInfo = o0oooo0;
        oO00o00O.OooO0O0(OooO00o, "----gdt express height wid:" + iOooO00o + " hei:" + iOooO00o2);
        this.OooO0O0 = new NativeExpressAD(context, new ADSize(iOooO00o, iOooO00o2), str, new NativeExpressAD.NativeExpressADListener() { // from class: com.ubixnow.network.gdt.GdtNativeExpressAd.1
            @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
            public void onADClicked(NativeExpressADView nativeExpressADView) {
                GdtNativeExpressAd.this.showLog(GdtNativeExpressAd.OooO00o, "onADClicked");
                GdtNativeExpressAd.this.notifyAdClicked();
            }

            @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
            public void onADClosed(NativeExpressADView nativeExpressADView) {
                GdtNativeExpressAd.this.showLog(GdtNativeExpressAd.OooO00o, "onADClosed");
                GdtNativeExpressAd.this.notifyAdDislikeClick();
            }

            @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
            public void onADExposure(NativeExpressADView nativeExpressADView) {
                GdtNativeExpressAd.this.showLog(GdtNativeExpressAd.OooO00o, "onADExposure");
                GdtNativeExpressAd.this.notifyAdExposure();
            }

            @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
            public void onADLeftApplication(NativeExpressADView nativeExpressADView) {
                GdtNativeExpressAd.this.showLog(GdtNativeExpressAd.OooO00o, "onADLeftApplication");
            }

            @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
            public void onADLoaded(List<NativeExpressADView> list) {
                if (list.size() > 0) {
                    NativeExpressADView nativeExpressADView = list.get(0);
                    try {
                        if (o0oooo0.getBaseAdConfig().OooO00o.OooOO0O == 1) {
                            GdtNativeExpressAd.this.showLog(GdtNativeExpressAd.OooO00o, "price:" + nativeExpressADView.getECPM());
                            o0oooo0.setBiddingEcpm(nativeExpressADView.getECPM());
                        }
                    } catch (Exception e) {
                        oO00o00O.OooO00o(e);
                    }
                    GdtNativeExpressAd.this.onAdDataLoaded(o0oooo0);
                    nativeExpressADView.render();
                    nativeExpressADView.setMediaListener(new NativeExpressMediaListener() { // from class: com.ubixnow.network.gdt.GdtNativeExpressAd.1.1
                        @Override // com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener
                        public void onVideoCached(NativeExpressADView nativeExpressADView2) {
                            GdtNativeExpressAd.this.showLog(GdtNativeExpressAd.OooO00o, "onVideoCached");
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener
                        public void onVideoComplete(NativeExpressADView nativeExpressADView2) {
                            GdtNativeExpressAd.this.showLog(GdtNativeExpressAd.OooO00o, "onVideoComplete");
                            GdtNativeExpressAd.this.notifyAdVideoEnd();
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener
                        public void onVideoError(NativeExpressADView nativeExpressADView2, AdError adError) {
                            GdtNativeExpressAd.this.showLog(GdtNativeExpressAd.OooO00o, "onVideoError");
                            GdtNativeExpressAd.this.notifyAdVideoError();
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener
                        public void onVideoInit(NativeExpressADView nativeExpressADView2) {
                            GdtNativeExpressAd.this.showLog(GdtNativeExpressAd.OooO00o, "onVideoInit");
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener
                        public void onVideoLoading(NativeExpressADView nativeExpressADView2) {
                            GdtNativeExpressAd.this.showLog(GdtNativeExpressAd.OooO00o, "onVideoLoading");
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener
                        public void onVideoPageClose(NativeExpressADView nativeExpressADView2) {
                            GdtNativeExpressAd.this.showLog(GdtNativeExpressAd.OooO00o, "onVideoPageClose");
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener
                        public void onVideoPageOpen(NativeExpressADView nativeExpressADView2) {
                            GdtNativeExpressAd.this.showLog(GdtNativeExpressAd.OooO00o, "onVideoPageOpen");
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener
                        public void onVideoPause(NativeExpressADView nativeExpressADView2) {
                            GdtNativeExpressAd.this.showLog(GdtNativeExpressAd.OooO00o, "onVideoPause");
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener
                        public void onVideoReady(NativeExpressADView nativeExpressADView2, long j) {
                            GdtNativeExpressAd.this.showLog(GdtNativeExpressAd.OooO00o, "onVideoReady");
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener
                        public void onVideoStart(NativeExpressADView nativeExpressADView2) {
                            GdtNativeExpressAd.this.showLog(GdtNativeExpressAd.OooO00o, "onVideoStart");
                            GdtNativeExpressAd.this.notifyAdVideoStart();
                        }
                    });
                }
            }

            @Override // com.qq.e.ads.NativeAbstractAD.BasicADListener
            public void onNoAD(AdError adError) {
                GdtNativeExpressAd.this.showLog(GdtNativeExpressAd.OooO00o, "express onError " + adError.getErrorMsg());
                o000O00 o000o00 = GdtNativeExpressAd.this.OooO0OO;
                if (o000o00 != null) {
                    o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, adError.getErrorCode() + "", adError.getErrorMsg()).setInfo((Object) o0oooo0));
                }
            }

            @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
            public void onRenderFail(NativeExpressADView nativeExpressADView) {
                GdtNativeExpressAd.this.showLog(GdtNativeExpressAd.OooO00o, "onRenderFail");
                GdtNativeExpressAd gdtNativeExpressAd = GdtNativeExpressAd.this;
                oO00o00.OooO00o oooO00o = oO00o00.OooO00o.RENDER_FAIL;
                gdtNativeExpressAd.onADRenderFail(oooO00o.OooO00o(), oooO00o.OooO0O0(), o0oooo0);
            }

            @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
            public void onRenderSuccess(NativeExpressADView nativeExpressADView) {
                GdtNativeExpressAd.this.showLog(GdtNativeExpressAd.OooO00o, "onRenderSuccess");
                GdtNativeExpressAd.this.OooO0Oo = nativeExpressADView;
                ArrayList arrayList = new ArrayList();
                arrayList.add(GdtNativeExpressAd.this);
                o0OoOo0 o0oooo02 = o0oooo0;
                o0oooo02.OooO00o = arrayList;
                try {
                    if (GdtNativeExpressAd.this.OooO0OO != null) {
                        if (o0oooo02.getBaseAdConfig().OooO00o.OooOO0O == 1) {
                            GdtNativeExpressAd.this.showLog(GdtNativeExpressAd.OooO00o, "price:" + nativeExpressADView.getECPM());
                            o0oooo0.setBiddingEcpm(nativeExpressADView.getECPM());
                        }
                        GdtNativeExpressAd.this.OooO0OO.onAdCacheSuccess(o0oooo0);
                    }
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
            }
        });
        int i3 = 1;
        if (o0oooo0.getBaseAdConfig().OooOOOO != null) {
            z = o0oooo0.getBaseAdConfig().OooOOOO.Oooo0OO;
            str2 = o0oooo0.getBaseAdConfig().OooOOOO.Oooo0;
        } else {
            str2 = "";
            z = true;
        }
        str2.hashCode();
        if (str2.equals("2")) {
            i3 = 0;
        } else if (str2.equals("3")) {
            i3 = 2;
        }
        this.OooO0O0.setVideoOption(new VideoOption.Builder().setAutoPlayMuted(z).setAutoPlayPolicy(i3).build());
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000OO
    public void destroy() {
        try {
            NativeExpressADView nativeExpressADView = this.OooO0Oo;
            if (nativeExpressADView != null) {
                nativeExpressADView.destroy();
            }
            this.OooO0Oo = null;
            this.OooO0O0 = null;
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public View getAdMediaView(Object... objArr) {
        return this.OooO0Oo;
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd
    public String getNativeExpressType() {
        NativeExpressADView nativeExpressADView = this.OooO0Oo;
        if (nativeExpressADView == null || nativeExpressADView.getBoundData() == null || this.OooO0Oo.getBoundData().getVideoDuration() <= 0) {
            return "0";
        }
        showLog(OooO00o, this.OooO0Oo.getBoundData().getVideoDuration() + "");
        return "1";
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public boolean isNativeExpress() {
        return true;
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd
    public boolean isValid() {
        NativeExpressADView nativeExpressADView = this.OooO0Oo;
        if (nativeExpressADView != null) {
            return nativeExpressADView.isValid();
        }
        return false;
    }

    public void loadAd(o000O00 o000o00) {
        this.OooO0OO = o000o00;
        this.OooO0O0.loadAD(1);
    }

    @Override // com.ubixnow.ooooo.o000OO
    public void notifyLoss(o00O00 o00o00) {
        try {
            NativeExpressADView nativeExpressADView = this.OooO0Oo;
            if (nativeExpressADView != null) {
                nativeExpressADView.sendLossNotification(GdtBiddingUtils.getFailInfo(o00o00));
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(OooO00o, "竞价回传_notifyLoss:" + GdtBiddingUtils.getFailInfo(o00o00));
                }
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o000OO
    public void notifyWin(o00O00 o00o00) {
        try {
            NativeExpressADView nativeExpressADView = this.OooO0Oo;
            if (nativeExpressADView != null) {
                nativeExpressADView.sendWinNotification(GdtBiddingUtils.getSuccMap(o00o00));
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(OooO00o, "竞价回传_notifyWin:" + GdtBiddingUtils.getSuccMap(o00o00));
                }
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }
}
