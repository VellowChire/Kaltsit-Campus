package com.smartdigimkt.sdk.api;

import android.content.Context;
import android.webkit.GeolocationPermissions;
import com.smartdigimkt.p1430w4.C19181a;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public interface IExHandler {
    String fillCDataParam(String str);

    void fillRequestData(JSONObject jSONObject, C19181a c19181a);

    void fillRequestData(JSONObject jSONObject, C19181a c19181a, int i);

    void fillRequestDeviceData(JSONObject jSONObject, int i);

    void fillTestDeviceData(JSONObject jSONObject, C19181a c19181a);

    String getAid(Context context);

    String getDefaultMarketSchemePackageName();

    String getUniqueId(Context context);

    void initDeviceInfo(Context context);

    boolean initPlugin(Context context);

    boolean isContainsPlStr(String str);

    boolean onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback);

    void resetSSID();

    void startRefreshes(long j);
}
