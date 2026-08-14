package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.kwad.components.core.webview.tachikoma.p1044c.C14155y;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.x */
/* JADX INFO: loaded from: classes5.dex */
public class C14093x implements InterfaceC15240a {
    /* JADX INFO: renamed from: a */
    public void mo59962a(C14155y c14155y) {
    }

    /* JADX INFO: renamed from: b */
    public void mo59963b(C14155y c14155y) {
    }

    /* JADX INFO: renamed from: c */
    public void mo59964c(C14155y c14155y) {
    }

    /* JADX INFO: renamed from: d */
    public void mo60323d(C14155y c14155y) {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "updateVideoPlayStatus";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        final C14155y c14155y = new C14155y();
        try {
            c14155y.parseJson(new JSONObject(str));
        } catch (JSONException e) {
            C14994c.printStackTrace(e);
        }
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.x.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (c14155y.m65193zr()) {
                    C14093x.this.mo59963b(c14155y);
                    return;
                }
                if (c14155y.m65195zt()) {
                    C14093x.this.mo60323d(c14155y);
                } else if (c14155y.m65194zs()) {
                    C14093x.this.mo59964c(c14155y);
                } else if (c14155y.isFailed()) {
                    C14093x.this.mo59962a(c14155y);
                }
            }
        });
    }
}
