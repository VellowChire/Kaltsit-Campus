package com.kwad.components.core.innerEc.live.p988a;

import com.kwad.components.core.innerEc.live.base.InterfaceC13679f;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.LiveDetailReward;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.service.ServiceProvider;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.a.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C13652j implements InterfaceC15240a {

    /* JADX INFO: renamed from: TF */
    private InterfaceC13679f f58866TF;

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C13652j(InterfaceC13679f interfaceC13679f) {
        this.f58866TF = interfaceC13679f;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final String getKey() {
        return "liveRewardCallback";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, InterfaceC15242c interfaceC15242c) {
        try {
            C14994c.m68247d("JsHandlerLiveTask", "handleJsCall: " + str);
            LiveDetailReward liveDetailReward = new LiveDetailReward();
            liveDetailReward.parseJson(new JSONObject(str));
            InterfaceC13679f interfaceC13679f = this.f58866TF;
            if (interfaceC13679f != null) {
                interfaceC13679f.mo61743b(liveDetailReward);
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
