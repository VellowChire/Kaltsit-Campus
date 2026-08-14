package com.anythink.core.api;

import android.content.Context;
import android.webkit.GeolocationPermissions;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.p144k.InterfaceC4817d;
import com.anythink.core.p215e.C5263b;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public interface IExHandler {
    void addPlLoadStateListener(InterfaceC4817d interfaceC4817d);

    ATEventInterface createDataFetchListener(ATBaseAdAdapter aTBaseAdAdapter, BaseAd baseAd, ATEventInterface aTEventInterface);

    String fillCDataParam(String str);

    void fillRequestData(JSONObject jSONObject, C5263b c5263b);

    void fillRequestData(JSONObject jSONObject, C5263b c5263b, int i);

    void fillRequestDeviceData(JSONObject jSONObject, int i);

    void fillTestDeviceData(JSONObject jSONObject, C5263b c5263b);

    String getAid(Context context);

    JSONObject getCnDInfo();

    String getDefaultMarketSchemePackageName();

    String getUniqueId(Context context);

    void initDeviceInfo(Context context);

    boolean isContainsPlStr(String str);

    boolean onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback);

    void resetSSID();

    void startPlugin(Context context);

    void startRefreshes(long j);

    void startUpDateUPID(Context context);

    void uploadAegisData(C5263b c5263b);
}
