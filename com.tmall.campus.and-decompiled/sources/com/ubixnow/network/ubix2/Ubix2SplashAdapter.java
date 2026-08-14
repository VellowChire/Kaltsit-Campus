package com.ubixnow.network.ubix2;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.UBiXAdLossInfo;
import com.ubix.ssp.open.manager.UBiXAdManager;
import com.ubix.ssp.open.splash.UBiXSplashAdListener;
import com.ubix.ssp.open.splash.UBiXSplashManager;
import com.ubixnow.adtype.splash.custom.UMNCustomSplashAdapter;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o000000O;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.o00O00o0;
import com.ubixnow.ooooo.o0O0o;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.ooooo.o0OOOO00;
import com.ubixnow.ooooo.o0oO0O0o;
import com.ubixnow.ooooo.o0oO0Ooo;
import com.ubixnow.ooooo.o0oOOo;
import com.ubixnow.ooooo.oO00O0o0;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes8.dex */
public class Ubix2SplashAdapter extends UMNCustomSplashAdapter {
    private final String OooO00o = this.customTag + getClass().getSimpleName();
    private Context OooO0O0;
    private UBiXSplashManager OooO0OO;

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAd() {
        OooO00o();
        OooO0O0();
        this.OooO0OO.loadAd();
    }

    @Override // com.ubixnow.ooooo.o00O000, com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        UBiXSplashManager uBiXSplashManager = this.OooO0OO;
        if (uBiXSplashManager != null) {
            uBiXSplashManager.destroy();
        }
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void getServerBiddingToken(Context context, final o0000O o0000o, Object... objArr) {
        this.OooO0O0 = context;
        createSplashInfo(o0000o);
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(o0000o.OooO00o.OooO0o0)) {
            Ubix2InitManager.getInstance().initSDK(context.getApplicationContext(), o0000o, new o000O() { // from class: com.ubixnow.network.ubix2.Ubix2SplashAdapter.2
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = Ubix2SplashAdapter.this.loadListener;
                    if (o000o00 != null) {
                        StringBuilder sb = new StringBuilder();
                        Ubix2InitManager.getInstance();
                        sb.append(Ubix2InitManager.getName());
                        sb.append(oO00o00.ubix_initError_msg);
                        sb.append(th.getMessage());
                        o000o00.getTokenFail(new ErrorInfo("500041", sb.toString()));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    Ubix2SplashAdapter.this.OooO00o();
                    String biddingToken = Ubix2SplashAdapter.this.OooO0OO.getBiddingToken();
                    if (Ubix2SplashAdapter.this.loadListener != null) {
                        if (TextUtils.isEmpty(biddingToken)) {
                            Ubix2SplashAdapter.this.loadListener.getTokenFail(new ErrorInfo(o0O0o.o00oOOo, o0O0o.o00O0o0));
                            return;
                        }
                        o0000o.OooOOOo = biddingToken;
                        Ubix2SplashAdapter ubix2SplashAdapter = Ubix2SplashAdapter.this;
                        ubix2SplashAdapter.loadListener.getTokenSucc(ubix2SplashAdapter.splashInfo);
                    }
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.getTokenFail(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, Ubix2InitManager.getName() + oO00o00.ubix_appIdorPlaceIdNull_msg).setInfo((Object) this.splashInfo));
        }
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public boolean isValid() {
        try {
            if (this.OooO0OO == null) {
                oO00o00O.OooO0OO(this.OooO00o, "isValid false");
                return false;
            }
            if (oO00o00O.OooO00o) {
                oO00o00O.OooO0OO(this.OooO00o, "isValid " + this.OooO0OO.isValid());
            }
            return this.OooO0OO.isValid();
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
            return true;
        }
    }

    @Override // com.ubixnow.ooooo.o00O000
    public void loadSplashAd(Context context, final o0000O o0000o) {
        this.OooO0O0 = context.getApplicationContext();
        createSplashInfo(o0000o);
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(o0000o.OooO00o.OooO0o0)) {
            Ubix2InitManager.getInstance().initSDK(context.getApplicationContext(), o0000o, new o000O() { // from class: com.ubixnow.network.ubix2.Ubix2SplashAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = Ubix2SplashAdapter.this.loadListener;
                    if (o000o00 != null) {
                        StringBuilder sb = new StringBuilder();
                        Ubix2InitManager.getInstance();
                        sb.append(Ubix2InitManager.getName());
                        sb.append(oO00o00.ubix_initError_msg);
                        sb.append(th.getMessage());
                        o000o00.onNoAdError(new ErrorInfo("500041", sb.toString()).setInfo((Object) Ubix2SplashAdapter.this.splashInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    if (TextUtils.isEmpty(o0000o.OooOOo0)) {
                        Ubix2SplashAdapter.this.loadAd();
                    } else {
                        Ubix2SplashAdapter.this.OooO00o(o0000o.OooOOo0);
                    }
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            StringBuilder sb = new StringBuilder();
            Ubix2InitManager.getInstance();
            sb.append(Ubix2InitManager.getName());
            sb.append(oO00o00.ubix_appIdorPlaceIdNull_msg);
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, sb.toString()).setInfo((Object) this.splashInfo));
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyLoss(o00O00 o00o00) {
        try {
            if (this.OooO0OO != null) {
                UBiXAdLossInfo failInfo = Ubix2BiddingUtils.getFailInfo(o00o00);
                this.OooO0OO.lossNotice(failInfo);
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(this.OooO00o, "竞价回传_notifyLoss:" + failInfo.getInfo().toString());
                }
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyWin(o00O00 o00o00) {
        try {
            UBiXSplashManager uBiXSplashManager = this.OooO0OO;
            if (uBiXSplashManager != null) {
                uBiXSplashManager.winNotice(Ubix2BiddingUtils.getSecondPrice(o00o00));
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(this.OooO00o, "竞价回传_notifyWin:" + Ubix2BiddingUtils.getSecondPrice(o00o00));
                }
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o00O000
    public void show(ViewGroup viewGroup) {
        UBiXSplashManager uBiXSplashManager;
        showLog(this.OooO00o, "----show");
        if (viewGroup == null || (uBiXSplashManager = this.OooO0OO) == null) {
            return;
        }
        uBiXSplashManager.showAd(viewGroup);
    }

    private void OooO0O0() {
        try {
            if (this.OooO0OO != null) {
                HashMap<String, String> map = new HashMap<>();
                map.put("sensor_disabled", o0OO000.o000oOoO.OooOOOo ? "0" : "1");
                this.OooO0OO.setExtraInfo(map);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO00o() {
        if (this.OooO0OO != null) {
            return;
        }
        showLog(this.OooO00o, "---loadAd " + this.adsSlotid);
        UBiXSplashManager uBiXSplashManagerCreateSpreadAd = UBiXAdManager.createSpreadAd();
        this.OooO0OO = uBiXSplashManagerCreateSpreadAd;
        uBiXSplashManagerCreateSpreadAd.loadSplashAd(this.OooO0O0, this.adsSlotid, new UBiXSplashAdListener() { // from class: com.ubixnow.network.ubix2.Ubix2SplashAdapter.3
            @Override // com.ubix.ssp.open.splash.UBiXSplashAdListener
            public void onAdClicked() {
                Ubix2SplashAdapter ubix2SplashAdapter = Ubix2SplashAdapter.this;
                ubix2SplashAdapter.showLog(ubix2SplashAdapter.OooO00o, "onAdClicked");
                if (Ubix2SplashAdapter.this.eventListener != null) {
                    Ubix2SplashAdapter.this.eventListener.onAdClick(Ubix2SplashAdapter.this.splashInfo);
                }
            }

            @Override // com.ubix.ssp.open.splash.UBiXSplashAdListener
            public void onAdClosed() {
                Ubix2SplashAdapter ubix2SplashAdapter = Ubix2SplashAdapter.this;
                ubix2SplashAdapter.showLog(ubix2SplashAdapter.OooO00o, "onAdClosed");
                if (Ubix2SplashAdapter.this.eventListener != null) {
                    Ubix2SplashAdapter ubix2SplashAdapter2 = Ubix2SplashAdapter.this;
                    ubix2SplashAdapter2.splashInfo.OooO00o = false;
                    ubix2SplashAdapter2.eventListener.onAdDismiss(Ubix2SplashAdapter.this.splashInfo);
                }
            }

            @Override // com.ubix.ssp.open.splash.UBiXSplashAdListener
            public void onAdExposeFailed(AdError adError) {
                Ubix2SplashAdapter ubix2SplashAdapter = Ubix2SplashAdapter.this;
                ubix2SplashAdapter.showLog(ubix2SplashAdapter.OooO00o, "onError: code:" + adError.getErrorCode() + " ,msg:" + adError.getErrorMessage());
                if (Ubix2SplashAdapter.this.eventListener != null) {
                    Ubix2SplashAdapter.this.eventListener.onShowError(new ErrorInfo(oO00o00.ubix_show_error, oO00o00.ubix_show_error_msg, BiddingConst.ADN_ID.OTHER, "").setInfo((Object) Ubix2SplashAdapter.this.splashInfo));
                }
            }

            @Override // com.ubix.ssp.open.splash.UBiXSplashAdListener
            public void onAdExposed() {
                Ubix2SplashAdapter ubix2SplashAdapter = Ubix2SplashAdapter.this;
                ubix2SplashAdapter.showLog(ubix2SplashAdapter.OooO00o, "onAdExposed");
                if (Ubix2SplashAdapter.this.eventListener != null) {
                    Ubix2SplashAdapter ubix2SplashAdapter2 = Ubix2SplashAdapter.this;
                    ubix2SplashAdapter2.splashInfo.OooO00o = false;
                    ubix2SplashAdapter2.eventListener.onAdShow(Ubix2SplashAdapter.this.splashInfo);
                }
            }

            @Override // com.ubix.ssp.open.splash.UBiXSplashAdListener
            public void onAdLoadFailed(AdError adError) {
                Ubix2SplashAdapter ubix2SplashAdapter = Ubix2SplashAdapter.this;
                ubix2SplashAdapter.showLog(ubix2SplashAdapter.OooO00o, "onAdLoadFailed: code" + adError.getErrorCode() + " msg:" + adError.getErrorMessage());
                o000O00 o000o00 = Ubix2SplashAdapter.this.loadListener;
                if (o000o00 != null) {
                    o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, adError.getErrorCode() + "", adError.getErrorMessage()).setInfo((Object) Ubix2SplashAdapter.this.splashInfo));
                }
            }

            @Override // com.ubix.ssp.open.splash.UBiXSplashAdListener
            public void onAdLoadSucceed() {
                int i;
                try {
                    Ubix2SplashAdapter ubix2SplashAdapter = Ubix2SplashAdapter.this;
                    ubix2SplashAdapter.showLog(ubix2SplashAdapter.OooO00o, "----onAdLoadSucceed");
                    Ubix2SplashAdapter ubix2SplashAdapter2 = Ubix2SplashAdapter.this;
                    if (ubix2SplashAdapter2.loadListener != null) {
                        boolean z = true;
                        if (ubix2SplashAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                            ubix2SplashAdapter2.showLog(ubix2SplashAdapter2.OooO00o, "price:" + Ubix2SplashAdapter.this.OooO0OO.getPrice());
                            Ubix2SplashAdapter ubix2SplashAdapter3 = Ubix2SplashAdapter.this;
                            o0000O o0000o = ubix2SplashAdapter3.mBaseAdConfig;
                            if (o0000o.OooO00o.OooOOo0 == 2) {
                                ubix2SplashAdapter3.splashInfo.setBiddingEcpm((int) o0000o.OooOOo);
                            } else {
                                ubix2SplashAdapter3.splashInfo.setBiddingEcpm((int) ubix2SplashAdapter3.OooO0OO.getPrice());
                            }
                        }
                        if (Ubix2SplashAdapter.this.OooO0OO.getParamsReview() != null) {
                            Ubix2SplashAdapter ubix2SplashAdapter4 = Ubix2SplashAdapter.this;
                            ubix2SplashAdapter4.splashInfo.feedbackImgUrl = ubix2SplashAdapter4.OooO0OO.getParamsReview().getUrl();
                        }
                        Ubix2SplashAdapter ubix2SplashAdapter5 = Ubix2SplashAdapter.this;
                        ubix2SplashAdapter5.splashInfo.devMaterialInfo = UbixUtils.getMaterialInfo(ubix2SplashAdapter5.OooO0OO);
                        Ubix2SplashAdapter.this.splashInfo.feedbackMaterialBean = new o00O00o0();
                        Ubix2SplashAdapter ubix2SplashAdapter6 = Ubix2SplashAdapter.this;
                        if (ubix2SplashAdapter6.mBaseAdConfig.OooO00o.OooOOo0 != 2 && ((i = o0oO0Ooo.OooO0O0) == 3 || i == 2)) {
                            if (!ubix2SplashAdapter6.splashInfo.getBaseAdConfig().OooOO0o.contains("5") && !Ubix2SplashAdapter.this.splashInfo.getBaseAdConfig().OooOOO0.contains("1")) {
                                Ubix2SplashAdapter ubix2SplashAdapter7 = Ubix2SplashAdapter.this;
                                String str = ubix2SplashAdapter7.OooO00o;
                                StringBuilder sb = new StringBuilder();
                                sb.append("----getParamsReview：");
                                if (Ubix2SplashAdapter.this.OooO0OO.getParamsReview() != null) {
                                    z = false;
                                }
                                sb.append(z);
                                ubix2SplashAdapter7.showLog(str, sb.toString());
                                if (Ubix2SplashAdapter.this.OooO0OO.getParamsReview() == null) {
                                    Ubix2SplashAdapter ubix2SplashAdapter8 = Ubix2SplashAdapter.this;
                                    ubix2SplashAdapter8.showLog(ubix2SplashAdapter8.OooO00o, "----getParamsReview：checkMaterialStatus =3");
                                    Ubix2SplashAdapter ubix2SplashAdapter9 = Ubix2SplashAdapter.this;
                                    o000000O<UMNCustomSplashAdapter> o000000o = ubix2SplashAdapter9.splashInfo;
                                    o000000o.checkMaterialStatus = 3;
                                    ubix2SplashAdapter9.loadListener.onAdCacheSuccess(o000000o);
                                    return;
                                }
                                int i2 = Ubix2SplashAdapter.this.splashInfo.getBaseAdConfig().OooOOOO != null ? Ubix2SplashAdapter.this.splashInfo.getBaseAdConfig().OooOOOO.Oooo00O : 0;
                                String url = Ubix2SplashAdapter.this.OooO0OO.getParamsReview().getUrl();
                                Ubix2SplashAdapter ubix2SplashAdapter10 = Ubix2SplashAdapter.this;
                                ubix2SplashAdapter10.showLog(ubix2SplashAdapter10.OooO00o, "----checkMaterial " + i2);
                                if (TextUtils.isEmpty(url)) {
                                    Ubix2SplashAdapter ubix2SplashAdapter11 = Ubix2SplashAdapter.this;
                                    ubix2SplashAdapter11.splashInfo.checkMaterialStatus = 7;
                                    ubix2SplashAdapter11.showLog(ubix2SplashAdapter11.OooO00o, "----imgUrl null");
                                    Ubix2SplashAdapter ubix2SplashAdapter12 = Ubix2SplashAdapter.this;
                                    ubix2SplashAdapter12.loadListener.onAdCacheSuccess(ubix2SplashAdapter12.splashInfo);
                                    return;
                                }
                                String strOooO00o = oO00O0o0.OooO00o(url);
                                Ubix2SplashAdapter ubix2SplashAdapter13 = Ubix2SplashAdapter.this;
                                ubix2SplashAdapter13.showLog(ubix2SplashAdapter13.OooO00o, i2 + " ----imgUrl " + url + " md5: " + strOooO00o);
                                if (!Ubix2SplashAdapter.this.OooO0OO.getParamsReview().isVideo()) {
                                    Ubix2SplashAdapter ubix2SplashAdapter14 = Ubix2SplashAdapter.this;
                                    ubix2SplashAdapter14.OooO00o(ubix2SplashAdapter14.OooO0OO.getParamsReview().getUrl(), strOooO00o);
                                    return;
                                } else {
                                    if (i2 != 2) {
                                        Ubix2SplashAdapter.this.splashInfo.checkMaterialStatus = 2;
                                    }
                                    Ubix2SplashAdapter ubix2SplashAdapter15 = Ubix2SplashAdapter.this;
                                    ubix2SplashAdapter15.loadListener.onAdCacheSuccess(ubix2SplashAdapter15.splashInfo);
                                    return;
                                }
                            }
                            Ubix2SplashAdapter ubix2SplashAdapter16 = Ubix2SplashAdapter.this;
                            ubix2SplashAdapter16.showLog(ubix2SplashAdapter16.OooO00o, "----在白名单广告源/广告形式免审 广告源名单：" + Ubix2SplashAdapter.this.splashInfo.getBaseAdConfig().OooOO0o + "  广告形式白名单：" + Ubix2SplashAdapter.this.splashInfo.getBaseAdConfig().OooOOO0);
                            Ubix2SplashAdapter ubix2SplashAdapter17 = Ubix2SplashAdapter.this;
                            ubix2SplashAdapter17.loadListener.onAdCacheSuccess(ubix2SplashAdapter17.splashInfo);
                            return;
                        }
                        ubix2SplashAdapter6.loadListener.onAdCacheSuccess(ubix2SplashAdapter6.splashInfo);
                    }
                } catch (Exception e) {
                    Ubix2SplashAdapter ubix2SplashAdapter18 = Ubix2SplashAdapter.this;
                    o000000O<UMNCustomSplashAdapter> o000000o2 = ubix2SplashAdapter18.splashInfo;
                    o000000o2.checkMaterialStatus = 6;
                    ubix2SplashAdapter18.loadListener.onAdCacheSuccess(o000000o2);
                    oO00o00O.OooO00o(e);
                }
            }

            @Override // com.ubix.ssp.open.splash.UBiXSplashAdListener
            public void onAdSkipped() {
                Ubix2SplashAdapter ubix2SplashAdapter = Ubix2SplashAdapter.this;
                ubix2SplashAdapter.showLog(ubix2SplashAdapter.OooO00o, "onAdSkipped");
                if (Ubix2SplashAdapter.this.eventListener != null) {
                    Ubix2SplashAdapter ubix2SplashAdapter2 = Ubix2SplashAdapter.this;
                    ubix2SplashAdapter2.splashInfo.OooO00o = true;
                    ubix2SplashAdapter2.eventListener.onAdDismiss(Ubix2SplashAdapter.this.splashInfo);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO0O0(String str, String str2) {
        try {
            HashMap map = new HashMap();
            o0OOOO00 o0oooo00 = this.splashInfo.getBaseAdConfig().OooO00o;
            map.put("ad_type", "1");
            if (o0oooo00.OooOO0O == 1) {
                map.put(o0O0o.o000Ooo0, this.splashInfo.getBiddingEcpm() + "");
                oO00o00O.OooO0O0(this.OooO00o, "-----getBiddingEcpm " + this.splashInfo.getBiddingEcpm());
            } else {
                map.put(o0O0o.o000Ooo0, o0oooo00.OooO + "");
                oO00o00O.OooO0O0(this.OooO00o, "-----mubixBidPrice " + o0oooo00.OooO);
            }
            map.put("bid_type", o0oooo00.OooOO0O + "");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("img_url", str2);
            jSONObject.put("img_id", str != null ? str : "");
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            map.put(o0O0o.o000o0O0, jSONArray.toString());
            showLog("-----jd material ", "  md5值：" + str + " url: " + str2);
            o0oOOo.OooO00o(o0O0o.o000O0oo, map, this.splashInfo.getBaseAdConfig());
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO00o(String str) {
        UBiXSplashManager uBiXSplashManager = this.OooO0OO;
        if (uBiXSplashManager != null) {
            uBiXSplashManager.loadBiddingAd(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO00o(final String str, final String str2) {
        this.splashInfo.checkMaterialStatus = 0;
        final int i = o0oO0Ooo.OooO0O0;
        o0oO0O0o.OooO00o(1, str, "", "", str2, new o0oO0O0o.OooO0O0() { // from class: com.ubixnow.network.ubix2.Ubix2SplashAdapter.4
            @Override // com.ubixnow.ooooo.o0oO0O0o.OooO0O0
            public void onFail(int i2, String str3) {
                Ubix2SplashAdapter ubix2SplashAdapter = Ubix2SplashAdapter.this;
                o000O00 o000o00 = ubix2SplashAdapter.loadListener;
                if (o000o00 != null) {
                    if (i == 2) {
                        ubix2SplashAdapter.splashInfo.checkMaterialStatus = 3;
                    }
                    o000o00.onAdCacheSuccess(ubix2SplashAdapter.splashInfo);
                    Ubix2SplashAdapter.this.OooO0O0(str2, str);
                }
            }

            @Override // com.ubixnow.ooooo.o0oO0O0o.OooO0O0
            public void onResponse(int i2) {
                int i3 = i;
                if (i3 == 2 && i2 != 1) {
                    Ubix2SplashAdapter.this.splashInfo.checkMaterialStatus = 4;
                } else if (i3 == 3 && i2 == 2) {
                    Ubix2SplashAdapter.this.splashInfo.checkMaterialStatus = 4;
                }
                oO00o00O.OooO0O0(Ubix2SplashAdapter.this.OooO00o, "---Response--审核code： " + i2 + " auditType:" + i);
                Ubix2SplashAdapter.this.OooO0O0(str2, str);
                Ubix2SplashAdapter ubix2SplashAdapter = Ubix2SplashAdapter.this;
                ubix2SplashAdapter.loadListener.onAdCacheSuccess(ubix2SplashAdapter.splashInfo);
            }
        });
    }
}
