package com.kwad.components.core.request;

import android.text.TextUtils;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.sdk.C15352i;
import com.kwad.sdk.core.network.AbstractC15084d;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.request.m */
/* JADX INFO: loaded from: classes5.dex */
public final class C13950m extends AbstractC15084d {
    public C13950m(AdTemplate adTemplate) {
        String strM68870bZ = C15132a.m68870bZ(C15136e.m69168eO(adTemplate));
        try {
            String strM68927ca = C15132a.m68927ca(C15136e.m69168eO(adTemplate));
            String strM68928cb = C15132a.m68928cb(C15136e.m69168eO(adTemplate));
            if (!TextUtils.isEmpty(strM68928cb)) {
                putBody("adExt", strM68928cb);
            }
            if (!TextUtils.isEmpty(strM68927ca)) {
                putBody("serverExt", new JSONObject(strM68927ca));
            }
            if (!TextUtils.isEmpty(strM68870bZ) && strM68870bZ != null) {
                putBody("callbackUrlInfo", new JSONObject(strM68870bZ).toString());
            }
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
        ImpInfo impInfo = new ImpInfo(adTemplate.mAdScene);
        JSONArray jSONArray = new JSONArray();
        C15548ac.m70814a(jSONArray, impInfo.toJson());
        putBody("impInfo", jSONArray);
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final String getUrl() {
        return C15352i.m69962EX();
    }
}
