package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15250b;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.aa */
/* JADX INFO: loaded from: classes5.dex */
public final class C14034aa implements InterfaceC15240a {
    private Handler aqd = new Handler(Looper.getMainLooper());

    @Nullable
    private InterfaceC15242c aqe;
    private InterfaceC15250b mWebCardCloseListener;

    public C14034aa(InterfaceC15250b interfaceC15250b) {
        this.mWebCardCloseListener = interfaceC15250b;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "close";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.aqe = interfaceC15242c;
        final WebCloseStatus webCloseStatus = new WebCloseStatus();
        try {
            webCloseStatus.parseJson(new JSONObject(str));
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
        this.aqd.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.aa.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14034aa.this.m65023c(webCloseStatus);
                if (C14034aa.this.aqe != null) {
                    C14034aa.this.aqe.mo64925b(null);
                }
            }
        });
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.mWebCardCloseListener = null;
        this.aqe = null;
        this.aqd.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m65023c(WebCloseStatus webCloseStatus) {
        InterfaceC15250b interfaceC15250b = this.mWebCardCloseListener;
        if (interfaceC15250b != null) {
            interfaceC15250b.mo64152b(webCloseStatus);
        }
    }
}
