package com.kwad.sdk.core.p1104b.p1105a;

import com.anythink.china.activity.TransparentActivity;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.monitor.MediaMessageInfo;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.is */
/* JADX INFO: loaded from: classes5.dex */
public final class C14791is implements InterfaceC14990d<MediaMessageInfo> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67703a((MediaMessageInfo) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67704b((MediaMessageInfo) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67703a(MediaMessageInfo mediaMessageInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        mediaMessageInfo.f59697Nq = jSONObject.optString("device_brand");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(mediaMessageInfo.f59697Nq)) {
            mediaMessageInfo.f59697Nq = "";
        }
        mediaMessageInfo.bjd = jSONObject.optString(TransparentActivity.f10214d);
        if (obj.toString().equals(mediaMessageInfo.bjd)) {
            mediaMessageInfo.bjd = "";
        }
        mediaMessageInfo.bje = jSONObject.optString("appid");
        if (obj.toString().equals(mediaMessageInfo.bje)) {
            mediaMessageInfo.bje = "";
        }
        mediaMessageInfo.bjf = jSONObject.optInt("device_os_id");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67704b(MediaMessageInfo mediaMessageInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = mediaMessageInfo.f59697Nq;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "device_brand", mediaMessageInfo.f59697Nq);
        }
        String str2 = mediaMessageInfo.bjd;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, TransparentActivity.f10214d, mediaMessageInfo.bjd);
        }
        String str3 = mediaMessageInfo.bje;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "appid", mediaMessageInfo.bje);
        }
        int i = mediaMessageInfo.bjf;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "device_os_id", i);
        }
        return jSONObject;
    }
}
