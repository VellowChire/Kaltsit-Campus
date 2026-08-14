package com.kwad.components.core.webview.tachikoma;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.e */
/* JADX INFO: loaded from: classes5.dex */
public class C14163e implements InterfaceC15240a {

    /* JADX INFO: renamed from: re */
    private InterfaceC15242c f59503re;

    /* JADX INFO: renamed from: b */
    public final void m65232b(final C15131a c15131a) {
        if (this.f59503re != null) {
            C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.tachikoma.e.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C14163e.this.f59503re.mo64925b(c15131a);
                }
            });
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerConvertStatusListener";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.f59503re = interfaceC15242c;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.f59503re = null;
    }
}
