package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1134b.p1137c.C15237b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.as */
/* JADX INFO: loaded from: classes5.dex */
public final class C14052as implements InterfaceC15240a {
    private Handler aqd = new Handler(Looper.getMainLooper());
    private InterfaceC15242c aqe;

    /* JADX INFO: renamed from: fo */
    private b f59461fo;
    private String mUrl;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.as$b */
    public interface b {
        @MainThread
        /* JADX INFO: renamed from: a */
        void mo59366a(a aVar);
    }

    @Deprecated
    public C14052as(b bVar) {
        this.f59461fo = bVar;
    }

    public C14052as(b bVar, String str) {
        this.f59461fo = bVar;
        this.mUrl = str;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "pageStatus";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.aqe = interfaceC15242c;
        try {
            final a aVar = new a();
            aVar.parseJson(new JSONObject(str));
            this.aqd.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.as.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C14052as.this.m65076b(aVar);
                    if (C14052as.this.aqe != null) {
                        C14052as.this.aqe.mo64925b(null);
                    }
                }
            });
        } catch (JSONException e) {
            C14994c.m68249e("WebCardPageStatusHandler", "handleJsCall error: " + e);
            C15237b.m69565aj(this.mUrl, e.getMessage());
            interfaceC15242c.onError(-1, e.getMessage());
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.f59461fo = null;
        this.aqe = null;
        this.aqd.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m65076b(a aVar) {
        b bVar = this.f59461fo;
        if (bVar != null) {
            bVar.mo59366a(aVar);
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.as$a */
    @KsJson
    public static final class a extends C15131a {
        public String errorMsg;
        public int status;

        public final boolean isSuccess() {
            return this.status == 1;
        }
    }
}
