package com.kwad.components.core.webview.jshandler;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15566au;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.e */
/* JADX INFO: loaded from: classes5.dex */
public class C14074e implements InterfaceC15240a {

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.e$b */
    @KsJson
    public static class b extends C15131a {
        public String packageName;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public String getKey() {
        return "isAppInstalled";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        String strMo65011bC = mo65011bC(str);
        if (TextUtils.isEmpty(strMo65011bC)) {
            return;
        }
        a aVar = new a();
        aVar.apA = m65117bD(strMo65011bC);
        interfaceC15242c.mo64925b(aVar);
    }

    /* JADX INFO: renamed from: bC */
    public String mo65011bC(String str) {
        b bVar = new b();
        try {
            bVar.parseJson(new JSONObject(str));
            return bVar.packageName;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: bD */
    private static boolean m65117bD(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return C15566au.m71035aw(ServiceProvider.getContext(), str);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.e$a */
    public static class a extends C15131a {
        public boolean apA;

        @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, "isInstalled", this.apA);
            return jSONObject;
        }
    }
}
