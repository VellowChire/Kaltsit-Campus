package com.kwad.components.core.webview.jshandler;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.crash.C15262b;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15551af;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C14086q implements InterfaceC15240a {
    private BroadcastReceiver apK;

    /* JADX INFO: renamed from: re */
    private InterfaceC15242c f59481re;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.q$a */
    @KsJson
    public static class a extends C15131a {
        public String message;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "onMessage";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.f59481re = interfaceC15242c;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("ksad_webView_local_broadcast");
        try {
            if (this.apK != null) {
                C15551af.m70832dj(ServiceProvider.getContext()).unregisterReceiver(this.apK);
                this.apK = null;
            }
            this.apK = new BroadcastReceiver() { // from class: com.kwad.components.core.webview.jshandler.q.1
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    String stringExtra = intent.getStringExtra("data");
                    if (TextUtils.isEmpty(stringExtra)) {
                        return;
                    }
                    a aVar = new a();
                    aVar.message = stringExtra;
                    C14086q.this.f59481re.mo64925b(aVar);
                }
            };
            C15551af.m70832dj(ServiceProvider.getContext()).m70834a(this.apK, intentFilter);
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
        interfaceC15242c.mo64925b(null);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        try {
            if (this.apK != null) {
                C15551af.m70832dj(ServiceProvider.getContext()).unregisterReceiver(this.apK);
                this.apK = null;
            }
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }
}
