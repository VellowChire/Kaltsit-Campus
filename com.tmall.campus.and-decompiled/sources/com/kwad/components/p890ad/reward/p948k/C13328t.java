package com.kwad.components.p890ad.reward.p948k;

import android.content.Context;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.presenter.C13403f;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k.t */
/* JADX INFO: loaded from: classes5.dex */
public final class C13328t implements InterfaceC15240a {

    /* JADX INFO: renamed from: Ch */
    private C13290g f56791Ch;
    private AdTemplate mAdTemplate;
    private Context mContext;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.k.t$a */
    @KsJson
    public static class a extends C15131a {

        /* JADX INFO: renamed from: Ci */
        public boolean f56792Ci;
    }

    public C13328t(Context context, C13290g c13290g) {
        this.mContext = context;
        this.mAdTemplate = c13290g.mAdTemplate;
        this.f56791Ch = c13290g;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "showLandingPage";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            a aVar = new a();
            aVar.parseJson(jSONObject);
            m61227a(aVar);
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m61227a(a aVar) {
        if (aVar.f56792Ci) {
            C13403f.m61690r(this.f56791Ch);
        } else {
            AdWebViewActivityProxy.launch(this.mContext, this.mAdTemplate);
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.f56791Ch = null;
        this.mContext = null;
        this.mAdTemplate = null;
    }
}
