package com.kwad.components.core.webview.tachikoma.p1043b;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C14109e extends AbstractC14127w {
    private final b atJ;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.e$b */
    public interface b {
        @MainThread
        /* JADX INFO: renamed from: ky */
        int mo61837ky();
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C14109e(b bVar) {
        this.atJ = bVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "getBottomLimitHeight";
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        a aVar = new a((byte) 0);
        b bVar = this.atJ;
        if (bVar != null) {
            aVar.height = bVar.mo61837ky();
            interfaceC15242c.mo64925b(aVar);
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.e$a */
    public static class a implements InterfaceC14555b {
        public int height;

        private a() {
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final void parseJson(@Nullable JSONObject jSONObject) {
        }

        public /* synthetic */ a(byte b) {
            this();
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, "height", this.height);
            return jSONObject;
        }
    }
}
