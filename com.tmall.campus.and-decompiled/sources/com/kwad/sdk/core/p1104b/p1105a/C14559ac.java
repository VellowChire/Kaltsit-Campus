package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.commercial.convert.AdLinkMonitorMsg;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ac */
/* JADX INFO: loaded from: classes5.dex */
public final class C14559ac implements InterfaceC14990d<AdLinkMonitorMsg> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67256a((AdLinkMonitorMsg) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67257b((AdLinkMonitorMsg) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67256a(AdLinkMonitorMsg adLinkMonitorMsg, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        adLinkMonitorMsg.status = jSONObject.optInt("status");
        adLinkMonitorMsg.durationTime = jSONObject.optLong("duration_time");
        adLinkMonitorMsg.renderType = jSONObject.optInt("render_type");
        adLinkMonitorMsg.adStyle = jSONObject.optInt("ad_style");
        adLinkMonitorMsg.materialLoadType = jSONObject.optInt("material_load_type");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67257b(AdLinkMonitorMsg adLinkMonitorMsg, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = adLinkMonitorMsg.status;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "status", i);
        }
        long j = adLinkMonitorMsg.durationTime;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "duration_time", j);
        }
        int i2 = adLinkMonitorMsg.renderType;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "render_type", i2);
        }
        int i3 = adLinkMonitorMsg.adStyle;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "ad_style", i3);
        }
        int i4 = adLinkMonitorMsg.materialLoadType;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, "material_load_type", i4);
        }
        return jSONObject;
    }
}
