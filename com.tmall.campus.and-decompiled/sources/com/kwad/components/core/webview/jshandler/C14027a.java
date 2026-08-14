package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14027a implements InterfaceC15240a {
    private b app;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.a$a */
    @KsJson
    public static class a extends C15131a {

        /* JADX INFO: renamed from: PC */
        public String f59432PC;
        public String aps;
        public String apt;
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.a$b */
    public interface b {
        /* JADX INFO: renamed from: c */
        void mo65010c(a aVar);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.a$c */
    @KsJson
    public static class c extends C15131a {
        public int apu;
        public long apv;
        public boolean apw;
        public int errorCode;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C14027a(b bVar) {
        this.app = bVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "adOutCallback";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        try {
            a aVar = new a();
            aVar.parseJson(new JSONObject(str));
            m65009b(aVar);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private void m65009b(final a aVar) {
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.a.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (C14027a.this.app != null) {
                    C14027a.this.app.mo65010c(aVar);
                }
            }
        });
    }
}
