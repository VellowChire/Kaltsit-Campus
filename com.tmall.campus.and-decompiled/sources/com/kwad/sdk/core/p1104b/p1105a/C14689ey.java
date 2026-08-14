package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.feed.monitor.FeedErrorInfo;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ey */
/* JADX INFO: loaded from: classes5.dex */
public final class C14689ey implements InterfaceC14990d<FeedErrorInfo> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67505a((FeedErrorInfo) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67506b((FeedErrorInfo) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67505a(FeedErrorInfo feedErrorInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        feedErrorInfo.materialType = jSONObject.optLong("material_type");
        feedErrorInfo.width = jSONObject.optLong("width");
        feedErrorInfo.feedType = jSONObject.optLong("feed_type");
        feedErrorInfo.errorType = jSONObject.optLong("error_type");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67506b(FeedErrorInfo feedErrorInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = feedErrorInfo.materialType;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "material_type", j);
        }
        long j2 = feedErrorInfo.width;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "width", j2);
        }
        long j3 = feedErrorInfo.feedType;
        if (j3 != 0) {
            C15548ac.putValue(jSONObject, "feed_type", j3);
        }
        long j4 = feedErrorInfo.errorType;
        if (j4 != 0) {
            C15548ac.putValue(jSONObject, "error_type", j4);
        }
        return jSONObject;
    }
}
