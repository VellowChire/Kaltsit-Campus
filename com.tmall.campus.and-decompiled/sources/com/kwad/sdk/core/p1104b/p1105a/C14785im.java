package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.webview.p1134b.p1135a.C15231a;
import com.kwad.sdk.core.webview.p1134b.p1135a.C15232b;
import com.kwad.sdk.utils.C15548ac;
import mtopsdk.network.util.Constants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.im */
/* JADX INFO: loaded from: classes5.dex */
public final class C14785im implements InterfaceC14990d<C15232b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67691a((C15232b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67692b((C15232b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67691a(C15232b c15232b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15232b.status = jSONObject.optInt("Status");
        c15232b.contentEncoding = jSONObject.optString(Constants.Protocol.CONTENT_ENCODING);
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c15232b.contentEncoding)) {
            c15232b.contentEncoding = "";
        }
        c15232b.bcP = jSONObject.optString("Cache-Control");
        if (obj.toString().equals(c15232b.bcP)) {
            c15232b.bcP = "";
        }
        c15232b.bcN = jSONObject.optString("Content-Type");
        if (obj.toString().equals(c15232b.bcN)) {
            c15232b.bcN = "";
        }
        C15231a c15231a = new C15231a();
        c15232b.bcQ = c15231a;
        c15231a.parseJson(jSONObject.optJSONObject("headers"));
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67692b(C15232b c15232b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c15232b.status;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "Status", i);
        }
        String str = c15232b.contentEncoding;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, Constants.Protocol.CONTENT_ENCODING, c15232b.contentEncoding);
        }
        String str2 = c15232b.bcP;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "Cache-Control", c15232b.bcP);
        }
        String str3 = c15232b.bcN;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "Content-Type", c15232b.bcN);
        }
        C15548ac.m70816a(jSONObject, "headers", c15232b.bcQ);
        return jSONObject;
    }
}
