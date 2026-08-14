package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.nativead.monitor.NativeAdMonitor;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.jg */
/* JADX INFO: loaded from: classes5.dex */
public final class C14806jg implements InterfaceC14990d<NativeAdMonitor.NativeReportMsg> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67733a((NativeAdMonitor.NativeReportMsg) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67734b((NativeAdMonitor.NativeReportMsg) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67733a(NativeAdMonitor.NativeReportMsg nativeReportMsg, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        nativeReportMsg.state = jSONObject.optInt("state");
        nativeReportMsg.containerType = jSONObject.optString("container_type");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(nativeReportMsg.containerType)) {
            nativeReportMsg.containerType = "";
        }
        nativeReportMsg.containerName = jSONObject.optString("container_name");
        if (obj.toString().equals(nativeReportMsg.containerName)) {
            nativeReportMsg.containerName = "";
        }
        nativeReportMsg.height = jSONObject.optInt("height");
        nativeReportMsg.width = jSONObject.optInt("width");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67734b(NativeAdMonitor.NativeReportMsg nativeReportMsg, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = nativeReportMsg.state;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "state", i);
        }
        String str = nativeReportMsg.containerType;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "container_type", nativeReportMsg.containerType);
        }
        String str2 = nativeReportMsg.containerName;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "container_name", nativeReportMsg.containerName);
        }
        int i2 = nativeReportMsg.height;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "height", i2);
        }
        int i3 = nativeReportMsg.width;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "width", i3);
        }
        return jSONObject;
    }
}
