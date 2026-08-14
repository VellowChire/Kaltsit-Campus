package com.kwad.components.core.webview.jshandler;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.bg */
/* JADX INFO: loaded from: classes5.dex */
public final class C14067bg implements InterfaceC15240a {

    @Nullable
    private InterfaceC15242c aqe;
    private b arJ;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.bg$a */
    @KsJson
    public static final class a extends C15131a implements InterfaceC14555b {
        public int visibility;
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.bg$b */
    public interface b {
        @MainThread
        /* JADX INFO: renamed from: a */
        void mo64279a(a aVar);
    }

    public C14067bg(b bVar) {
        this.arJ = bVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "setHeaderBar";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.aqe = interfaceC15242c;
        final a aVar = new a();
        try {
            aVar.parseJson(new JSONObject(str));
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.bg.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14067bg.this.m65109b(aVar);
                if (C14067bg.this.aqe != null) {
                    C14067bg.this.aqe.mo64925b(null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m65109b(a aVar) {
        b bVar = this.arJ;
        if (bVar != null) {
            bVar.mo64279a(aVar);
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.arJ = null;
        this.aqe = null;
    }
}
