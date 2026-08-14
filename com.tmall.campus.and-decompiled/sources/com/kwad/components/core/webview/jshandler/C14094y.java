package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.y */
/* JADX INFO: loaded from: classes5.dex */
public final class C14094y implements InterfaceC15240a {
    private List<AdTemplate> apT;

    /* JADX INFO: renamed from: fi */
    private C15229b f59484fi;

    /* JADX INFO: renamed from: st */
    private b f59485st;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.y$a */
    @KsJson
    public static class a extends C15131a {
        public long creativeId = -1;
        public int adStyle = -1;
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.y$b */
    public interface b {
        /* JADX INFO: renamed from: aa */
        void mo61196aa(AdTemplate adTemplate);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C14094y(List<AdTemplate> list) {
        this.apT = list;
    }

    public C14094y(C15229b c15229b) {
        this.f59484fi = c15229b;
    }

    /* JADX INFO: renamed from: a */
    public final void m65139a(b bVar) {
        this.f59485st = bVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "adImpression";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        try {
            a aVar = new a();
            aVar.parseJson(new JSONObject(str));
            AdTemplate adTemplateM69157a = C15136e.m69157a(m65138yt(), aVar.creativeId, aVar.adStyle);
            b bVar = this.f59485st;
            if (bVar != null) {
                bVar.mo61196aa(adTemplateM69157a);
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: yt */
    private List<AdTemplate> m65138yt() {
        List<AdTemplate> list = this.apT;
        if (list != null) {
            return list;
        }
        C15229b c15229b = this.f59484fi;
        if (c15229b != null) {
            return c15229b.m69500Pu();
        }
        return null;
    }
}
