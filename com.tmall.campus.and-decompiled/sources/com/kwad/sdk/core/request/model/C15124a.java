package com.kwad.sdk.core.request.model;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15595bu;
import com.kwad.sdk.utils.C15619g;
import com.kwad.sdk.utils.C15626n;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.request.model.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15124a implements InterfaceC14555b {
    private static JSONObject aWN;
    private String aWO;
    private String appId;
    private String name;
    private String packageName;
    private String version;
    private int versionCode;

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
    }

    /* JADX INFO: renamed from: Np */
    public static JSONObject m68750Np() {
        if (!m68752m(aWN)) {
            aWN = m68751Nq().toJson();
        }
        return aWN;
    }

    /* JADX INFO: renamed from: Nq */
    public static C15124a m68751Nq() {
        C15124a c15124a = new C15124a();
        try {
            c15124a.appId = ServiceProvider.getSDKConfig().appId;
            c15124a.name = ServiceProvider.getSDKConfig().appName;
            c15124a.packageName = ServiceProvider.m70651Ud().getPackageName();
            c15124a.version = C15626n.m71399cZ(ServiceProvider.m70651Ud());
            c15124a.versionCode = C15626n.m71401db(ServiceProvider.m70651Ud());
            c15124a.aWO = C15619g.m71341cN(ServiceProvider.m70651Ud());
            if (!TextUtils.isEmpty(C15595bu.getAppId())) {
                c15124a.appId = C15595bu.getAppId();
            }
            if (!TextUtils.isEmpty(C15595bu.getPackageName())) {
                c15124a.packageName = C15595bu.getPackageName();
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        return c15124a;
    }

    /* JADX INFO: renamed from: m */
    private static boolean m68752m(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        String strOptString = jSONObject.optString("appId");
        String strOptString2 = jSONObject.optString("name");
        return !TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString) && strOptString.equals(ServiceProvider.getSDKConfig().appId) && strOptString2.equals(ServiceProvider.getSDKConfig().appName);
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.putValue(jSONObject, "appId", this.appId);
        C15548ac.putValue(jSONObject, "name", this.name);
        C15548ac.putValue(jSONObject, "packageName", this.packageName);
        C15548ac.putValue(jSONObject, "version", this.version);
        C15548ac.putValue(jSONObject, "versionCode", this.versionCode);
        C15548ac.putValue(jSONObject, "sha1", this.aWO);
        return jSONObject;
    }
}
