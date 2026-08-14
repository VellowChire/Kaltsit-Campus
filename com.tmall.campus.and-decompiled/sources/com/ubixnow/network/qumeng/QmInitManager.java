package com.ubixnow.network.qumeng;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.qumeng.advlib.api.AiClkAdManager;
import com.qumeng.advlib.core.QMConfig;
import com.qumeng.advlib.core.QMCustomControl;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.C23663x;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O0O0;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.ooooo.oO00OOOo;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes8.dex */
public class QmInitManager extends o000O0O0 {
    private static QmInitManager OooO0o0;

    private void OooO00o() {
        try {
            if (o0OO000.o000oOoO.OooOOOo) {
                AiClkAdManager.getInstance().setTwistSwitch(true);
            } else {
                AiClkAdManager.getInstance().setTwistSwitch(false);
            }
        } catch (Throwable unused) {
        }
    }

    public static ErrorInfo getErrorInfo(String str) {
        return new ErrorInfo("500041", getInstance().getName() + oO00o00.ubix_initError_msg + str);
    }

    public static synchronized QmInitManager getInstance() {
        try {
            if (OooO0o0 == null) {
                OooO0o0 = new QmInitManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return OooO0o0;
    }

    public String getName() {
        return "QUMENG";
    }

    @Override // com.ubixnow.ooooo.o000O0O0
    public String getVersion() {
        try {
            return AiClkAdManager.getSdkVersion();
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
    public synchronized void initSDK(Context context, o0000O o0000o, o000O o000o) {
        try {
            super.initSDK(context, o0000o, o000o);
            oO00o00O.OooO0O0("-----QuMengInitManager", "init");
            if (isNeedInit(o0000o)) {
                trackSdkInitStart(o0000o);
                AiClkAdManager.getInstance().init(new QMConfig.Builder().customControl(new QMCustomControl() { // from class: com.ubixnow.network.qumeng.QmInitManager.1
                    @Override // com.qumeng.advlib.core.QMCustomControl
                    public String getAndroidId() {
                        return !TextUtils.isEmpty(C23663x.OooOOO) ? C23663x.OooOOO : super.getAndroidId();
                    }

                    @Override // com.qumeng.advlib.core.QMCustomControl
                    public List<PackageInfo> getAppList() {
                        return super.getAppList();
                    }

                    @Override // com.qumeng.advlib.core.QMCustomControl
                    public Map<String, Object> getCustomConfig() {
                        HashMap map = new HashMap();
                        map.put("lt_bt", "1");
                        return map;
                    }

                    @Override // com.qumeng.advlib.core.QMCustomControl
                    public String getDevImei() {
                        return !TextUtils.isEmpty(C23663x.OooOO0o) ? C23663x.OooOO0o : super.getDevImei();
                    }

                    @Override // com.qumeng.advlib.core.QMCustomControl
                    public String getDevImsi() {
                        return super.getDevImsi();
                    }

                    @Override // com.qumeng.advlib.core.QMCustomControl
                    public String getMacAddress() {
                        return !TextUtils.isEmpty(C23663x.OooOOO0) ? C23663x.OooOOO0 : super.getMacAddress();
                    }

                    @Override // com.qumeng.advlib.core.QMCustomControl
                    public String getOaid() {
                        if (!TextUtils.isEmpty(C23663x.OooOOOO)) {
                            return C23663x.OooOOOO;
                        }
                        String strOooO0o0 = oO00OOOo.OooO0o0("oaid");
                        return !TextUtils.isEmpty(strOooO0o0) ? strOooO0o0 : super.getOaid();
                    }

                    @Override // com.qumeng.advlib.core.QMCustomControl
                    public boolean isCanUseAndroidId() {
                        return C23663x.OooO0OO;
                    }

                    @Override // com.qumeng.advlib.core.QMCustomControl
                    public boolean isCanUseAppList() {
                        return C23663x.OooO0oo;
                    }

                    @Override // com.qumeng.advlib.core.QMCustomControl
                    public boolean isCanUseBootId() {
                        return false;
                    }

                    @Override // com.qumeng.advlib.core.QMCustomControl
                    public boolean isCanUseOaid() {
                        return C23663x.OooO0Oo;
                    }

                    @Override // com.qumeng.advlib.core.QMCustomControl
                    public boolean isCanUsePhoneState() {
                        return C23663x.OooO0O0;
                    }
                }).build(context.getApplicationContext()));
                this.OooO0O0 = true;
                trackingAdsInitSucc(o0000o);
                AiClkAdManager.getInstance().setPersonalRecommend(C23663x.OooO);
                OooO00o();
            }
            if (C23663x.OooOOo0 != this.OooO0OO) {
                if (!TextUtils.isEmpty(C23663x.OooOOOO)) {
                    AiClkAdManager.getInstance().setOaid(C23663x.OooOOOO);
                }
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
    }
}
