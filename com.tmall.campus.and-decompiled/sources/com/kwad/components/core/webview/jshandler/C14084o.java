package com.kwad.components.core.webview.jshandler;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.download.C15003a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C14084o implements InterfaceC15240a {
    C15229b apJ;

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C14084o(C15229b c15229b) {
        this.apJ = c15229b;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "cancelAppDownload";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        try {
            a aVar = new a();
            aVar.parseJson(new JSONObject(str));
            String str2 = aVar.url;
            if (TextUtils.isEmpty(str2)) {
                interfaceC15242c.onError(-1, "no download url specified");
            } else {
                C15003a.m68352ew(str2);
                interfaceC15242c.mo64925b(null);
            }
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            interfaceC15242c.onError(-1, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.o$a */
    public static class a implements InterfaceC14555b {
        public String url;

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final void parseJson(@Nullable JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.url = jSONObject.optString("url");
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, "url", this.url);
            return jSONObject;
        }
    }
}
