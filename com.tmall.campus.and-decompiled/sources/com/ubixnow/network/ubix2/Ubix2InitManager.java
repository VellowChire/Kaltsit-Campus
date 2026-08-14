package com.ubixnow.network.ubix2;

import android.content.Context;
import android.location.Location;
import com.ubix.ssp.open.UBiXAdPrivacyManager;
import com.ubix.ssp.open.UBiXAdSetting;
import com.ubix.ssp.open.UBiXInitManger;
import com.ubixnow.core.api.UMNConfigUserInfo;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.C23663x;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o0000O0O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O0O0;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import java.util.HashMap;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes8.dex */
public class Ubix2InitManager extends o000O0O0 {
    private static Ubix2InitManager OooO0o0;

    public static ErrorInfo getErrorInfo(String str) {
        return new ErrorInfo("500041", "ubix初始化失败 " + str);
    }

    public static synchronized Ubix2InitManager getInstance() {
        try {
            if (OooO0o0 == null) {
                OooO0o0 = new Ubix2InitManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return OooO0o0;
    }

    public static String getName() {
        return "Ubix2";
    }

    @Override // com.ubixnow.ooooo.o000O0O0
    public String getVersion() {
        try {
            return UBiXInitManger.getInstance(BaseUtils.getContext()).getSdkVersion();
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

    @Override // com.ubixnow.ooooo.o000O0O0
    public synchronized void initSDK(Context context, final o0000O o0000o, final o000O o000o) {
        super.initSDK(context, o0000o, o000o);
        BaseUtils.runInMainThread(new Runnable() { // from class: com.ubixnow.network.ubix2.Ubix2InitManager.1
            @Override // java.lang.Runnable
            public void run() {
                UBiXAdSetting uBiXAdSettingBuild;
                String channel = "";
                try {
                    if (Ubix2InitManager.this.isNeedInit(o0000o)) {
                        Ubix2InitManager.this.trackSdkInitStart(o0000o);
                        oO00o00O.OooO0O0("-----Ubix--init", "appid: " + o0000o.OooO00o.OooO0Oo);
                        UBiXAdPrivacyManager.Builder canUseAndroidId = new UBiXAdPrivacyManager.Builder().setCanUseLocation(C23663x.OooO00o).setCanUseWifiState(C23663x.OooO0oO).setCanUseWriteExternal(C23663x.OooO0o).setCanUseMacAddress(C23663x.OooO0o0).setCanUseOaid(C23663x.OooO0Oo).setCanUsePhoneState(C23663x.OooO0O0).setCanGetAppList(C23663x.OooO0oo).setCanUseAndroidId(C23663x.OooO0OO);
                        Location location = C23663x.OooOO0O;
                        double latitude = location != null ? location.getLatitude() : 0.0d;
                        Location location2 = C23663x.OooOO0O;
                        UBiXAdPrivacyManager uBiXAdPrivacyManagerBuild = canUseAndroidId.setLocation(latitude, location2 != null ? location2.getLongitude() : 0.0d).setAppList(C23663x.OooOOOo).setDevImei(C23663x.OooOO0o).setDevOaid(C23663x.OooOOOO).setAndroidId(C23663x.OooOOO).setMacAddress(C23663x.OooOOO0).setPersonalizedState(!C23663x.OooO ? 1 : 0).build();
                        try {
                            UBiXAdSetting.Gender gender = UBiXAdSetting.Gender.Unknown;
                            UMNConfigUserInfo uMNConfigUserInfo = o0000O0O.OooO0o0;
                            UBiXAdSetting.Gender gender2 = (uMNConfigUserInfo == null || uMNConfigUserInfo.getGender() == 0) ? UBiXAdSetting.Gender.Unknown : o0000O0O.OooO0o0.getGender() == 1 ? UBiXAdSetting.Gender.Male : UBiXAdSetting.Gender.Female;
                            HashMap map = new HashMap();
                            map.put("UserAgent", o0000O0O.OooO0o);
                            UBiXAdSetting.Builder privacyManager = new UBiXAdSetting.Builder().setExtra(map).setPrivacyManager(uBiXAdPrivacyManagerBuild);
                            UMNConfigUserInfo uMNConfigUserInfo2 = o0000O0O.OooO0o0;
                            UBiXAdSetting.Builder age = privacyManager.setAge(uMNConfigUserInfo2 == null ? 0 : uMNConfigUserInfo2.getAge());
                            UMNConfigUserInfo uMNConfigUserInfo3 = o0000O0O.OooO0o0;
                            UBiXAdSetting.Builder gender3 = age.setUserId(uMNConfigUserInfo3 == null ? "" : uMNConfigUserInfo3.getUserId()).setGender(gender2);
                            UMNConfigUserInfo uMNConfigUserInfo4 = o0000O0O.OooO0o0;
                            uBiXAdSettingBuild = gender3.setPublisherId(uMNConfigUserInfo4 == null ? "" : uMNConfigUserInfo4.getChannel()).build();
                        } catch (Throwable th) {
                            oO00o00O.OooO00o(th);
                            UBiXAdSetting.Builder privacyManager2 = new UBiXAdSetting.Builder().setPrivacyManager(uBiXAdPrivacyManagerBuild);
                            UMNConfigUserInfo uMNConfigUserInfo5 = o0000O0O.OooO0o0;
                            UBiXAdSetting.Builder age2 = privacyManager2.setAge(uMNConfigUserInfo5 == null ? 0 : uMNConfigUserInfo5.getAge());
                            UMNConfigUserInfo uMNConfigUserInfo6 = o0000O0O.OooO0o0;
                            UBiXAdSetting.Builder userId = age2.setUserId(uMNConfigUserInfo6 == null ? "" : uMNConfigUserInfo6.getUserId());
                            UMNConfigUserInfo uMNConfigUserInfo7 = o0000O0O.OooO0o0;
                            if (uMNConfigUserInfo7 != null) {
                                channel = uMNConfigUserInfo7.getChannel();
                            }
                            uBiXAdSettingBuild = userId.setPublisherId(channel).build();
                        }
                        UBiXInitManger.getInstance(BaseUtils.getContext()).setDebugLog(false);
                        UBiXInitManger.getInstance(BaseUtils.getContext()).launchSDK(o0000o.OooO00o.OooO0Oo, uBiXAdSettingBuild);
                        Ubix2InitManager.this.trackingAdsInitSucc(o0000o);
                        Ubix2InitManager.this.OooO0O0 = true;
                    }
                    o000o.onSuccess();
                    Ubix2InitManager.this.trackRedirectStart();
                } catch (Throwable th2) {
                    Ubix2InitManager.this.trackingAdsInitFail(o0000o, BiddingConst.ADN_ID.OTHER, th2.getMessage());
                    th2.printStackTrace();
                    o000O o000o2 = o000o;
                    if (o000o2 != null) {
                        o000o2.onError(th2);
                    }
                }
            }
        });
    }
}
