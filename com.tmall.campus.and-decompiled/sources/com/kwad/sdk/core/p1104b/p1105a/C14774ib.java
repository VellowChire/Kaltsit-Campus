package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.live.base.C13675b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.scene.URLPackage;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ib */
/* JADX INFO: loaded from: classes5.dex */
public final class C14774ib implements InterfaceC14990d<C13675b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67669a((C13675b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67670b((C13675b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67669a(C13675b c13675b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13675b.authorId = jSONObject.optString(URLPackage.KEY_AUTHOR_ID);
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c13675b.authorId)) {
            c13675b.authorId = "";
        }
        c13675b.liveStreamId = jSONObject.optString("liveStreamId");
        if (obj.toString().equals(c13675b.liveStreamId)) {
            c13675b.liveStreamId = "";
        }
        c13675b.kwaiUserId = jSONObject.optString("kwaiUserId");
        if (obj.toString().equals(c13675b.kwaiUserId)) {
            c13675b.kwaiUserId = "";
        }
        c13675b.content = jSONObject.optString("content");
        if (obj.toString().equals(c13675b.content)) {
            c13675b.content = "";
        }
        c13675b.f59066Tt = jSONObject.optInt("likeCount");
        c13675b.f59067Tu = jSONObject.optLong("likeIntervalMs");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67670b(C13675b c13675b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c13675b.authorId;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, URLPackage.KEY_AUTHOR_ID, c13675b.authorId);
        }
        String str2 = c13675b.liveStreamId;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "liveStreamId", c13675b.liveStreamId);
        }
        String str3 = c13675b.kwaiUserId;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "kwaiUserId", c13675b.kwaiUserId);
        }
        String str4 = c13675b.content;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "content", c13675b.content);
        }
        int i = c13675b.f59066Tt;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "likeCount", i);
        }
        long j = c13675b.f59067Tu;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "likeIntervalMs", j);
        }
        return jSONObject;
    }
}
