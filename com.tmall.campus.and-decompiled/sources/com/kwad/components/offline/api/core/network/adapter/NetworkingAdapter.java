package com.kwad.components.offline.api.core.network.adapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.offline.api.core.network.IOfflineCompoRequest;
import com.kwad.components.offline.api.core.network.OfflineCompoNetworking;
import com.kwad.components.offline.api.core.network.model.CommonOfflineCompoResultData;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.C15081c;
import com.kwad.sdk.internal.api.SceneImpl;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class NetworkingAdapter<R extends IOfflineCompoRequest, T extends CommonOfflineCompoResultData> extends AbstractC15096l<RequestAdapter<R>, ResultDataAdapter<T>> {
    private final OfflineCompoNetworking<R, T> mOfflineCompoNetworking;

    public NetworkingAdapter(@NonNull OfflineCompoNetworking<R, T> offlineCompoNetworking) {
        this.mOfflineCompoNetworking = offlineCompoNetworking;
    }

    @Override // com.kwad.sdk.core.network.AbstractC15071a
    @NonNull
    public RequestAdapter<R> createRequest() {
        final R rCreateRequest = this.mOfflineCompoNetworking.createRequest();
        return (RequestAdapter<R>) new RequestAdapter<R>() { // from class: com.kwad.components.offline.api.core.network.adapter.NetworkingAdapter.1
            @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
            @Nullable
            public SceneImpl getScene() {
                return null;
            }

            @Override // com.kwad.components.offline.api.core.network.adapter.RequestAdapter
            public R getOfflineCompoRequest() {
                return (R) rCreateRequest;
            }

            @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
            public String getUrl() {
                return rCreateRequest.getUrl();
            }

            @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
            public Map<String, String> getHeader() {
                return rCreateRequest.getHeader();
            }

            @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
            public JSONObject getBody() {
                return rCreateRequest.getBody();
            }

            @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
            public Map<String, String> getBodyMap() {
                return rCreateRequest.getBodyMap();
            }

            @Override // com.kwad.sdk.core.network.AbstractC15076b
            public String getRequestHost() {
                return rCreateRequest.getRequestHost();
            }

            @Override // com.kwad.sdk.core.network.AbstractC15076b
            public boolean encryptDisable() {
                return rCreateRequest.encryptDisable();
            }
        };
    }

    @Override // com.kwad.sdk.core.network.AbstractC15096l
    @NonNull
    public ResultDataAdapter<T> parseData(String str) {
        return new ResultDataAdapter<>(this.mOfflineCompoNetworking.parseData(str));
    }

    @Override // com.kwad.sdk.core.network.AbstractC15096l
    public boolean isPostByJson() {
        return this.mOfflineCompoNetworking.isPostByJson();
    }

    @Override // com.kwad.sdk.core.network.AbstractC15096l
    public boolean enableMonitorReport() {
        return this.mOfflineCompoNetworking.enableMonitorReport();
    }

    @Override // com.kwad.sdk.core.network.AbstractC15096l, com.kwad.sdk.core.network.AbstractC15071a
    public void onResponse(RequestAdapter<R> requestAdapter, C15081c c15081c) {
        super.onResponse(requestAdapter, c15081c);
        this.mOfflineCompoNetworking.onResponse(requestAdapter.getOfflineCompoRequest(), c15081c);
    }
}
