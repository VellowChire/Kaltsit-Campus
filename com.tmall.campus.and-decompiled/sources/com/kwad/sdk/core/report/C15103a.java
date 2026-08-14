package com.kwad.sdk.core.report;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.report.a */
/* JADX INFO: loaded from: classes5.dex */
public class C15103a extends C15131a {
    public String aUT;

    @Override // com.kwad.sdk.core.response.p1125a.C15131a
    public void afterParseJson(@Nullable JSONObject jSONObject) {
        super.afterParseJson(jSONObject);
        if (jSONObject != null) {
            this.aUT = jSONObject.optString("adTrackLog");
        }
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a
    public void afterToJson(JSONObject jSONObject) {
        super.afterToJson(jSONObject);
        C15548ac.putValue(jSONObject, "adTrackLog", this.aUT);
    }
}
