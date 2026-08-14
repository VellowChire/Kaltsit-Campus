package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.live.config.net.C13691d;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.hx */
/* JADX INFO: loaded from: classes5.dex */
public final class C14769hx implements InterfaceC14990d<C13691d> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67659a((C13691d) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67660b((C13691d) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67659a(C13691d c13691d, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13691d.f59121Uk = jSONObject.optString("serverExpTag");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c13691d.f59121Uk)) {
            c13691d.f59121Uk = "";
        }
        c13691d.streamType = jSONObject.optInt("streamType");
        c13691d.liveStreamId = jSONObject.optString("liveStreamId");
        if (obj.toString().equals(c13691d.liveStreamId)) {
            c13691d.liveStreamId = "";
        }
        c13691d.f59122Ul = jSONObject.optBoolean("multiTabLive");
        c13691d.f59123Um = jSONObject.optString("attach");
        if (obj.toString().equals(c13691d.f59123Um)) {
            c13691d.f59123Um = "";
        }
        c13691d.f59124Un = jSONObject.optString("locale");
        if (obj.toString().equals(c13691d.f59124Un)) {
            c13691d.f59124Un = "";
        }
        c13691d.f59125Uo = jSONObject.optBoolean("isAnonymousLive");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67660b(C13691d c13691d, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c13691d.f59121Uk;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "serverExpTag", c13691d.f59121Uk);
        }
        int i = c13691d.streamType;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "streamType", i);
        }
        String str2 = c13691d.liveStreamId;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "liveStreamId", c13691d.liveStreamId);
        }
        boolean z = c13691d.f59122Ul;
        if (z) {
            C15548ac.putValue(jSONObject, "multiTabLive", z);
        }
        String str3 = c13691d.f59123Um;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "attach", c13691d.f59123Um);
        }
        String str4 = c13691d.f59124Un;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "locale", c13691d.f59124Un);
        }
        boolean z2 = c13691d.f59125Uo;
        if (z2) {
            C15548ac.putValue(jSONObject, "isAnonymousLive", z2);
        }
        return jSONObject;
    }
}
