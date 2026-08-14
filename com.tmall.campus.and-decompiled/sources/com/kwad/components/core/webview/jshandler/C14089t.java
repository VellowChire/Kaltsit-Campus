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

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.t */
/* JADX INFO: loaded from: classes5.dex */
public final class C14089t implements InterfaceC15240a {
    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "removeStorageItem";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        if (!TextUtils.isEmpty(str)) {
            if (m65136bF(str)) {
                interfaceC15242c.mo64925b(null);
                return;
            } else {
                interfaceC15242c.onError(-1, "");
                return;
            }
        }
        interfaceC15242c.onError(-1, "data is empty");
    }

    /* JADX INFO: renamed from: bF */
    private static boolean m65136bF(String str) {
        C14090u.a aVar = new C14090u.a();
        try {
            aVar.parseJson(new JSONObject(str));
        } catch (JSONException unused) {
        }
        if (TextUtils.isEmpty(aVar.key)) {
            return false;
        }
        C15554ai.m70950h(ServiceProvider.getContext(), "ksadsdk_js_storage_cache_name", aVar.key);
        return true;
    }
}
