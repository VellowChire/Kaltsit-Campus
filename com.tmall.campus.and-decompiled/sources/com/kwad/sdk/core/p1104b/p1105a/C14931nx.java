package com.kwad.sdk.core.p1104b.p1105a;

import com.anythink.core.common.p119f.C4594s;
import com.anythink.network.p221ks.KSATConst;
import com.kwad.components.core.video.p1038a.C13999d;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.nx */
/* JADX INFO: loaded from: classes5.dex */
public final class C14931nx implements InterfaceC14990d<C13999d.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67983a((C13999d.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67984b((C13999d.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67983a(C13999d.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.code = jSONObject.optInt("code");
        aVar.msg = jSONObject.optString("msg");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.msg)) {
            aVar.msg = "";
        }
        aVar.videoUrl = jSONObject.optString(C4594s.a.f12185b);
        if (obj.toString().equals(aVar.videoUrl)) {
            aVar.videoUrl = "";
        }
        aVar.llsid = jSONObject.optLong(KSATConst.KS_LLS_ID);
        aVar.creativeId = jSONObject.optLong("creative_id");
        aVar.authorId = jSONObject.optLong("ad_info_uid");
        aVar.aon = jSONObject.optString("ad_info_user_name");
        if (obj.toString().equals(aVar.aon)) {
            aVar.aon = "";
        }
        aVar.aoo = jSONObject.optInt("ad_media_player_type");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67984b(C13999d.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = aVar.code;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "code", i);
        }
        String str = aVar.msg;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "msg", aVar.msg);
        }
        String str2 = aVar.videoUrl;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, C4594s.a.f12185b, aVar.videoUrl);
        }
        long j = aVar.llsid;
        if (j != 0) {
            C15548ac.putValue(jSONObject, KSATConst.KS_LLS_ID, j);
        }
        long j2 = aVar.creativeId;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "creative_id", j2);
        }
        long j3 = aVar.authorId;
        if (j3 != 0) {
            C15548ac.putValue(jSONObject, "ad_info_uid", j3);
        }
        String str3 = aVar.aon;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "ad_info_user_name", aVar.aon);
        }
        int i2 = aVar.aoo;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "ad_media_player_type", i2);
        }
        return jSONObject;
    }
}
