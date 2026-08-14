package com.kwad.sdk.core.p1104b.p1105a;

import com.anythink.network.p221ks.KSATConst;
import com.kwad.components.core.innerEc.qcpx.ReceiveQcpxBody;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ko */
/* JADX INFO: loaded from: classes5.dex */
public final class C14841ko implements InterfaceC14990d<ReceiveQcpxBody> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67803a((ReceiveQcpxBody) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67804b((ReceiveQcpxBody) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67803a(ReceiveQcpxBody receiveQcpxBody, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        receiveQcpxBody.flowTag = jSONObject.optString("flowTag");
        if (JSONObject.NULL.toString().equals(receiveQcpxBody.flowTag)) {
            receiveQcpxBody.flowTag = "";
        }
        receiveQcpxBody.llsid = jSONObject.optLong(KSATConst.KS_LLS_ID);
        receiveQcpxBody.creativeId = jSONObject.optLong("creativeId");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67804b(ReceiveQcpxBody receiveQcpxBody, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = receiveQcpxBody.flowTag;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "flowTag", receiveQcpxBody.flowTag);
        }
        long j = receiveQcpxBody.llsid;
        if (j != 0) {
            C15548ac.putValue(jSONObject, KSATConst.KS_LLS_ID, j);
        }
        long j2 = receiveQcpxBody.creativeId;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "creativeId", j2);
        }
        return jSONObject;
    }
}
