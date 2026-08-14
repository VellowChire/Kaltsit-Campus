package com.ubixnow.network.jingmei2;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.jd.ad.sdk.dl.model.JADSlot;
import com.jd.ad.sdk.feed.JADFeed;
import com.jd.ad.sdk.feed.JADFeedListener;
import com.ubixnow.adtype.nativead.api.UMNNativeParams;
import com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o0OO000o;
import com.ubixnow.ooooo.o0OoOo0;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class Jd2NativeExpressAd extends UMNCustomNativeAd {
    private final String OooO00o;
    private int OooO0O0;
    private int OooO0OO;
    public JADSlot OooO0Oo;
    public JADFeed OooO0o;
    public View OooO0o0;

    public Jd2NativeExpressAd(Context context, UMNNativeParams uMNNativeParams, String str, o0OoOo0 o0oooo0) {
        String str2 = "-----" + Jd2NativeExpressAd.class.getSimpleName();
        this.OooO00o = str2;
        int i = uMNNativeParams.width;
        if (i > 0) {
            this.OooO0O0 = o0OO000o.OooO00o(i);
        }
        int i2 = uMNNativeParams.height;
        if (i2 > 0) {
            this.OooO0OO = o0OO000o.OooO00o(i2);
        }
        if (this.OooO0O0 <= 0) {
            this.OooO0O0 = 640;
            this.OooO0OO = 360;
        }
        if (o0oooo0 != null) {
            try {
                if (o0oooo0.getBaseAdConfig() != null && o0oooo0.getBaseAdConfig().OooOOOO != null) {
                    String str3 = o0oooo0.getBaseAdConfig().OooOOOO.Oooo0o0;
                    if (!TextUtils.isEmpty(str3) && str3.split("_").length > 1) {
                        int i3 = Integer.parseInt(str3.split("_")[0]);
                        int i4 = Integer.parseInt(str3.split("_")[1]);
                        this.OooO0OO = (this.OooO0O0 * i4) / i3;
                        showLog(str2, "----wServer " + i3 + " hServer: " + i4 + " height " + this.OooO0OO + " width:" + this.OooO0O0);
                    }
                }
            } catch (Exception e) {
                oO00o00O.OooO00o(e);
            }
        }
        showLog(this.OooO00o, " height " + this.OooO0OO + " width:" + this.OooO0O0);
        this.OooO0Oo = new JADSlot.Builder().setSlotID(str).setSize((float) this.OooO0O0, (float) this.OooO0OO).setCloseButtonHidden(false).build();
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000OO
    public void destroy() {
        super.destroy();
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public View getAdMediaView(Object... objArr) {
        try {
            return this.OooO0o0;
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
            return null;
        }
    }

    public void loadAd(Context context, final o0OoOo0 o0oooo0, o000O00 o000o00) {
        JADFeed jADFeed = new JADFeed(BaseUtils.getContext(), this.OooO0Oo);
        this.OooO0o = jADFeed;
        this.loadListener = o000o00;
        jADFeed.loadAd(new JADFeedListener() { // from class: com.ubixnow.network.jingmei2.Jd2NativeExpressAd.1
            public void onClick() {
                Jd2NativeExpressAd jd2NativeExpressAd = Jd2NativeExpressAd.this;
                jd2NativeExpressAd.showLog(jd2NativeExpressAd.OooO00o, "onAdClicked");
                Jd2NativeExpressAd.this.notifyAdClicked();
            }

            public void onClose() {
                Jd2NativeExpressAd jd2NativeExpressAd = Jd2NativeExpressAd.this;
                jd2NativeExpressAd.showLog(jd2NativeExpressAd.OooO00o, "onAdDismissed");
                Jd2NativeExpressAd.this.notifyAdDislikeClick();
            }

            public void onExposure() {
                Jd2NativeExpressAd jd2NativeExpressAd = Jd2NativeExpressAd.this;
                jd2NativeExpressAd.showLog(jd2NativeExpressAd.OooO00o, "onAdExposure");
                Jd2NativeExpressAd.this.notifyAdExposure();
            }

            public void onLoadFailure(int i, String str) {
                Jd2NativeExpressAd jd2NativeExpressAd = Jd2NativeExpressAd.this;
                jd2NativeExpressAd.showLog(jd2NativeExpressAd.OooO00o, Jd2NativeExpressAd.this.OooO0Oo.getSlotID() + " onError " + str);
                if (Jd2NativeExpressAd.this.loadListener != null) {
                    Jd2NativeExpressAd.this.loadListener.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, i + "", str).setInfo((Object) o0oooo0));
                }
            }

            public void onLoadSuccess() {
                Jd2NativeExpressAd jd2NativeExpressAd = Jd2NativeExpressAd.this;
                jd2NativeExpressAd.showLog(jd2NativeExpressAd.OooO00o, "onLoadSuccess");
                try {
                    if (o0oooo0.getBaseAdConfig().OooO00o.OooOO0O == 1) {
                        Jd2NativeExpressAd jd2NativeExpressAd2 = Jd2NativeExpressAd.this;
                        jd2NativeExpressAd2.showLog(jd2NativeExpressAd2.OooO00o, "price:" + Jd2NativeExpressAd.this.OooO0o.getExtra().getPrice());
                        o0oooo0.setBiddingEcpm(Jd2NativeExpressAd.this.OooO0o.getExtra().getPrice());
                    }
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
                Jd2NativeExpressAd.this.onAdDataLoaded(o0oooo0);
            }

            public void onRenderFailure(int i, String str) {
                Jd2NativeExpressAd jd2NativeExpressAd = Jd2NativeExpressAd.this;
                jd2NativeExpressAd.showLog(jd2NativeExpressAd.OooO00o, "onAdRenderFail code:" + i + " ,msg:" + str);
                Jd2NativeExpressAd jd2NativeExpressAd2 = Jd2NativeExpressAd.this;
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                sb.append("");
                jd2NativeExpressAd2.onADRenderFail(sb.toString(), str, o0oooo0);
            }

            public void onRenderSuccess(View view) {
                try {
                    Jd2NativeExpressAd jd2NativeExpressAd = Jd2NativeExpressAd.this;
                    jd2NativeExpressAd.OooO0o0 = view;
                    jd2NativeExpressAd.showLog(jd2NativeExpressAd.OooO00o, "onAdRenderSuccess");
                    if (o0oooo0.getBaseAdConfig().OooO00o.OooOO0O == 1) {
                        Jd2NativeExpressAd jd2NativeExpressAd2 = Jd2NativeExpressAd.this;
                        jd2NativeExpressAd2.showLog(jd2NativeExpressAd2.OooO00o, "price:" + Jd2NativeExpressAd.this.OooO0o.getExtra().getPrice());
                        o0oooo0.setBiddingEcpm(Jd2NativeExpressAd.this.OooO0o.getExtra().getPrice());
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Jd2NativeExpressAd.this);
                    o0oooo0.OooO00o = arrayList;
                    if (Jd2NativeExpressAd.this.loadListener != null) {
                        Jd2NativeExpressAd.this.loadListener.onAdCacheSuccess(o0oooo0);
                    }
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
            }
        });
    }
}
