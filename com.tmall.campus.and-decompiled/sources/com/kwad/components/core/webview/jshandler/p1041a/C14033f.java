package com.kwad.components.core.webview.jshandler.p1041a;

import android.content.Context;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.C15628p;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.a.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C14033f implements InterfaceC15240a {
    private final WeakReference<Context> arZ;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.a.f$a */
    @KsJson
    public static class a extends C15131a {
        public String text;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C14033f(Context context) {
        this.arZ = new WeakReference<>(context);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "setClipBoard";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        try {
            Context context = this.arZ.get() != null ? this.arZ.get() : null;
            if (context != null) {
                a aVar = new a();
                aVar.parseJson(new JSONObject(str));
                if (C15628p.m71410a(context, "ksad_landing_page", aVar.text)) {
                    interfaceC15242c.mo64925b(null);
                } else {
                    interfaceC15242c.onError(-1, "写入错误");
                }
            }
        } catch (Throwable unused) {
        }
    }
}
