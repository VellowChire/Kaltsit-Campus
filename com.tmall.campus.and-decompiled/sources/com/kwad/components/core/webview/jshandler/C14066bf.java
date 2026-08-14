package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.bf */
/* JADX INFO: loaded from: classes5.dex */
public final class C14066bf implements InterfaceC15240a {
    private InterfaceC15242c apx;

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "rewardTaskStatus";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.apx = interfaceC15242c;
    }

    /* JADX INFO: renamed from: aj */
    public final void m65106aj(boolean z) {
        if (this.apx == null) {
            C14994c.m68247d("WebCardRewardTaskStatusHandler", "notifyTaskStatus , status:" + (z ? 1 : 0));
        } else {
            this.apx.mo64925b(new a(z ? 1 : 0));
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.bf$a */
    @KsJson
    public static class a extends C15131a {
        public int arI;

        public a(int i) {
            this.arI = i;
        }
    }
}
