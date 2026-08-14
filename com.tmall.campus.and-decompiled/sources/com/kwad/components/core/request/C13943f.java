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
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.request.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13943f extends AbstractC15084d {
    public long requestStartTime;

    public C13943f(int i, AdTemplate adTemplate) {
        String strM68870bZ = C15132a.m68870bZ(C15136e.m69168eO(adTemplate));
        try {
            String strM68927ca = C15132a.m68927ca(C15136e.m69168eO(adTemplate));
            try {
                if (!TextUtils.isEmpty(strM68927ca)) {
                    putBody("serverExt", new JSONObject(strM68927ca));
                }
            } catch (JSONException e) {
                C14994c.printStackTrace(e);
            }
            if (!TextUtils.isEmpty(strM68870bZ) && strM68870bZ != null) {
                JSONObject jSONObject = new JSONObject(strM68870bZ);
                C15548ac.putValue(jSONObject, "checkType", i);
                putBody("callbackUrlInfo", jSONObject.toString());
            }
        } catch (Exception e2) {
            C14994c.printStackTrace(e2);
        }
        ImpInfo impInfo = new ImpInfo(adTemplate.mAdScene);
        JSONArray jSONArray = new JSONArray();
        C15548ac.m70814a(jSONArray, impInfo.toJson());
        putBody("impInfo", jSONArray);
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final String getUrl() {
        return C15352i.m69961EW();
    }
}
