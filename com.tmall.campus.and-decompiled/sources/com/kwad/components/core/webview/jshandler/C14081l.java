package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.util.UUID;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C14081l implements InterfaceC15240a {

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.l$a */
    @KsJson
    public static class a extends C15131a {
        public String data;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return AlipayConstant.SSO_ALIPAY_UUID_KEY;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        a aVar = new a();
        aVar.data = UUID.randomUUID().toString();
        interfaceC15242c.mo64925b(aVar);
    }
}
