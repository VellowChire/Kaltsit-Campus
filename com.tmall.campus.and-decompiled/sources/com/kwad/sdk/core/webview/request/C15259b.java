package com.kwad.sdk.core.webview.request;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.core.webview.p1139d.C15251b;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.webview.request.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15259b {

    /* JADX INFO: renamed from: jk */
    private static final Handler f59671jk = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.kwad.sdk.core.webview.request.b$a */
    public interface a {
        @MainThread
        /* JADX INFO: renamed from: a */
        void mo69581a(@NonNull WebCardGetDataResponse webCardGetDataResponse);

        @MainThread
        void onError(int i, String str);
    }

    /* JADX INFO: renamed from: a */
    public final void m69585a(final C15251b.a aVar, @NonNull final a aVar2) {
        new AbstractC15096l<C15258a, WebCardGetDataResponse>() { // from class: com.kwad.sdk.core.webview.request.b.1
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str) {
                return m69587fV(str);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: PN, reason: merged with bridge method [inline-methods] */
            public C15258a createRequest() {
                C15251b.a aVar3 = aVar;
                return new C15258a(aVar3.url, aVar3.method, aVar3.params) { // from class: com.kwad.sdk.core.webview.request.b.1.1
                    @Override // com.kwad.sdk.core.webview.request.C15258a, com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
                    public final String getUrl() {
                        return aVar.url;
                    }
                };
            }

            @NonNull
            /* JADX INFO: renamed from: fV */
            private static WebCardGetDataResponse m69587fV(String str) {
                JSONObject jSONObject = new JSONObject(str);
                WebCardGetDataResponse webCardGetDataResponse = new WebCardGetDataResponse();
                webCardGetDataResponse.parseJson(jSONObject);
                return webCardGetDataResponse;
            }
        }.request(new AbstractC15099o<C15258a, WebCardGetDataResponse>() { // from class: com.kwad.sdk.core.webview.request.b.2
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onError(@NonNull InterfaceC15086f interfaceC15086f, int i, String str) {
                m69590z(i, str);
            }

            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onSuccess(@NonNull InterfaceC15086f interfaceC15086f, @NonNull BaseResultData baseResultData) {
                m69589b((WebCardGetDataResponse) baseResultData);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onStartRequest(@NonNull C15258a c15258a) {
                super.onStartRequest(c15258a);
                C14994c.m68247d("WebCardGetDataRequestManager", "onStartRequest");
                C15259b.f59671jk.post(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.webview.request.b.2.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                    }
                });
            }

            /* JADX INFO: renamed from: b */
            private void m69589b(@NonNull final WebCardGetDataResponse webCardGetDataResponse) {
                C14994c.m68247d("WebCardGetDataRequestManager", "onSuccess");
                C15259b.f59671jk.post(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.webview.request.b.2.2
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        aVar2.mo69581a(webCardGetDataResponse);
                    }
                });
            }

            /* JADX INFO: renamed from: z */
            private void m69590z(final int i, final String str) {
                C14994c.m68247d("WebCardGetDataRequestManager", "onError errorCode=" + i + " errorMsg=" + str);
                C15259b.f59671jk.post(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.webview.request.b.2.3
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        aVar2.onError(i, str);
                    }
                });
            }
        });
    }
}
