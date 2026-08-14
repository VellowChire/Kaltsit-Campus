package com.kwad.components.core.request;

import com.kwad.sdk.C15352i;
import com.kwad.sdk.core.network.AbstractC15084d;
import com.kwad.sdk.core.request.model.C15126c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15554ai;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.request.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C13944g extends AbstractC15084d {
    public C13944g() {
        try {
            JSONArray jSONArray = new JSONArray();
            C15548ac.m70814a(jSONArray, new JSONObject());
            putBody("impInfo", jSONArray);
            putBody("appTag", C15554ai.m70878Vo());
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final String getUrl() {
        return C15352i.m69956ER();
    }

    @Override // com.kwad.sdk.core.network.AbstractC15084d
    public final void buildBaseBodyWithPrivateInfo() {
        try {
            putBody("geoInfo", C15126c.m68762Ns());
            putBody("kGeoInfo", ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70119Fz());
        } catch (Throwable th) {
            reportSdkCaughtException(th);
        }
    }
}
