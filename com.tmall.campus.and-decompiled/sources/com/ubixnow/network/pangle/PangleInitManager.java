package com.ubixnow.network.pangle;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.LocationProvider;
import com.bytedance.sdk.openadsdk.TTAdConfig;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.bytedance.sdk.openadsdk.mediation.init.MediationPrivacyConfig;
import com.ubixnow.core.api.UMNAdManager;
import com.ubixnow.ooooo.C23663x;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o0000O0O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O0O0;
import com.ubixnow.ooooo.oO00OOOo;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes8.dex */
public class PangleInitManager extends o000O0O0 {
    private static Map<o000O, o0000O> OooO0o = new HashMap();
    private static PangleInitManager OooO0o0;

    public static synchronized PangleInitManager getInstance() {
        try {
            if (OooO0o0 == null) {
                OooO0o0 = new PangleInitManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return OooO0o0;
    }

    public String getName() {
        return "PANGLE";
    }

    @Override // com.ubixnow.ooooo.o000O0O0
    public String getVersion() {
        try {
            return TTAdSdk.getAdManager().getSDKVersion();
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

    public synchronized void onError(Throwable th) {
        try {
            Iterator<Map.Entry<o000O, o0000O>> it = OooO0o.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<o000O, o0000O> next = it.next();
                oO00o00O.OooO0O0("---PangleInitManager:", "pangle init fail");
                next.getKey().onError(th);
                it.remove();
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public synchronized void onSuccess(boolean z, o0000O o0000o) {
        try {
            try {
                Iterator<Map.Entry<o000O, o0000O>> it = OooO0o.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<o000O, o0000O> next = it.next();
                    oO00o00O.OooO0O0("---PangleInitManager:", "pangle init succ");
                    if (z) {
                        trackingAdsInitSucc(next.getValue());
                    }
                    trackRedirectStart(next.getValue());
                    next.getKey().onSuccess();
                    it.remove();
                }
            } catch (Exception e) {
                oO00o00O.OooO00o(e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.ubixnow.ooooo.o000O0O0
    public synchronized void initSDK(Context context, final o0000O o0000o, o000O o000o) {
        try {
            super.initSDK(context, o0000o, o000o);
            OooO0o.put(o000o, o0000o);
            oO00o00O.OooO0O0("-----pangle----init", "appid: " + o0000o.OooO00o.OooO0Oo);
            TTAdConfig tTAdConfigBuild = new TTAdConfig.Builder().appId(o0000o.OooO00o.OooO0Oo).directDownloadNetworkType(4).supportMultiProcess(false).data(!C23663x.OooO ? "[{\"name\" :\"personal_ads_type\",\"value\":\"0\"}]" : "[{\"name\" :\"personal_ads_type\",\"value\":\"1\"}]").useMediation(false).debug(UMNAdManager.getInstance().getConfig().isDebug).customController(new TTCustomController() { // from class: com.ubixnow.network.pangle.PangleInitManager.1
                @Override // com.bytedance.sdk.openadsdk.TTCustomController
                public boolean alist() {
                    return C23663x.OooO0oo;
                }

                @Override // com.bytedance.sdk.openadsdk.TTCustomController
                public String getAndroidId() {
                    return !TextUtils.isEmpty(C23663x.OooOOO) ? C23663x.OooOOO : super.getAndroidId();
                }

                @Override // com.bytedance.sdk.openadsdk.TTCustomController
                public String getDevImei() {
                    return !TextUtils.isEmpty(C23663x.OooOO0o) ? C23663x.OooOO0o : super.getDevImei();
                }

                @Override // com.bytedance.sdk.openadsdk.TTCustomController
                public String getDevOaid() {
                    if (!TextUtils.isEmpty(C23663x.OooOOOO)) {
                        return C23663x.OooOOOO;
                    }
                    String strOooO0o0 = oO00OOOo.OooO0o0("oaid");
                    return !TextUtils.isEmpty(strOooO0o0) ? strOooO0o0 : super.getDevOaid();
                }

                @Override // com.bytedance.sdk.openadsdk.TTCustomController
                public String getMacAddress() {
                    return !TextUtils.isEmpty(C23663x.OooOOO0) ? C23663x.OooOOO0 : super.getMacAddress();
                }

                @Override // com.bytedance.sdk.openadsdk.TTCustomController
                public LocationProvider getTTLocation() {
                    try {
                        if (C23663x.OooOO0O != null) {
                            return new LocationProvider() { // from class: com.ubixnow.network.pangle.PangleInitManager.1.2
                                @Override // com.bytedance.sdk.openadsdk.LocationProvider
                                public double getLatitude() {
                                    return C23663x.OooOO0O.getLatitude();
                                }

                                @Override // com.bytedance.sdk.openadsdk.LocationProvider
                                public double getLongitude() {
                                    return C23663x.OooOO0O.getLongitude();
                                }
                            };
                        }
                    } catch (Throwable th) {
                        oO00o00O.OooO00o(th);
                    }
                    return super.getTTLocation();
                }

                @Override // com.bytedance.sdk.openadsdk.TTCustomController
                public boolean isCanUseAndroidId() {
                    return C23663x.OooO0OO;
                }

                @Override // com.bytedance.sdk.openadsdk.TTCustomController
                public boolean isCanUseLocation() {
                    return C23663x.OooO00o;
                }

                @Override // com.bytedance.sdk.openadsdk.TTCustomController
                public boolean isCanUsePermissionRecordAudio() {
                    return false;
                }

                @Override // com.bytedance.sdk.openadsdk.TTCustomController
                public boolean isCanUsePhoneState() {
                    return C23663x.OooO0O0;
                }

                @Override // com.bytedance.sdk.openadsdk.TTCustomController
                public boolean isCanUseWifiState() {
                    return C23663x.OooO0oO;
                }

                @Override // com.bytedance.sdk.openadsdk.TTCustomController
                public boolean isCanUseWriteExternal() {
                    return C23663x.OooO0o;
                }

                @Override // com.bytedance.sdk.openadsdk.TTCustomController
                public MediationPrivacyConfig getMediationPrivacyConfig() {
                    return new MediationPrivacyConfig() { // from class: com.ubixnow.network.pangle.PangleInitManager.1.1
                        @Override // com.bytedance.sdk.openadsdk.mediation.init.MediationPrivacyConfig, com.bytedance.sdk.openadsdk.mediation.init.IMediationPrivacyConfig
                        public List<String> getCustomAppList() {
                            HashSet hashSet = new HashSet();
                            List<String> list = C23663x.OooOOOo;
                            if (list != null && !list.isEmpty()) {
                                hashSet.addAll(C23663x.OooOOOo);
                            }
                            if (!o0000O0O.OooO0Oo.isEmpty()) {
                                hashSet.addAll(o0000O0O.OooO0Oo);
                            }
                            return new ArrayList(hashSet);
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.init.MediationPrivacyConfig, com.bytedance.sdk.openadsdk.mediation.init.IMediationPrivacyConfig
                        public List<String> getCustomDevImeis() {
                            if (TextUtils.isEmpty(C23663x.OooOO0o)) {
                                return super.getCustomDevImeis();
                            }
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(C23663x.OooOO0o);
                            return arrayList;
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.init.MediationPrivacyConfig, com.bytedance.sdk.openadsdk.mediation.init.IMediationPrivacyConfig
                        public boolean isCanUseOaid() {
                            return C23663x.OooO0Oo;
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.init.MediationPrivacyConfig, com.bytedance.sdk.openadsdk.mediation.init.IMediationPrivacyConfig
                        public boolean isLimitPersonalAds() {
                            return !C23663x.OooO;
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.init.MediationPrivacyConfig, com.bytedance.sdk.openadsdk.mediation.init.IMediationPrivacyConfig
                        public boolean isProgrammaticRecommend() {
                            return C23663x.OooOO0;
                        }
                    };
                }
            }).build();
            if (isNeedInit(o0000o) && !TTAdSdk.isSdkReady()) {
                trackSdkInitStart(o0000o);
                try {
                    Method declaredMethod = TTAdSdk.class.getDeclaredMethod("init", Context.class, TTAdConfig.class);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(null, BaseUtils.getContext(), tTAdConfigBuild);
                    TTAdSdk.start(new TTAdSdk.Callback() { // from class: com.ubixnow.network.pangle.PangleInitManager.2
                        @Override // com.bytedance.sdk.openadsdk.TTAdSdk.InitCallback
                        public void fail(int i, String str) {
                            PangleInitManager.this.trackingAdsInitFail(o0000o, i + "", str + "");
                            PangleInitManager.this.onError(new Exception(str));
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTAdSdk.InitCallback
                        public void success() {
                            PangleInitManager.this.OooO0O0 = true;
                            PangleInitManager.this.onSuccess(true, o0000o);
                        }
                    });
                } catch (Throwable th) {
                    oO00o00O.OooO00o(th);
                    trackingAdsInitFail(o0000o, BiddingConst.ADN_ID.OTHER, th.getMessage());
                    onError(new Exception(th));
                }
            } else {
                onSuccess(false, o0000o);
            }
            if (C23663x.OooOOo0 != this.OooO0OO) {
                TTAdSdk.updateAdConfig(tTAdConfigBuild);
                this.OooO0OO = C23663x.OooOOo0;
            }
        } catch (Throwable th2) {
            try {
                trackingAdsInitFail(o0000o, BiddingConst.ADN_ID.OTHER, th2.getMessage());
                oO00o00O.OooO00o(th2);
                onError(th2);
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
