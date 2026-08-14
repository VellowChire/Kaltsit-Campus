package com.ubixnow.network.kuaishou;

import android.content.Context;
import android.location.Location;
import android.text.TextUtils;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsCustomController;
import com.kwad.sdk.api.KsInitCallback;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.SdkConfig;
import com.octopus.p1218ad.ADBidEvent;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.ubixnow.core.api.UMNAdManager;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.C23663x;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o0000O0O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o000O00O;
import com.ubixnow.ooooo.o000O0O0;
import com.ubixnow.ooooo.o0O0o;
import com.ubixnow.ooooo.oO00O0o;
import com.ubixnow.ooooo.oO00OOOo;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.ooooo.oOo00OO0;
import com.ubixnow.utils.BaseUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes8.dex */
public class KsInitManager extends o000O0O0 {
    private static Map<o000O, o0000O> OooO0o = new HashMap();
    private static KsInitManager OooO0o0;
    private int OooO;
    private String OooO0oO = "-----KsInitManager";
    private SdkConfig.Builder OooO0oo;

    public static synchronized KsInitManager getInstance() {
        try {
            if (OooO0o0 == null) {
                OooO0o0 = new KsInitManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return OooO0o0;
    }

    public static long getKSLongValue(String str) {
        try {
            if (!TextUtils.isEmpty(str) && str.length() > 1 && (str.endsWith("L") || str.endsWith("l"))) {
                str = str.substring(0, str.length() - 1);
            }
            return Long.parseLong(str);
        } catch (Exception unused) {
            return -1L;
        }
    }

    public void getBiddingToken(Context context, final o0000O o0000o, final o000O00O o000o00o, final o000O00 o000o00) {
        initSDK(context, o0000o, new o000O() { // from class: com.ubixnow.network.kuaishou.KsInitManager.5
            @Override // com.ubixnow.ooooo.o000O
            public void onError(Throwable th) {
                o000O00 o000o002 = o000o00;
                if (o000o002 != null) {
                    o000o002.getTokenFail(new ErrorInfo("500041", KsInitManager.getInstance().getName() + oO00o00.ubix_initError_msg + th.getMessage()));
                }
            }

            @Override // com.ubixnow.ooooo.o000O
            public void onSuccess() {
                String bidRequestToken = KsAdSDK.getLoadManager().getBidRequestToken(new KsScene.Builder(KsInitManager.getKSLongValue(KsInitManager.this.OooO0Oo.OooO00o.OooO0o0)).adNum(1).build());
                if (o000o00 != null) {
                    if (TextUtils.isEmpty(bidRequestToken)) {
                        o000o00.getTokenFail(new ErrorInfo(o0O0o.o00oOOo, o0O0o.o00O0o0));
                    } else {
                        o0000o.OooOOOo = bidRequestToken;
                        o000o00.getTokenSucc(o000o00o);
                    }
                }
            }
        });
    }

    public String getName() {
        return ADBidEvent.KUAISHOU;
    }

    @Override // com.ubixnow.ooooo.o000O0O0
    public String getVersion() {
        try {
            return KsAdSDK.getSDKVersion();
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
            return "";
        }
    }

    public synchronized void initNewSDK(final o0000O o0000o, o000O o000o) {
        OooO0o.put(o000o, o0000o);
        BaseUtils.runInMainThread(new Runnable() { // from class: com.ubixnow.network.kuaishou.KsInitManager.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String str = o0000o.OooOO0.OooO;
                    oO00o00O.OooO0O0(KsInitManager.this.OooO0oO + "---new", "ubix ks appid: " + o0000o.OooO00o.OooO0Oo + " dev ks AppId:" + str);
                    if (TextUtils.isEmpty(str)) {
                        if (KsInitManager.this.isNeedInit(o0000o)) {
                            KsInitManager ksInitManager = KsInitManager.this;
                            o0000O o0000o2 = o0000o;
                            ksInitManager.realInit(o0000o2, o0000o2.OooO00o.OooO0Oo);
                        } else {
                            KsInitManager.this.onSucces();
                        }
                    } else if (KsInitManager.this.OooO0O0) {
                        KsInitManager.this.onSucces();
                    } else {
                        KsInitManager.this.realInit(o0000o, str);
                    }
                } catch (Throwable th) {
                    oO00o00O.OooO00o(th);
                    KsInitManager.this.trackingAdsInitFail(o0000o, BiddingConst.ADN_ID.OTHER, th.getMessage());
                    KsInitManager.this.onError(new Exception(th));
                }
            }
        });
    }

    @Override // com.ubixnow.ooooo.o000O0O0
    public synchronized void initSDK(Context context, o0000O o0000o) {
        super.initSDK(context, o0000o);
        initSDK(context, o0000o, null);
    }

    public synchronized void initSdkConfig(String str) {
        this.OooO0oo = new SdkConfig.Builder().customController(new KsCustomController() { // from class: com.ubixnow.network.kuaishou.KsInitManager.1
            @Override // com.kwad.sdk.api.KsCustomController
            public boolean canReadInstalledPackages() {
                return C23663x.OooO0oo;
            }

            @Override // com.kwad.sdk.api.KsCustomController
            public boolean canReadLocation() {
                return C23663x.OooO00o;
            }

            @Override // com.kwad.sdk.api.KsCustomController
            public boolean canUseMacAddress() {
                return C23663x.OooO0o0;
            }

            @Override // com.kwad.sdk.api.KsCustomController
            public boolean canUseNetworkState() {
                return C23663x.OooO0oO;
            }

            @Override // com.kwad.sdk.api.KsCustomController
            public boolean canUseOaid() {
                return C23663x.OooO0Oo;
            }

            @Override // com.kwad.sdk.api.KsCustomController
            public boolean canUsePhoneState() {
                return C23663x.OooO0O0;
            }

            @Override // com.kwad.sdk.api.KsCustomController
            public boolean canUseStoragePermission() {
                return C23663x.OooO0o;
            }

            @Override // com.kwad.sdk.api.KsCustomController
            public String getAndroidId() {
                return !TextUtils.isEmpty(C23663x.OooOOO) ? C23663x.OooOOO : super.getAndroidId();
            }

            @Override // com.kwad.sdk.api.KsCustomController
            public String getImei() {
                return !TextUtils.isEmpty(C23663x.OooOO0o) ? C23663x.OooOO0o : super.getImei();
            }

            @Override // com.kwad.sdk.api.KsCustomController
            public String[] getImeis() {
                return super.getImeis();
            }

            @Override // com.kwad.sdk.api.KsCustomController
            public List<String> getInstalledPackages() {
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

            @Override // com.kwad.sdk.api.KsCustomController
            public Location getLocation() {
                Location location = C23663x.OooOO0O;
                return location != null ? location : super.getLocation();
            }

            @Override // com.kwad.sdk.api.KsCustomController
            public String getMacAddress() {
                return !TextUtils.isEmpty(C23663x.OooOOO0) ? C23663x.OooOOO0 : super.getMacAddress();
            }

            @Override // com.kwad.sdk.api.KsCustomController
            public String getOaid() {
                if (!TextUtils.isEmpty(C23663x.OooOOOO)) {
                    return C23663x.OooOOOO;
                }
                String strOooO0o0 = oO00OOOo.OooO0o0("oaid");
                return !TextUtils.isEmpty(strOooO0o0) ? strOooO0o0 : super.getOaid();
            }
        }).appId(str).canReadNearbyWifiList(C23663x.OooO0oO).debug(UMNAdManager.getInstance().getConfig().isDebug).showNotification(true);
    }

    public synchronized void onError(Throwable th) {
        try {
            Iterator<Map.Entry<o000O, o0000O>> it = OooO0o.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<o000O, o0000O> next = it.next();
                oO00o00O.OooO0O0(this.OooO0oO, "ks init fail");
                next.getKey().onError(th);
                it.remove();
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public synchronized void onSucces() {
        try {
            Iterator<Map.Entry<o000O, o0000O>> it = OooO0o.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<o000O, o0000O> next = it.next();
                oO00o00O.OooO0O0(this.OooO0oO, "ks init succ");
                trackRedirectStart(next.getValue());
                try {
                    if (oO00o00O.OooO00o) {
                        oO00o00O.OooO0O0(this.OooO0oO, KsAdSDK.getLoadManager().getClass().getClassLoader().hashCode() + TextNode.PADDING_TEXT + getClass().getClassLoader().hashCode());
                    }
                    if (KsAdSDK.getLoadManager().getClass().getClassLoader().hashCode() == getClass().getClassLoader().hashCode()) {
                        oOo00OO0.OooO00o(next.getValue(), getVersion());
                    } else {
                        oOo00OO0.OooO00o(next.getValue(), getVersion());
                        oO00O0o.OooO00o(next.getValue(), getVersion(), KsAdSDK.getLoadManager().getClass().getClassLoader());
                    }
                } catch (Throwable unused) {
                }
                next.getKey().onSuccess();
                it.remove();
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public void realInit(final o0000O o0000o, String str) {
        trackSdkInitStart(o0000o);
        initSdkConfig(str);
        KsAdSDK.init(BaseUtils.getContext(), this.OooO0oo.setStartCallback(new KsInitCallback() { // from class: com.ubixnow.network.kuaishou.KsInitManager.2
            @Override // com.kwad.sdk.api.KsInitCallback
            public void onFail(int i, String str2) {
                oO00o00O.OooO0O0(KsInitManager.this.OooO0oO, "ks callback onFail:" + str2);
                KsInitManager.this.trackingAdsInitFail(o0000o, i + "", str2 + "");
                KsInitManager.this.onError(new Exception(str2));
            }

            @Override // com.kwad.sdk.api.KsInitCallback
            public void onSuccess() {
                oO00o00O.OooO0O0(KsInitManager.this.OooO0oO, "ks callback succ");
                KsInitManager.this.OooO0O0 = true;
                KsInitManager.this.trackingAdsInitSucc(o0000o);
                KsInitManager.this.onSucces();
            }
        }).build());
        KsAdSDK.start();
        KsAdSDK.setPersonalRecommend(C23663x.OooO);
        KsAdSDK.setProgrammaticRecommend(C23663x.OooOO0);
    }

    @Override // com.ubixnow.ooooo.o000O0O0
    public synchronized void initSDK(Context context, final o0000O o0000o, final o000O o000o) {
        int i;
        super.initSDK(context, o0000o, o000o);
        try {
            i = this.OooO;
        } catch (Throwable th) {
            this.OooO = 2;
            oO00o00O.OooO00o(th);
        }
        if (i == 1) {
            initNewSDK(o0000o, o000o);
            return;
        }
        if (i == 0) {
            KsAdSDK.class.getDeclaredMethod("start", new Class[0]);
            this.OooO = 1;
            initNewSDK(o0000o, o000o);
            return;
        }
        BaseUtils.runInMainThread(new Runnable() { // from class: com.ubixnow.network.kuaishou.KsInitManager.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    oO00o00O.OooO0O0("-----Ks----init", "appid: " + o0000o.OooO00o.OooO0Oo);
                    if (KsInitManager.this.isNeedInit(o0000o)) {
                        KsInitManager.this.trackSdkInitStart(o0000o);
                        KsInitManager.this.initSdkConfig(o0000o.OooO00o.OooO0Oo);
                        KsAdSDK.init(BaseUtils.getContext(), KsInitManager.this.OooO0oo.build());
                        KsAdSDK.setPersonalRecommend(C23663x.OooO);
                        KsAdSDK.setProgrammaticRecommend(C23663x.OooOO0);
                        KsInitManager.this.trackingAdsInitSucc(o0000o);
                        KsInitManager.this.OooO0O0 = true;
                    }
                    if (o000o != null) {
                        oOo00OO0.OooO00o(o0000o, KsInitManager.this.getVersion());
                        o000o.onSuccess();
                        KsInitManager.this.trackRedirectStart();
                    }
                } catch (Throwable th2) {
                    KsInitManager.this.trackingAdsInitFail(o0000o, BiddingConst.ADN_ID.OTHER, th2.getMessage());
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
