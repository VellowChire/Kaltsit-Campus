package com.kwad.components.p890ad.p891a;

import com.kwad.components.offline.api.BuildConfig;
import com.kwad.framework.p1060a.C14250a;
import com.kwad.sdk.C15352i;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.network.AbstractC15076b;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.kwad.components.ad.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13019b extends AbstractC15076b {
    public C13019b(String str, List<String> list) {
        putBody("adxId", str);
        putBody("materialIds", new JSONArray((Collection<?>) list));
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final String getUrl() {
        return C15352i.m69954EP();
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b
    public final void buildBaseHeader() {
        if (C14250a.f59543pe.booleanValue()) {
            C14513d.m67002f(DevelopMangerComponents.class);
            addHeader("trace-context", "{\"laneId\":\"STAGING.online.u\"}");
        }
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b
    public final void buildBaseBody() {
        putBody(ProtocolConst.KEY_PROTOCOL_VERSION, "2.0");
        putBody("SDKVersion", BuildConfig.VERSION_NAME);
        putBody("SDKVersionCode", BuildConfig.VERSION_CODE);
        putBody("sdkApiVersion", ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersion());
        putBody("sdkApiVersionCode", ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersionCode());
        putBody("sdkType", 1);
    }
}
