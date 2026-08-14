package com.kwad.components.core.webview.tachikoma.p1043b;

import androidx.annotation.NonNull;
import com.kwad.components.core.webview.tachikoma.p1044c.C14150t;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.taobao.login4android.constants.LoginConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.s */
/* JADX INFO: loaded from: classes5.dex */
public final class C14123s implements InterfaceC15240a {
    private a atT;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.s$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo64962a(C14150t c14150t);
    }

    /* JADX INFO: renamed from: a */
    public final void m65184a(a aVar) {
        this.atT = aVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return LoginConstants.SHOW_TOAST;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        if (this.atT != null) {
            C14150t c14150t = new C14150t();
            try {
                c14150t.parseJson(new JSONObject(str));
                this.atT.mo64962a(c14150t);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.atT = null;
    }
}
