package com.ubixnow.network.ubix2;

import android.content.Context;
import android.view.View;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.AdSize;
import com.ubix.ssp.open.UBiXAdLossInfo;
import com.ubix.ssp.open.manager.UBiXAdManager;
import com.ubix.ssp.open.nativee.express.NativeExpressAd;
import com.ubix.ssp.open.nativee.express.UBiXNativeExpressAdListener;
import com.ubix.ssp.open.nativee.express.UBiXNativeExpressInteractionListener;
import com.ubix.ssp.open.nativee.express.UBiXNativeExpressManager;
import com.ubix.ssp.open.nativee.express.UBiXNativeExpressVideoListener;
import com.ubixnow.adtype.nativead.api.UMNNativeParams;
import com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.o00O00o0;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.ooooo.o0OoOo0;
import com.ubixnow.ooooo.oO00Oo00;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class UbixNativeExpressAd extends UMNCustomNativeAd {
    private NativeExpressAd OooO0O0;
    private View OooO0OO;
    public final String OooO00o = InternalFrame.f52494ID + getClass().getSimpleName();
    private UBiXNativeExpressManager OooO0Oo = UBiXAdManager.createNativeExpressAd();

    public UbixNativeExpressAd(Context context, UMNNativeParams uMNNativeParams, String str, final o0OoOo0 o0oooo0) {
        int i;
        this.OooO0Oo.loadNativeExpressAd(BaseUtils.getContext(), str, (uMNNativeParams == null || (i = uMNNativeParams.width) <= 0) ? new AdSize(-1, -2) : new AdSize(oO00Oo00.OooO0O0(i), -2), new UBiXNativeExpressAdListener() { // from class: com.ubixnow.network.ubix2.UbixNativeExpressAd.1
            @Override // com.ubix.ssp.open.nativee.express.UBiXNativeExpressAdListener
            public void onAdLoadFailed(AdError adError) {
                if (UbixNativeExpressAd.this.loadListener == null || adError == null) {
                    return;
                }
                UbixNativeExpressAd ubixNativeExpressAd = UbixNativeExpressAd.this;
                ubixNativeExpressAd.showLog(ubixNativeExpressAd.OooO00o, "onAdLoadFailed express onError code:" + adError.getErrorCode() + ",msg:" + adError.getErrorMessage());
                o000O00 o000o00 = UbixNativeExpressAd.this.loadListener;
                StringBuilder sb = new StringBuilder();
                sb.append(adError.getErrorCode());
                sb.append("");
                o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, sb.toString(), adError.getErrorMessage()).setInfo((Object) o0oooo0));
            }

            @Override // com.ubix.ssp.open.nativee.express.UBiXNativeExpressAdListener
            public void onAdLoadSucceed(List<NativeExpressAd> list) {
                try {
                    UbixNativeExpressAd ubixNativeExpressAd = UbixNativeExpressAd.this;
                    ubixNativeExpressAd.showLog(ubixNativeExpressAd.OooO00o, "onAdLoadSucceed");
                    if (list != null && list.size() != 0) {
                        UbixNativeExpressAd.this.OooO0O0 = list.get(0);
                        try {
                            if (o0oooo0.getBaseAdConfig().OooO00o.OooOO0O == 1) {
                                UbixNativeExpressAd ubixNativeExpressAd2 = UbixNativeExpressAd.this;
                                ubixNativeExpressAd2.showLog(ubixNativeExpressAd2.OooO00o, "price:" + UbixNativeExpressAd.this.OooO0O0.getPrice());
                                o0oooo0.setBiddingEcpm((int) UbixNativeExpressAd.this.OooO0O0.getPrice());
                            }
                        } catch (Exception e) {
                            oO00o00O.OooO00o(e);
                        }
                        UbixNativeExpressAd.this.onAdDataLoaded(o0oooo0);
                        UbixNativeExpressAd.this.OooO00o(o0oooo0);
                        return;
                    }
                    if (UbixNativeExpressAd.this.loadListener != null) {
                        UbixNativeExpressAd.this.loadListener.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg).setInfo((Object) o0oooo0));
                    }
                } catch (Exception unused) {
                }
            }
        });
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000OO
    public void destroy() {
        if (this.OooO0O0 != null) {
            this.OooO0O0 = null;
        }
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public View getAdMediaView(Object... objArr) {
        NativeExpressAd nativeExpressAd;
        try {
            String str = this.OooO00o;
            StringBuilder sb = new StringBuilder();
            sb.append("getAdMediaView ");
            sb.append(this.OooO0OO != null);
            showLog(str, sb.toString());
            if (this.OooO0OO == null && (nativeExpressAd = this.OooO0O0) != null) {
                this.OooO0OO = nativeExpressAd.getNativeExpressView();
                String str2 = this.OooO00o;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("getAdMediaView ");
                sb2.append(this.OooO0OO != null);
                showLog(str2, sb2.toString());
                this.OooO0O0.setNativeExpressVideoListener(new UBiXNativeExpressVideoListener() { // from class: com.ubixnow.network.ubix2.UbixNativeExpressAd.3
                    @Override // com.ubix.ssp.open.nativee.express.UBiXNativeExpressVideoListener
                    public void onVideoComplete() {
                        UbixNativeExpressAd ubixNativeExpressAd = UbixNativeExpressAd.this;
                        ubixNativeExpressAd.showLog(ubixNativeExpressAd.OooO00o, "onVideoComplete");
                        UbixNativeExpressAd.this.notifyAdVideoEnd();
                    }

                    @Override // com.ubix.ssp.open.nativee.express.UBiXNativeExpressVideoListener
                    public void onVideoError(AdError adError) {
                        UbixNativeExpressAd ubixNativeExpressAd = UbixNativeExpressAd.this;
                        ubixNativeExpressAd.showLog(ubixNativeExpressAd.OooO00o, "onVideoError");
                        UbixNativeExpressAd.this.notifyAdVideoError();
                    }

                    @Override // com.ubix.ssp.open.nativee.express.UBiXNativeExpressVideoListener
                    public void onVideoPause() {
                        UbixNativeExpressAd ubixNativeExpressAd = UbixNativeExpressAd.this;
                        ubixNativeExpressAd.showLog(ubixNativeExpressAd.OooO00o, "onVideoPause");
                    }

                    @Override // com.ubix.ssp.open.nativee.express.UBiXNativeExpressVideoListener
                    public void onVideoProgressUpdate(long j, long j2) {
                    }

                    @Override // com.ubix.ssp.open.nativee.express.UBiXNativeExpressVideoListener
                    public void onVideoResume() {
                        UbixNativeExpressAd ubixNativeExpressAd = UbixNativeExpressAd.this;
                        ubixNativeExpressAd.showLog(ubixNativeExpressAd.OooO00o, "onVideoResume");
                    }

                    @Override // com.ubix.ssp.open.nativee.express.UBiXNativeExpressVideoListener
                    public void onVideoStart() {
                        UbixNativeExpressAd ubixNativeExpressAd = UbixNativeExpressAd.this;
                        ubixNativeExpressAd.showLog(ubixNativeExpressAd.OooO00o, "onVideoStart");
                        UbixNativeExpressAd.this.notifyAdVideoStart();
                    }
                });
            }
            return this.OooO0OO;
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
            return null;
        }
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd
    public String getNativeExpressType() {
        try {
            NativeExpressAd nativeExpressAd = this.OooO0O0;
            if (nativeExpressAd != null) {
                if (nativeExpressAd.isVideoAd()) {
                    return "1";
                }
            }
            return "0";
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
            return "0";
        }
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public boolean isNativeExpress() {
        return true;
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd
    public boolean isValid() {
        try {
            if (this.OooO0O0 == null) {
                oO00o00O.OooO0OO(this.OooO00o, "isValid false");
                return false;
            }
            if (oO00o00O.OooO00o) {
                oO00o00O.OooO0OO(this.OooO00o, "isValid " + this.OooO0O0.isValid());
            }
            return this.OooO0O0.isValid();
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
            return true;
        }
    }

    public void loadAd(o000O00 o000o00) {
        this.loadListener = o000o00;
        OooO00o();
        this.OooO0Oo.loadAd();
    }

    @Override // com.ubixnow.ooooo.o000OO
    public void notifyLoss(o00O00 o00o00) {
        try {
            if (this.OooO0O0 != null) {
                UBiXAdLossInfo failInfo = Ubix2BiddingUtils.getFailInfo(o00o00);
                this.OooO0O0.lossNotice(failInfo);
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(this.OooO00o, "竞价回传_notifyLoss:" + failInfo.getInfo().toString());
                }
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o000OO
    public void notifyWin(o00O00 o00o00) {
        try {
            NativeExpressAd nativeExpressAd = this.OooO0O0;
            if (nativeExpressAd != null) {
                nativeExpressAd.winNotice(Ubix2BiddingUtils.getSecondPrice(o00o00));
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(this.OooO00o, "竞价回传_notifyWin:" + Ubix2BiddingUtils.getSecondPrice(o00o00));
                }
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    private void OooO00o() {
        try {
            if (this.OooO0Oo != null) {
                HashMap<String, String> map = new HashMap<>();
                map.put("sensor_disabled", o0OO000.o000oOoO.OooOOOo ? "0" : "1");
                this.OooO0Oo.setExtraInfo(map);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO00o(final o0OoOo0 o0oooo0) {
        this.OooO0O0.renderExpressNativeAd(new UBiXNativeExpressInteractionListener() { // from class: com.ubixnow.network.ubix2.UbixNativeExpressAd.2
            @Override // com.ubix.ssp.open.nativee.express.UBiXNativeExpressInteractionListener
            public void onAdClicked(View view) {
                UbixNativeExpressAd ubixNativeExpressAd = UbixNativeExpressAd.this;
                ubixNativeExpressAd.showLog(ubixNativeExpressAd.OooO00o, "onAdClicked");
                UbixNativeExpressAd.this.notifyAdClicked();
            }

            @Override // com.ubix.ssp.open.nativee.express.UBiXNativeExpressInteractionListener
            public void onAdClosed() {
                UbixNativeExpressAd ubixNativeExpressAd = UbixNativeExpressAd.this;
                ubixNativeExpressAd.showLog(ubixNativeExpressAd.OooO00o, "onDislikeClicked");
                UbixNativeExpressAd.this.notifyAdDislikeClick();
            }

            @Override // com.ubix.ssp.open.nativee.express.UBiXNativeExpressInteractionListener
            public void onAdExposeFailed(AdError adError) {
                UbixNativeExpressAd ubixNativeExpressAd = UbixNativeExpressAd.this;
                ubixNativeExpressAd.showLog(ubixNativeExpressAd.OooO00o, "onAdExposeFailed:" + adError.getErrorMessage());
            }

            @Override // com.ubix.ssp.open.nativee.express.UBiXNativeExpressInteractionListener
            public void onAdExposed() {
                UbixNativeExpressAd ubixNativeExpressAd = UbixNativeExpressAd.this;
                ubixNativeExpressAd.showLog(ubixNativeExpressAd.OooO00o, "onAdShow");
                UbixNativeExpressAd.this.notifyAdExposure();
            }

            @Override // com.ubix.ssp.open.nativee.express.UBiXNativeExpressInteractionListener
            public void onAdRenderFailed(AdError adError) {
                UbixNativeExpressAd ubixNativeExpressAd = UbixNativeExpressAd.this;
                ubixNativeExpressAd.showLog(ubixNativeExpressAd.OooO00o, "onAdRenderFailed code:" + adError.getErrorCode() + ",msg:" + adError.getErrorMessage());
                UbixNativeExpressAd ubixNativeExpressAd2 = UbixNativeExpressAd.this;
                oO00o00.OooO00o oooO00o = oO00o00.OooO00o.RENDER_FAIL;
                ubixNativeExpressAd2.onADRenderFail(oooO00o.OooO00o(), oooO00o.OooO0O0(), o0oooo0);
            }

            @Override // com.ubix.ssp.open.nativee.express.UBiXNativeExpressInteractionListener
            public void onAdRenderSucceed(View view) {
                try {
                    UbixNativeExpressAd ubixNativeExpressAd = UbixNativeExpressAd.this;
                    ubixNativeExpressAd.showLog(ubixNativeExpressAd.OooO00o, "onAdRenderSucceed");
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(UbixNativeExpressAd.this);
                    o0oooo0.OooO00o = arrayList;
                    if (UbixNativeExpressAd.this.loadListener != null) {
                        if (o0oooo0.getBaseAdConfig().OooO00o.OooOO0O == 1) {
                            UbixNativeExpressAd ubixNativeExpressAd2 = UbixNativeExpressAd.this;
                            ubixNativeExpressAd2.showLog(ubixNativeExpressAd2.OooO00o, "price:" + UbixNativeExpressAd.this.OooO0O0.getPrice());
                            o0oooo0.setBiddingEcpm((int) UbixNativeExpressAd.this.OooO0O0.getPrice());
                        }
                        o0oooo0.devMaterialInfo = UbixUtils.getMaterialInfo(UbixNativeExpressAd.this.OooO0O0);
                        o0oooo0.feedbackMaterialBean = new o00O00o0();
                        UbixNativeExpressAd.this.loadListener.onAdCacheSuccess(o0oooo0);
                    }
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
            }
        });
    }
}
