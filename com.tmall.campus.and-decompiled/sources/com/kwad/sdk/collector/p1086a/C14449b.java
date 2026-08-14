package com.kwad.sdk.collector.p1086a;

import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.C15352i;
import com.kwad.sdk.collector.model.InterfaceC14464e;
import com.kwad.sdk.core.network.AbstractC15084d;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.collector.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14449b extends AbstractC15084d {
    public C14449b(Collection<InterfaceC14464e> collection) {
        putBody("collectData", m66670a(collection));
        putBody("collectType", 1);
        putBody("sdkVersion", BuildConfig.VERSION_NAME);
        putBody("sdkVersionCode", BuildConfig.VERSION_CODE);
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final String getUrl() {
        return C15352i.m69960EV();
    }

    /* JADX INFO: renamed from: a */
    private static JSONArray m66670a(Collection<InterfaceC14464e> collection) {
        JSONArray jSONArray = new JSONArray();
        Iterator<InterfaceC14464e> it = collection.iterator();
        while (it.hasNext()) {
            JSONObject jSONObjectMo66729Ie = it.next().mo66729Ie();
            if (jSONObjectMo66729Ie != null) {
                jSONArray.put(jSONObjectMo66729Ie);
            }
        }
        return jSONArray;
    }
}
