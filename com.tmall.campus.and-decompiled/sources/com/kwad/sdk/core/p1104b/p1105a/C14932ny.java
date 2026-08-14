package com.kwad.sdk.core.p1104b.p1105a;

import com.anythink.core.common.p119f.C4594s;
import com.anythink.network.p221ks.KSATConst;
import com.kwad.components.core.video.p1038a.C13999d;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ny */
/* JADX INFO: loaded from: classes5.dex */
public final class C14932ny implements InterfaceC14990d<C13999d.b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67985a((C13999d.b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67986b((C13999d.b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67985a(C13999d.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.aop = jSONObject.optLong("start_play_duration_ms");
        bVar.aoq = jSONObject.optLong("first_frame_duration_ms");
        bVar.aor = jSONObject.optLong("block_total_duration_ms");
        bVar.videoDuration = jSONObject.optLong("video_duration_ms");
        bVar.anU = jSONObject.optInt("block_times");
        bVar.videoUrl = jSONObject.optString(C4594s.a.f12185b);
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(bVar.videoUrl)) {
            bVar.videoUrl = "";
        }
        bVar.llsid = jSONObject.optLong(KSATConst.KS_LLS_ID);
        bVar.creativeId = jSONObject.optLong("creative_id");
        bVar.authorId = jSONObject.optLong("ad_info_uid");
        bVar.aon = jSONObject.optString("ad_info_user_name");
        if (obj.toString().equals(bVar.aon)) {
            bVar.aon = "";
        }
        bVar.adStyle = jSONObject.optInt("ad_style");
        bVar.aoo = jSONObject.optInt("ad_media_player_type");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67986b(C13999d.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = bVar.aop;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "start_play_duration_ms", j);
        }
        long j2 = bVar.aoq;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "first_frame_duration_ms", j2);
        }
        long j3 = bVar.aor;
        if (j3 != 0) {
            C15548ac.putValue(jSONObject, "block_total_duration_ms", j3);
        }
        long j4 = bVar.videoDuration;
        if (j4 != 0) {
            C15548ac.putValue(jSONObject, "video_duration_ms", j4);
        }
        int i = bVar.anU;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "block_times", i);
        }
        String str = bVar.videoUrl;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, C4594s.a.f12185b, bVar.videoUrl);
        }
        long j5 = bVar.llsid;
        if (j5 != 0) {
            C15548ac.putValue(jSONObject, KSATConst.KS_LLS_ID, j5);
        }
        long j6 = bVar.creativeId;
        if (j6 != 0) {
            C15548ac.putValue(jSONObject, "creative_id", j6);
        }
        long j7 = bVar.authorId;
        if (j7 != 0) {
            C15548ac.putValue(jSONObject, "ad_info_uid", j7);
        }
        String str2 = bVar.aon;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "ad_info_user_name", bVar.aon);
        }
        int i2 = bVar.adStyle;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "ad_style", i2);
        }
        int i3 = bVar.aoo;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "ad_media_player_type", i3);
        }
        return jSONObject;
    }
}
