package com.kwad.components.p890ad.reward;

import android.text.TextUtils;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.sdk.C15352i;
import com.kwad.sdk.core.network.AbstractC15084d;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13288f extends AbstractC15084d {
    public C13288f(AdTemplate adTemplate) {
        putBody("callbackUrlInfo", C15132a.m68870bZ(C15136e.m69168eO(adTemplate)));
        ImpInfo impInfo = new ImpInfo(adTemplate.mAdScene);
        JSONArray jSONArray = new JSONArray();
        C15548ac.m70814a(jSONArray, impInfo.toJson());
        putBody("impInfo", jSONArray);
        try {
            String strM68927ca = C15132a.m68927ca(C15136e.m69168eO(adTemplate));
            if (TextUtils.isEmpty(strM68927ca)) {
                return;
            }
            putBody("serverExt", new JSONObject(strM68927ca));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final String getUrl() {
        return C15352i.m69957ES();
    }
}
