package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.request.model.C15129f;
import com.kwad.sdk.core.request.model.StatusInfo;
import com.kwad.sdk.utils.C15548ac;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.mt */
/* JADX INFO: loaded from: classes5.dex */
public final class C14900mt implements InterfaceC14990d<StatusInfo> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67921a((StatusInfo) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67922b((StatusInfo) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67921a(StatusInfo statusInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        statusInfo.aXs = jSONObject.optInt("personalRecommend");
        statusInfo.aXt = jSONObject.optInt("programmaticRecommend");
        StatusInfo.SplashAdInfo splashAdInfo = new StatusInfo.SplashAdInfo();
        statusInfo.aXu = splashAdInfo;
        splashAdInfo.parseJson(jSONObject.optJSONObject("splashAdInfo"));
        StatusInfo.NativeAdRequestInfo nativeAdRequestInfo = new StatusInfo.NativeAdRequestInfo();
        statusInfo.aXv = nativeAdRequestInfo;
        nativeAdRequestInfo.parseJson(jSONObject.optJSONObject("nativeAdInfo"));
        statusInfo.aXw = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("taskStats");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                C15129f c15129f = new C15129f();
                c15129f.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                statusInfo.aXw.add(c15129f);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67922b(StatusInfo statusInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = statusInfo.aXs;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "personalRecommend", i);
        }
        int i2 = statusInfo.aXt;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "programmaticRecommend", i2);
        }
        C15548ac.m70816a(jSONObject, "splashAdInfo", statusInfo.aXu);
        C15548ac.m70816a(jSONObject, "nativeAdInfo", statusInfo.aXv);
        C15548ac.putValue(jSONObject, "taskStats", statusInfo.aXw);
        return jSONObject;
    }
}
