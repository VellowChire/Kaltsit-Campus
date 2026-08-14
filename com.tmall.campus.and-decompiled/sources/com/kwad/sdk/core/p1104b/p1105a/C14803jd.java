package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.request.model.StatusInfo;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.jd */
/* JADX INFO: loaded from: classes5.dex */
public final class C14803jd implements InterfaceC14990d<StatusInfo.NativeAdStyleControl> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67727a((StatusInfo.NativeAdStyleControl) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67728b((StatusInfo.NativeAdStyleControl) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67727a(StatusInfo.NativeAdStyleControl nativeAdStyleControl, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        nativeAdStyleControl.enableShake = jSONObject.optBoolean("enableShake");
        nativeAdStyleControl.enableRotate = jSONObject.optBoolean("enableRotate");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67728b(StatusInfo.NativeAdStyleControl nativeAdStyleControl, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = nativeAdStyleControl.enableShake;
        if (z) {
            C15548ac.putValue(jSONObject, "enableShake", z);
        }
        boolean z2 = nativeAdStyleControl.enableRotate;
        if (z2) {
            C15548ac.putValue(jSONObject, "enableRotate", z2);
        }
        return jSONObject;
    }
}
