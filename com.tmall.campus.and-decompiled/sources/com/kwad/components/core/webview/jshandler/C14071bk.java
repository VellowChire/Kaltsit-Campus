package com.kwad.components.core.webview.jshandler;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.core.page.C13846a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.bk */
/* JADX INFO: loaded from: classes5.dex */
public class C14071bk implements InterfaceC15240a {
    private a arW;
    private AdTemplate mAdTemplate;
    protected Context mContext;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.bk$a */
    public interface a {
        /* JADX INFO: renamed from: eT */
        boolean mo60322eT();
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C14071bk(Context context, AdTemplate adTemplate) {
        this.mContext = C15668m.wrapContextIfNeed(context);
        this.mAdTemplate = adTemplate;
    }

    /* JADX INFO: renamed from: a */
    public final void m65113a(a aVar) {
        this.arW = aVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "showPlayable";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        a aVar = this.arW;
        boolean zMo60322eT = aVar != null ? aVar.mo60322eT() : true;
        C14994c.m68247d("WebShowPlayableHandler", "handleJsCall launch AdPlayableActivityProxy : " + zMo60322eT);
        if (zMo60322eT) {
            C13846a.launch(this.mContext, this.mAdTemplate);
        }
    }
}
