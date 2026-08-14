package com.ubixnow.network.gdt;

import android.content.Context;
import com.p1274qq.p1275e.comm.managers.GDTAdSdk;
import com.p1274qq.p1275e.comm.managers.setting.GlobalSetting;
import com.p1274qq.p1275e.comm.managers.status.SDKStatus;
import com.ubixnow.ooooo.C23663x;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O0O0;
import com.ubixnow.ooooo.o0O0o;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.ooooo.oO00o00O;
import java.util.HashMap;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes7.dex */
public class GdtInitManager extends o000O0O0 {
    private static GdtInitManager OooO0o0;

    public static synchronized GdtInitManager getInstance() {
        try {
            if (OooO0o0 == null) {
                OooO0o0 = new GdtInitManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return OooO0o0;
    }

    public String getName() {
        return "GDT";
    }

    @Override // com.ubixnow.ooooo.o000O0O0
    public String getVersion() {
        try {
            return SDKStatus.getSDKVersion();
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
            return "";
        }
    }

    @Override // com.ubixnow.ooooo.o000O0O0
    public synchronized void initSDK(Context context, o0000O o0000o) {
        super.initSDK(context, o0000o);
        initSDK(context, o0000o, null);
    }

    private void OooO00o() {
        try {
            GlobalSetting.setEnableCollectAppInstallStatus(C23663x.OooO0oo);
            GlobalSetting.setAgreeReadAndroidId(C23663x.OooO0OO);
            GlobalSetting.setAgreeReadDeviceId(C23663x.OooO0O0);
            HashMap map = new HashMap();
            if (!C23663x.OooO0o0) {
                map.put(o0O0o.o00Oo, Boolean.FALSE);
            }
            if (!C23663x.OooO00o) {
                map.put("cell_id", Boolean.FALSE);
            }
            GlobalSetting.setAgreeReadPrivacyInfo(map);
            HashMap map2 = new HashMap();
            map2.put("hieib", Boolean.FALSE);
            GlobalSetting.setConvOptimizeInfo(map2);
            HashMap map3 = new HashMap();
            if (o0OO000.o000oOoO.OooOOOo) {
                map3.put("sensor_ts", "1");
            } else {
                map3.put("sensor_ts", "0");
            }
            GlobalSetting.setExtraUserData(map3);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ubixnow.ooooo.o000O0O0
    public synchronized void initSDK(Context context, final o0000O o0000o, final o000O o000o) {
        super.initSDK(context, o0000o, o000o);
        try {
            oO00o00O.OooO0O0("-----Gdt----init", "appid: " + o0000o.OooO00o.OooO0Oo);
            if (isNeedInit(o0000o)) {
                trackSdkInitStart(o0000o);
                OooO00o();
                try {
                    GDTAdSdk.class.getDeclaredMethod("initWithoutStart", Context.class, String.class);
                    GDTAdSdk.initWithoutStart(context.getApplicationContext(), o0000o.OooO00o.OooO0Oo);
                    GDTAdSdk.start(new GDTAdSdk.OnStartListener() { // from class: com.ubixnow.network.gdt.GdtInitManager.1
                        @Override // com.qq.e.comm.managers.GDTAdSdk.OnStartListener
                        public void onStartFailed(Exception exc) {
                            GdtInitManager.this.trackingAdsInitFail(o0000o, "500041", exc.getMessage());
                            o000O o000o2 = o000o;
                            if (o000o2 != null) {
                                o000o2.onError(exc);
                            }
                        }

                        @Override // com.qq.e.comm.managers.GDTAdSdk.OnStartListener
                        public void onStartSuccess() {
                            GdtInitManager.this.OooO0O0 = true;
                            GdtInitManager.this.trackingAdsInitSucc(o0000o);
                            if (o000o != null) {
                                GdtInitManager.this.trackRedirectStart(o0000o);
                                o000o.onSuccess();
                            }
                        }
                    });
                } catch (Throwable th) {
                    oO00o00O.OooO00o(th);
                    GDTAdSdk.init(context.getApplicationContext(), o0000o.OooO00o.OooO0Oo);
                    this.OooO0O0 = true;
                    trackingAdsInitSucc(o0000o);
                    if (o000o != null) {
                        trackRedirectStart(o0000o);
                        o000o.onSuccess();
                    }
                }
            } else if (o000o != null) {
                trackRedirectStart();
                o000o.onSuccess();
            }
            if (C23663x.OooOOo0 != this.OooO0OO) {
                OooO00o();
                this.OooO0OO = C23663x.OooOOo0;
            }
        } catch (Throwable th2) {
            trackingAdsInitFail(o0000o, BiddingConst.ADN_ID.OTHER, th2.getMessage());
            th2.printStackTrace();
            if (o000o != null) {
                o000o.onError(th2);
            }
        }
    }
}
