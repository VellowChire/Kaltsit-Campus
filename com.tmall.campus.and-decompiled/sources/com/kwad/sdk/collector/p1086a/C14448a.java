package com.kwad.sdk.collector.p1086a;

import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.C15352i;
import com.kwad.sdk.core.network.AbstractC15084d;
import com.kwad.sdk.utils.C15548ac;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.collector.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14448a extends AbstractC15084d {
    private a aJh;

    public C14448a(List<String> list) {
        a aVar = new a(list);
        this.aJh = aVar;
        putBody("targetAppInfo", aVar.toJson());
        putBody("sdkVersion", BuildConfig.VERSION_NAME);
        putBody("sdkVersionCode", BuildConfig.VERSION_CODE);
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final String getUrl() {
        return C15352i.m69959EU();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.collector.a.a$a */
    public static class a {
        private List<String> aJi;

        public a(List<String> list) {
            this.aJi = list;
        }

        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, "packageName", this.aJi);
            return jSONObject;
        }
    }
}
