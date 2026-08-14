package com.kwad.components.core.webview.tachikoma.p1043b;

import androidx.annotation.NonNull;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14106b implements InterfaceC15240a {
    protected final C15229b apJ;
    private AdTemplate mAdTemplate;

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "activityMiddlePageConvert";
    }

    public C14106b(@NonNull C15229b c15229b, @NonNull AdTemplate adTemplate) {
        this.apJ = c15229b;
        this.mAdTemplate = adTemplate;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            AdTemplate adTemplate = new AdTemplate();
            if (jSONObject.has("adTemplate")) {
                adTemplate.parseJson(new JSONObject(jSONObject.getString("adTemplate")));
            }
            if (adTemplate.adInfoList.size() != 0) {
                m65172bk(adTemplate);
            } else {
                m65172bk(this.mAdTemplate);
            }
            interfaceC15242c.mo64925b(null);
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }

    /* JADX INFO: renamed from: bk */
    private void m65172bk(AdTemplate adTemplate) {
        adTemplate.mIsForceJumpLandingPage = true;
        C13606a.m63178a(new C13606a.a(this.apJ.adW.getContext()).m63206aJ(adTemplate).m63210aN(1).m63220ar(true).m63217ap(true).m63223au(false));
    }
}
