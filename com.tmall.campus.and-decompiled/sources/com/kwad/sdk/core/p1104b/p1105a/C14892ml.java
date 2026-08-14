package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.splashscreen.local.SplashSkipViewModel;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ml */
/* JADX INFO: loaded from: classes5.dex */
public final class C14892ml implements InterfaceC14990d<SplashSkipViewModel> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67905a((SplashSkipViewModel) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67906b((SplashSkipViewModel) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67905a(SplashSkipViewModel splashSkipViewModel, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        splashSkipViewModel.skipSecond = jSONObject.optInt("skipSecond");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67906b(SplashSkipViewModel splashSkipViewModel, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = splashSkipViewModel.skipSecond;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "skipSecond", i);
        }
        return jSONObject;
    }
}
