package com.anythink.core.api;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.util.Log;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4571u;
import com.anythink.core.common.p120g.C4597b;
import com.anythink.core.common.p143j.C4809a;
import com.anythink.core.common.p157m.C4904h;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p202v.C5201o;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ATSDK {
    private static boolean HAS_INIT = false;
    public static final int NONPERSONALIZED = 1;
    public static final int PERSONALIZED = 0;
    public static final int UNKNOWN = 2;

    public static int getRequireAdapterBridgeVersion() {
        return 1;
    }

    private ATSDK() {
    }

    public static void init(Context context, String str, String str2) {
        init(context, str, str2, null);
    }

    public static void init(Context context, String str, String str2, ATNetworkConfig aTNetworkConfig) {
        init(context, str, str2, aTNetworkConfig, null);
    }

    @Deprecated
    public static void init(Context context, String str, String str2, ATNetworkConfig aTNetworkConfig, ATSDKInitListener aTSDKInitListener) {
        try {
            if (context == null) {
                if (aTSDKInitListener != null) {
                    aTSDKInitListener.onFail("init: Context is null!");
                }
                Log.e("anythink", "init: Context is null!");
            } else {
                C4569s.m8182b().m8257a(context, str, str2, aTNetworkConfig);
                if (aTSDKInitListener != null) {
                    aTSDKInitListener.onSuccess();
                }
            }
        } catch (Error | Exception unused) {
        }
    }

    public static void start() {
        C4569s.m8182b().m8349y();
    }

    public static boolean isCnSDK() {
        C4569s.m8182b();
        return true;
    }

    public static void setWXAppId(String str) {
        C4569s.m8182b().m8265a(str);
    }

    public static void setChannel(String str) {
        if (C5201o.m14617a(str)) {
            C4569s.m8182b().m8313e(str);
        }
    }

    public static void setSubChannel(String str) {
        if (C5201o.m14626b(str)) {
            C4569s.m8182b().m8315f(str);
        }
    }

    public static void initCustomMap(Map<String, Object> map) {
        C4569s.m8182b().m8273a(map);
    }

    public static void initPlacementCustomMap(String str, Map<String, Object> map) {
        C4569s.m8182b().m8270a(str, map);
    }

    public static void setExcludePackageList(List<String> list) {
        C4569s.m8182b().m8272a(list);
    }

    public static void setGDPRUploadDataLevel(Context context, int i) {
        if (context == null) {
            Log.e("anythink", "setGDPRUploadDataLevel: context should not be null");
        } else if (i != 0 && i != 1) {
            Log.e("anythink", "GDPR level setting error!!! Level must be PERSONALIZED or NONPERSONALIZED.");
        } else {
            C4571u.m8354a(context).m8358a(i);
        }
    }

    public static void deniedUploadDeviceInfo(String... strArr) {
        C4569s.m8182b().m8275a(strArr);
    }

    public static int getGDPRDataLevel(Context context) {
        return C4571u.m8354a(context).m8357a();
    }

    public static boolean isEUTraffic(Context context) {
        return C4571u.m8354a(context).m8367d();
    }

    public static void checkIsEuTraffic(Context context, NetTrafficeCallback netTrafficeCallback) {
        C4571u.m8354a(context).m8361a(netTrafficeCallback, "");
    }

    public static void checkIsEuTraffic(Context context, NetTrafficeCallback netTrafficeCallback, String str) {
        C4571u.m8354a(context).m8361a(netTrafficeCallback, str);
    }

    @Deprecated
    public static void showGdprAuth(Context context) {
        C4571u.m8354a(context).m8360a(context, (ATGDPRAuthCallback) null);
    }

    @Deprecated
    public static void showGdprAuth(Context context, ATGDPRAuthCallback aTGDPRAuthCallback) {
        C4571u.m8354a(context).m8360a(context, aTGDPRAuthCallback);
    }

    public static String getSDKVersionName() {
        return C5201o.m14605a();
    }

    public static void setNetworkLogDebug(boolean z) {
        C4569s.m8182b().m8297b(z);
    }

    public static void setChannelSource(int i) {
        C4569s.m8182b().m8306d(i);
    }

    public static boolean isNetworkLogDebug() {
        return C4569s.m8182b().m8231H();
    }

    public static void integrationChecking(Context context) {
        C4569s.m8182b().m8290b(context);
    }

    public static void setAdLogoVisible(boolean z) {
        C4569s.m8182b().m8302c(z);
    }

    public static void setLocation(Location location) {
        C4569s.m8182b().m8258a(location);
    }

    public static void setWXStatus(boolean z) {
        C4569s.m8182b().m8274a(z);
    }

    public static void setFilterAdSourceIdList(String str, List<String> list) {
        C4569s.m8182b().m8269a(str, list);
    }

    public static void setFilterNetworkFirmIdList(String str, List<String> list) {
        C4569s.m8182b().m8295b(str, list);
    }

    public static void setRiskFilterNetworkFirmIdList(int i, List<String> list) {
        C4569s.m8182b().m8252a(i, list);
    }

    public static void registerDeviceRiskListener(IATDeviceRiskListener iATDeviceRiskListener) {
        C4569s.m8182b().m8260a(iATDeviceRiskListener);
    }

    public static void addCustomAdapterConfig(String str, ATCustomAdapterConfig aTCustomAdapterConfig) {
        C4569s.m8182b().m8267a(str, aTCustomAdapterConfig);
    }

    public static void getArea(final ATAreaCallback aTAreaCallback) {
        if (aTAreaCallback == null) {
            return;
        }
        new C4904h().mo7194a(0, new InterfaceC4915s() { // from class: com.anythink.core.api.ATSDK.1
            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadStart(int i) {
            }

            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadFinish(int i, Object obj) {
                try {
                    if (!(obj instanceof JSONObject)) {
                        aTAreaCallback.onErrorCallback("There is no result.");
                        return;
                    }
                    JSONObject jSONObject = (JSONObject) obj;
                    if (!jSONObject.has("area")) {
                        aTAreaCallback.onErrorCallback("There is no result.");
                    } else {
                        aTAreaCallback.onResultCallback(jSONObject.optString("area"));
                    }
                } catch (Throwable unused) {
                    aTAreaCallback.onErrorCallback("Internal error");
                }
            }

            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadError(int i, String str, AdError adError) {
                aTAreaCallback.onErrorCallback(adError.printStackTrace());
            }

            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadCanceled(int i) {
                aTAreaCallback.onErrorCallback("Request cancel");
            }
        });
    }

    public static void testModeDeviceInfo(Context context, DeviceInfoCallback deviceInfoCallback) {
        C4569s.m8182b().m8255a(context, deviceInfoCallback);
    }

    public static void setInitType(int i) {
        C4569s.m8182b().m8289b(i);
    }

    public static void setDebuggerConfig(Context context, String str, ATDebuggerConfig aTDebuggerConfig) {
        C4569s.m8182b().m8256a(context, str, aTDebuggerConfig);
    }

    public static void setPersonalizedAdStatus(int i) {
        C4569s.m8182b().m8251a(i);
    }

    public static int getPersionalizedAdStatus() {
        return C4569s.m8182b().m8311e();
    }

    public static void setUseHTTP(boolean z) {
        C4569s.m8182b().m8310d(z);
    }

    public static void setSystemDevFragmentType(String str) {
        C4569s.m8182b().m8339r(str);
    }

    public static void setATAdFilter(String[] strArr, IATAdFilter iATAdFilter) {
        C4569s.m8182b().m8276a(strArr, iATAdFilter);
    }

    public static void setATUserDeviceInfo(ATUserDeviceInfo aTUserDeviceInfo) {
        C4569s.m8182b().m8259a(aTUserDeviceInfo);
    }

    public static void setLocalStrategyAssetPath(Context context, String str) {
        C4569s.m8182b();
        C4569s.m8156a(context, str);
    }

    public static void setSharedPlacementConfig(ATSharedPlacementConfig aTSharedPlacementConfig) {
        C4569s.m8182b();
        C4569s.m8157a(aTSharedPlacementConfig);
    }

    public static void setSupportDomainCountry(String... strArr) {
        C4597b.f12291a = strArr;
    }

    public static void setBundleName(String str) {
        C4569s.m8182b().m8340s(str);
    }

    public static void showGDPRConsentDialog(Activity activity, ATGDPRConsentDismissListener aTGDPRConsentDismissListener) {
        C4809a.m11377a().m11396b(aTGDPRConsentDismissListener);
    }

    public static void showGDPRConsentDialog(Activity activity, ATGDPRConsentDismissListener aTGDPRConsentDismissListener, String str) {
        C4809a.m11377a().m11396b(aTGDPRConsentDismissListener);
    }

    public static void showGDPRConsentSecondDialog(Activity activity, ATGDPRConsentDismissListener aTGDPRConsentDismissListener, String str) {
        C4809a.m11377a().m11394a(aTGDPRConsentDismissListener);
    }

    public static void setAllowedShowNetworkFirmIdList(String str, List<String> list) {
        C4569s.m8182b().m8300c(str, list);
    }

    public static void setForbidShowNetworkFirmIdList(String str, List<String> list) {
        C4569s.m8182b().m8309d(str, list);
    }

    public static void setForbidNetworkFirmIdList(List<String> list) {
        C4569s.m8182b().m8296b(list);
    }

    public static void putFilter(String str, ATAdFilter aTAdFilter) {
        C4569s.m8182b().m8266a(str, aTAdFilter);
    }

    public static void removeFilters() {
        C4569s.m8182b().m8280ac();
    }

    public static void removeFilterWithPlacementId(String str) {
        C4569s.m8182b().m8343t(str);
    }

    public static void setDeviceInformationData(Map<String, Object> map) {
        C4569s.m8182b().m8301c(map);
    }
}
