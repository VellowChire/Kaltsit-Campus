package com.kwad.components.core.innerEc.live.p988a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.a.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C13658p extends AbstractC14127w {
    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerHorizontalSwipeListener";
    }

    /* JADX INFO: renamed from: ry */
    public final void m63491ry() {
        m63490aG("left");
    }

    /* JADX INFO: renamed from: rz */
    public final void m63492rz() {
        m63490aG("right");
    }

    /* JADX INFO: renamed from: aG */
    private void m63490aG(String str) {
        a aVar = new a();
        aVar.f58876TO = str;
        mo61228a(aVar);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.a.p$a */
    public static final class a implements InterfaceC14555b {

        /* JADX INFO: renamed from: TO */
        private String f58876TO;

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final void parseJson(@Nullable JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.f58876TO = jSONObject.optString("swipeStatus");
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, "swipeStatus", this.f58876TO);
            return jSONObject;
        }
    }
}
