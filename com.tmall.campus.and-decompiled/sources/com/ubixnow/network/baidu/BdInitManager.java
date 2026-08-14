package com.ubixnow.network.baidu;

import android.content.Context;
import com.baidu.mobads.sdk.api.AdSettings;
import com.baidu.mobads.sdk.api.BDAdConfig;
import com.baidu.mobads.sdk.api.MobadsPermissionSettings;
import com.ubixnow.ooooo.C23663x;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O0O0;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.ooooo.oO00o00O;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes7.dex */
public class BdInitManager extends o000O0O0 {
    private static BdInitManager OooO0o0;

    private void OooO00o() {
        try {
            MobadsPermissionSettings.setPermissionOAID(C23663x.OooO0Oo);
            MobadsPermissionSettings.setPermissionReadDeviceID(C23663x.OooO0O0);
            MobadsPermissionSettings.setPermissionAppList(C23663x.OooO0oo);
            MobadsPermissionSettings.setPermissionLocation(C23663x.OooO00o);
            MobadsPermissionSettings.setPermissionStorage(C23663x.OooO0o);
            MobadsPermissionSettings.setLimitPersonalAds(!C23663x.OooO);
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    public static synchronized BdInitManager getInstance() {
        try {
            if (OooO0o0 == null) {
                OooO0o0 = new BdInitManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return OooO0o0;
    }

    public String getName() {
        return "BAIDU";
    }

    @Override // com.ubixnow.ooooo.o000O0O0
    public String getVersion() {
        try {
            return AdSettings.getSDKVersion();
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
            return "";
        }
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
            try {
                if (isNeedInit(o0000o)) {
                    trackSdkInitStart(o0000o);
                    oO00o00O.OooO0O0("-----bd--init", "appid: " + o0000o.OooO00o.OooO0Oo);
                    OooO00o();
                    new BDAdConfig.Builder().setAppsid(o0000o.OooO00o.OooO0Oo).putExtraParam("pk_change_rc", "false").putExtraParam("mi_market_rc", "false").setCloseShake(o0OO000.o000oOoO.OooOOOo ^ true).build(context.getApplicationContext()).init();
                    this.OooO0O0 = true;
                    trackingAdsInitSucc(o0000o);
                }
                if (C23663x.OooOOo0 != this.OooO0OO) {
                    OooO00o();
                    this.OooO0OO = C23663x.OooOOo0;
                }
                if (o000o != null) {
                    o000o.onSuccess();
                    trackRedirectStart();
                }
            } catch (Throwable th) {
                trackingAdsInitFail(o0000o, BiddingConst.ADN_ID.OTHER, th.getMessage());
                oO00o00O.OooO00o(th);
                if (o000o != null) {
                    o000o.onError(th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
