package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ae */
/* JADX INFO: loaded from: classes5.dex */
public final class C14038ae implements InterfaceC15240a {
    protected final C15229b apJ;
    protected c aqn;

    /* JADX INFO: renamed from: qF */
    private d f59442qF;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ae$b */
    public static class b extends a {
        public d aqp;
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ae$c */
    public interface c {
        /* JADX INFO: renamed from: c */
        void mo64961c(a aVar);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ae$d */
    public interface d {
        /* JADX INFO: renamed from: u */
        void mo65033u(int i, int i2);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C14038ae(C15229b c15229b) {
        this.apJ = c15229b;
    }

    /* JADX INFO: renamed from: a */
    public final void m65032a(c cVar) {
        this.aqn = cVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull final InterfaceC15242c interfaceC15242c) {
        b bVar = new b();
        if (this.f59442qF == null) {
            this.f59442qF = new d() { // from class: com.kwad.components.core.webview.jshandler.ae.1
                @Override // com.kwad.components.core.webview.jshandler.C14038ae.d
                /* JADX INFO: renamed from: u */
                public final void mo65033u(int i, int i2) {
                    a aVar = new a();
                    aVar.width = i;
                    aVar.height = i2;
                    interfaceC15242c.mo64925b(aVar);
                }
            };
        }
        bVar.aqp = this.f59442qF;
        a aVar = new a();
        c cVar = this.aqn;
        if (cVar != null) {
            cVar.mo64961c(bVar);
            aVar.height = bVar.height;
            aVar.width = bVar.width;
        } else {
            aVar.width = this.apJ.adW.getWidth();
            aVar.height = this.apJ.adW.getHeight();
        }
        interfaceC15242c.mo64925b(aVar);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "getContainerLimit";
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ae$a */
    public static class a implements InterfaceC14555b {
        public int height;
        public int width;

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public void parseJson(@Nullable JSONObject jSONObject) {
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, "width", this.width);
            C15548ac.putValue(jSONObject, "height", this.height);
            return jSONObject;
        }
    }
}
