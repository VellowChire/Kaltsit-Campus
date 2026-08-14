package com.kwad.components.core.webview.jshandler;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.components.core.webview.jshandler.C14090u;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15554ai;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C14080k implements InterfaceC15240a {
    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "getStorageItem";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        if (!TextUtils.isEmpty(str)) {
            String strM65126bE = m65126bE(str);
            C14090u.a aVar = new C14090u.a();
            aVar.value = strM65126bE;
            interfaceC15242c.mo64925b(aVar);
            return;
        }
        interfaceC15242c.onError(-1, "data is empty");
    }

    /* JADX INFO: renamed from: bE */
    private static String m65126bE(String str) {
        C14090u.a aVar = new C14090u.a();
        try {
            aVar.parseJson(new JSONObject(str));
        } catch (JSONException unused) {
        }
        return TextUtils.isEmpty(aVar.key) ? "" : C15554ai.m70923b(ServiceProvider.getContext(), "ksadsdk_js_storage_cache_name", aVar.key, "");
    }
}
