package com.ubixnow.network.jingmei2;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.jd.ad.sdk.bl.initsdk.JADPrivateController;
import com.jd.ad.sdk.bl.initsdk.JADYunSdk;
import com.jd.ad.sdk.bl.initsdk.JADYunSdkConfig;
import com.jd.ad.sdk.dl.baseinfo.JADLocation;
import com.ubixnow.ooooo.C23663x;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O0O0;
import com.ubixnow.ooooo.oO00OOOo;
import com.ubixnow.ooooo.oO00o00O;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes7.dex */
public class Jd2InitManager extends o000O0O0 {
    private static Jd2InitManager OooO0o0;

    public static synchronized Jd2InitManager getInstance() {
        try {
            if (OooO0o0 == null) {
                OooO0o0 = new Jd2InitManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return OooO0o0;
    }

    public static String getName() {
        return "JINGMEI2";
    }

    @Override // com.ubixnow.ooooo.o000O0O0
    public String getVersion() {
        String sDKVersion = JADYunSdk.getSDKVersion();
        if (TextUtils.isEmpty(sDKVersion)) {
            return null;
        }
        return sDKVersion;
    }

    @Override // com.ubixnow.ooooo.o000O0O0
    public synchronized void initSDK(Context context, o0000O o0000o) {
        super.initSDK(context, o0000o);
        initSDK(context, o0000o, null);
    }

    @Override // com.ubixnow.ooooo.o000O0O0
    public synchronized void initSDK(Context context, o0000O o0000o, o000O o000o) {
        try {
            super.initSDK(context, o0000o, o000o);
            if (isNeedInit(o0000o)) {
                trackSdkInitStart(o0000o);
                oO00o00O.OooO0O0("-----jd--init", "appid: " + o0000o.OooO00o.OooO0Oo);
                JADYunSdk.init((Application) context.getApplicationContext(), new JADYunSdkConfig.Builder().setAppId(o0000o.OooO00o.OooO0Oo).setPrivateController(new JADPrivateController() { // from class: com.ubixnow.network.jingmei2.Jd2InitManager.1
                    public String getIP() {
                        return "";
                    }

                    public String getImei() {
                        return !TextUtils.isEmpty(C23663x.OooOO0o) ? C23663x.OooOO0o : "";
                    }

                    public JADLocation getLocation() {
                        try {
                            if (C23663x.OooOO0O != null) {
                                return new JADLocation(C23663x.OooOO0O.getLatitude(), C23663x.OooOO0O.getLongitude(), -1.0d);
                            }
                            return null;
                        } catch (Throwable th) {
                            oO00o00O.OooO00o(th);
                            return null;
                        }
                    }

                    public String getOaid() {
                        if (!TextUtils.isEmpty(C23663x.OooOOOO)) {
                            return C23663x.OooOOOO;
                        }
                        String strOooO0o0 = oO00OOOo.OooO0o0("oaid");
                        return !TextUtils.isEmpty(strOooO0o0) ? strOooO0o0 : "";
                    }

                    public boolean isCanUseIP() {
                        return false;
                    }

                    public boolean isCanUseLocation() {
                        return C23663x.OooO00o;
                    }

                    public boolean isCanUsePhoneState() {
                        return C23663x.OooO0O0;
                    }
                }).build());
                this.OooO0O0 = true;
                trackingAdsInitSucc(o0000o);
            }
            if (o000o != null) {
                o000o.onSuccess();
                trackRedirectStart();
            }
        } catch (Throwable th) {
            try {
                trackingAdsInitFail(o0000o, BiddingConst.ADN_ID.OTHER, th.getMessage());
                oO00o00O.OooO00o(th);
                if (o000o != null) {
                    o000o.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
