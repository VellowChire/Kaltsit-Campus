package com.ubixnow.network.baidu;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.mobads.sdk.api.BaiduNativeManager;
import com.baidu.mobads.sdk.api.ExpressResponse;
import com.ubixnow.adtype.nativead.api.UMNNativeParams;
import com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd;
import com.ubixnow.core.bean.UMNNativeExtraInfo;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.o0OoOo0;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class BdNativeExpressAd extends UMNCustomNativeAd {
    private final String OooO00o = "-----" + BdNativeExpressAd.class.getSimpleName();
    public BaiduNativeManager OooO0O0;
    public ExpressResponse OooO0OO;
    private long OooO0Oo;

    public BdNativeExpressAd(Context context, UMNNativeParams uMNNativeParams, String str, o0OoOo0 o0oooo0) {
        this.OooO0O0 = new BaiduNativeManager(context.getApplicationContext(), str);
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000OO
    public void destroy() {
        showLog(this.OooO00o, "destroy");
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public View getAdMediaView(Object... objArr) {
        try {
            return this.OooO0OO.getExpressAdView();
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
            return null;
        }
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public boolean isNativeExpress() {
        return true;
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd
    public boolean isValid() {
        if (this.OooO0OO == null) {
            return false;
        }
        if (oO00o00O.OooO00o) {
            oO00o00O.OooO0OO(this.OooO00o, "isValid " + this.OooO0OO.isAdAvailable());
        }
        return this.OooO0OO.isAdAvailable();
    }

    public void loadAd(final o0OoOo0 o0oooo0, final o000O00 o000o00) {
        try {
            this.OooO0O0.setAppSid(o0oooo0.getBaseAdConfig().OooO00o.OooO0Oo);
            if (o0oooo0.getBaseAdConfig().OooO00o.OooOO0O == 1) {
                this.OooO0O0.setBidFloor((int) o0oooo0.getBaseAdConfig().OooO);
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
        this.OooO0O0.loadExpressAd(null, new BaiduNativeManager.ExpressAdListener() { // from class: com.ubixnow.network.baidu.BdNativeExpressAd.2
            @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
            public void onLpClosed() {
                BdNativeExpressAd bdNativeExpressAd = BdNativeExpressAd.this;
                bdNativeExpressAd.showLog(bdNativeExpressAd.OooO00o, "onLpClosed");
            }

            @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
            public void onNativeFail(int i, String str, ExpressResponse expressResponse) {
                BdNativeExpressAd bdNativeExpressAd = BdNativeExpressAd.this;
                bdNativeExpressAd.showLog(bdNativeExpressAd.OooO00o, " onNativeFail code:" + i + "  msg:" + str);
                o000O00 o000o002 = o000o00;
                if (o000o002 != null) {
                    o000o002.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, i + "", str).setInfo((Object) o0oooo0));
                }
            }

            @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
            public void onNativeLoad(List<ExpressResponse> list) {
                BdNativeExpressAd bdNativeExpressAd = BdNativeExpressAd.this;
                bdNativeExpressAd.showLog(bdNativeExpressAd.OooO00o, "onNativeLoad");
                if (list == null || list.size() <= 0) {
                    return;
                }
                BdNativeExpressAd.this.OooO0OO = list.get(0);
                BdNativeExpressAd.this.OooO0OO.render();
                try {
                    if (o0oooo0.getBaseAdConfig().OooO00o.OooOO0O == 1) {
                        BdNativeExpressAd.this.OooO0Oo = r5.getIntegerValue(r5.OooO0OO.getECPMLevel());
                        BdNativeExpressAd bdNativeExpressAd2 = BdNativeExpressAd.this;
                        bdNativeExpressAd2.showLog(bdNativeExpressAd2.OooO00o, "price:" + BdNativeExpressAd.this.OooO0Oo);
                        o0oooo0.setBiddingEcpm((int) BdNativeExpressAd.this.OooO0Oo);
                    }
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(BdNativeExpressAd.this);
                o0OoOo0 o0oooo02 = o0oooo0;
                o0oooo02.OooO00o = arrayList;
                o000O00 o000o002 = o000o00;
                if (o000o002 != null) {
                    o000o002.onAdCacheSuccess(o0oooo02);
                }
                BdNativeExpressAd.this.OooO0OO.setAdDislikeListener(new ExpressResponse.ExpressDislikeListener() { // from class: com.ubixnow.network.baidu.BdNativeExpressAd.2.1
                    public void onDislikeItemClick() {
                        BdNativeExpressAd bdNativeExpressAd3 = BdNativeExpressAd.this;
                        bdNativeExpressAd3.showLog(bdNativeExpressAd3.OooO00o, "onDislikeItemClick");
                        BdNativeExpressAd.this.notifyAdDislikeClick();
                    }

                    @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressDislikeListener
                    public void onDislikeWindowClose() {
                        BdNativeExpressAd bdNativeExpressAd3 = BdNativeExpressAd.this;
                        bdNativeExpressAd3.showLog(bdNativeExpressAd3.OooO00o, "onDislikeWindowClose");
                    }

                    @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressDislikeListener
                    public void onDislikeWindowShow() {
                        BdNativeExpressAd bdNativeExpressAd3 = BdNativeExpressAd.this;
                        bdNativeExpressAd3.showLog(bdNativeExpressAd3.OooO00o, "onDislikeWindowShow");
                    }

                    @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressDislikeListener
                    public void onDislikeItemClick(String str) {
                        BdNativeExpressAd bdNativeExpressAd3 = BdNativeExpressAd.this;
                        bdNativeExpressAd3.showLog(bdNativeExpressAd3.OooO00o, "onDislikeItemClick");
                        BdNativeExpressAd.this.notifyAdDislikeClick();
                    }
                });
            }

            @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
            public void onNoAd(int i, String str, ExpressResponse expressResponse) {
                BdNativeExpressAd bdNativeExpressAd = BdNativeExpressAd.this;
                bdNativeExpressAd.showLog(bdNativeExpressAd.OooO00o, " onNoAd code:" + i + "  msg:" + str);
                o000O00 o000o002 = o000o00;
                if (o000o002 != null) {
                    o000o002.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, i + "", str).setInfo((Object) o0oooo0));
                }
            }

            @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
            public void onVideoDownloadFailed() {
                BdNativeExpressAd bdNativeExpressAd = BdNativeExpressAd.this;
                bdNativeExpressAd.showLog(bdNativeExpressAd.OooO00o, "onVideoDownloadFailed");
            }

            @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
            public void onVideoDownloadSuccess() {
                BdNativeExpressAd bdNativeExpressAd = BdNativeExpressAd.this;
                bdNativeExpressAd.showLog(bdNativeExpressAd.OooO00o, "onVideoDownloadSuccess");
            }

            public void onNativeFail(int i, String str) {
                BdNativeExpressAd bdNativeExpressAd = BdNativeExpressAd.this;
                bdNativeExpressAd.showLog(bdNativeExpressAd.OooO00o, " onNativeFail code:" + i + "  msg:" + str);
                o000O00 o000o002 = o000o00;
                if (o000o002 != null) {
                    o000o002.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, i + "", str).setInfo((Object) o0oooo0));
                }
            }

            public void onNoAd(int i, String str) {
                BdNativeExpressAd bdNativeExpressAd = BdNativeExpressAd.this;
                bdNativeExpressAd.showLog(bdNativeExpressAd.OooO00o, " onNoAd code:" + i + "  msg:" + str);
                o000O00 o000o002 = o000o00;
                if (o000o002 != null) {
                    o000o002.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, i + "", str).setInfo((Object) o0oooo0));
                }
            }
        });
    }

    @Override // com.ubixnow.ooooo.o000OO
    public void notifyLoss(o00O00 o00o00) {
    }

    @Override // com.ubixnow.ooooo.o000OO
    public void notifyWin(o00O00 o00o00) {
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public void regist(ViewGroup viewGroup, UMNNativeExtraInfo uMNNativeExtraInfo) {
        this.OooO0OO.setInteractionListener(new ExpressResponse.ExpressInteractionListener() { // from class: com.ubixnow.network.baidu.BdNativeExpressAd.1
            @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressInteractionListener
            public void onAdClick() {
                BdNativeExpressAd bdNativeExpressAd = BdNativeExpressAd.this;
                bdNativeExpressAd.showLog(bdNativeExpressAd.OooO00o, "onAdClicked");
                BdNativeExpressAd.this.notifyAdClicked();
            }

            @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressInteractionListener
            public void onAdExposed() {
                BdNativeExpressAd bdNativeExpressAd = BdNativeExpressAd.this;
                bdNativeExpressAd.showLog(bdNativeExpressAd.OooO00o, "onAdExposed");
                BdNativeExpressAd.this.notifyAdExposure();
            }

            @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressInteractionListener
            public void onAdRenderFail(View view, String str, int i) {
                BdNativeExpressAd bdNativeExpressAd = BdNativeExpressAd.this;
                bdNativeExpressAd.showLog(bdNativeExpressAd.OooO00o, "onAdRenderFail code" + i + " msg:" + str);
            }

            @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressInteractionListener
            public void onAdRenderSuccess(View view, float f, float f2) {
                BdNativeExpressAd bdNativeExpressAd = BdNativeExpressAd.this;
                bdNativeExpressAd.showLog(bdNativeExpressAd.OooO00o, "onAdRenderSuccess");
            }

            @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressInteractionListener
            public void onAdUnionClick() {
                BdNativeExpressAd bdNativeExpressAd = BdNativeExpressAd.this;
                bdNativeExpressAd.showLog(bdNativeExpressAd.OooO00o, "onAdUnionClick");
            }
        });
    }
}
