package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.az */
/* JADX INFO: loaded from: classes5.dex */
public final class C14059az extends AbstractC14127w {
    private boolean arv;

    public C14059az() {
        this(false);
    }

    private C14059az(boolean z) {
        this.arv = false;
    }

    /* JADX INFO: renamed from: bm */
    public final void m65088bm(boolean z) {
        this.arv = true;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerLifecycleListener";
    }

    /* JADX INFO: renamed from: yx */
    public final void m65092yx() {
        m65087aG("showStart");
    }

    /* JADX INFO: renamed from: yy */
    public final void m65093yy() {
        m65087aG("showEnd");
    }

    /* JADX INFO: renamed from: yz */
    public final void m65094yz() {
        m65087aG("hideStart");
    }

    /* JADX INFO: renamed from: yA */
    public final void m65089yA() {
        m65087aG("hideEnd");
    }

    /* JADX INFO: renamed from: yB */
    public final void m65090yB() {
        m65087aG("pageVisiable");
    }

    /* JADX INFO: renamed from: yC */
    public final void m65091yC() {
        m65087aG("pageInvisiable");
    }

    /* JADX INFO: renamed from: aG */
    private void m65087aG(String str) {
        a aVar = new a();
        aVar.arw = str;
        mo61228a(aVar);
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w
    /* JADX INFO: renamed from: a */
    public final void mo61228a(InterfaceC14555b interfaceC14555b) {
        if (this.arv) {
            InterfaceC15242c interfaceC15242c = this.atX;
            if (interfaceC15242c != null) {
                interfaceC15242c.mo64925b(interfaceC14555b);
                return;
            } else {
                this.atY.add(interfaceC14555b);
                return;
            }
        }
        super.mo61228a(interfaceC14555b);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.az$a */
    public static final class a implements InterfaceC14555b {
        private String arw;

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final void parseJson(@Nullable JSONObject jSONObject) {
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, "lifeStatus", this.arw);
            return jSONObject;
        }
    }
}
