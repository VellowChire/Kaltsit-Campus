package com.kwad.components.p890ad.reward.p948k;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C13316h implements InterfaceC15240a {

    /* JADX INFO: renamed from: Ca */
    private a f56779Ca;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.k.h$a */
    public interface a {
        /* JADX INFO: renamed from: ap */
        void mo61211ap(int i);
    }

    public C13316h(a aVar) {
        this.f56779Ca = aVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "hasReward";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        int iOptInt;
        if (this.f56779Ca != null) {
            try {
                iOptInt = new JSONObject(str).optInt("severCheckResult");
            } catch (JSONException e) {
                e.printStackTrace();
                iOptInt = 0;
            }
            this.f56779Ca.mo61211ap(iOptInt);
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.f56779Ca = null;
    }
}
