package com.kwad.components.core.webview.tachikoma.p1043b;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.u */
/* JADX INFO: loaded from: classes5.dex */
public final class C14125u implements InterfaceC15240a {
    private a atV;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.u$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo62436a(b bVar);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.u$b */
    @KsJson
    public static class b extends C15131a {
        public int errorCode;
        public String errorMsg;
        public int status;
    }

    /* JADX INFO: renamed from: a */
    public final void m65187a(a aVar) {
        this.atV = aVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "splashShowStatus";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        if (this.atV != null) {
            b bVar = new b();
            try {
                try {
                    bVar.parseJson(new JSONObject(str));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            } finally {
                this.atV.mo62436a(bVar);
            }
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.atV = null;
    }
}
