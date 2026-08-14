package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.proxy.launchdialog.C13927e;
import com.kwad.components.core.proxy.launchdialog.InterfaceC13924b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14072c implements InterfaceC15240a {

    @Nullable
    private InterfaceC15242c apx;
    private InterfaceC13924b apy = m65116ys();

    /* JADX INFO: renamed from: fi */
    private final C15229b f59473fi;

    public C14072c(C15229b c15229b) {
        this.f59473fi = c15229b;
        C13927e.m64580vJ().m64581a(this.apy);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "dpInterceptPopupListener";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.apx = interfaceC15242c;
    }

    /* JADX INFO: renamed from: ys */
    private InterfaceC13924b m65116ys() {
        return new InterfaceC13924b() { // from class: com.kwad.components.core.webview.jshandler.c.1
            @Override // com.kwad.components.core.proxy.launchdialog.InterfaceC13924b
            /* JADX INFO: renamed from: b */
            public final void mo64555b(long j, int i) {
                try {
                    String strValueOf = String.valueOf(j);
                    AdTemplate adTemplateM69503dU = C14072c.this.f59473fi.m69503dU(strValueOf);
                    if (C14072c.this.apx == null || adTemplateM69503dU == null) {
                        return;
                    }
                    a aVar = new a();
                    aVar.status = i;
                    aVar.f59474PC = strValueOf;
                    C14072c.this.apx.mo64925b(aVar);
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        };
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.apx = null;
        C13927e.m64580vJ().m64582b(this.apy);
        this.apy = null;
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.c$a */
    public static final class a implements InterfaceC14555b {

        /* JADX INFO: renamed from: PC */
        String f59474PC;
        int status;

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final void parseJson(@Nullable JSONObject jSONObject) {
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, "status", this.status);
            C15548ac.putValue(jSONObject, "creativeId", this.f59474PC);
            return jSONObject;
        }
    }
}
