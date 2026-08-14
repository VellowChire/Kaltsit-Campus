package com.kwad.sdk.p1157k.p1158a;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.k.a.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C15378e extends C15131a implements InterfaceC14555b {
    public int sensorType = -1;
    public List<Float> bmD = new ArrayList();
    public long timestamp = 0;

    @Override // com.kwad.sdk.core.response.p1125a.C15131a
    public final void afterToJson(JSONObject jSONObject) {
        super.afterToJson(jSONObject);
        C15548ac.putValue(jSONObject, AtomString.ATOM_values, this.bmD);
    }

    /* JADX INFO: renamed from: a */
    private void m70180a(C15378e c15378e, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15378e.sensorType = jSONObject.optInt("sensorType");
        c15378e.timestamp = jSONObject.optLong("timestamp");
        super.afterToJson(jSONObject);
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m70181b(C15378e c15378e, JSONObject jSONObject) {
        C15548ac.putValue(jSONObject, "sensorType", c15378e.sensorType);
        C15548ac.putValue(jSONObject, "timestamp", c15378e.timestamp);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        m70180a(this, jSONObject);
        afterParseJson(jSONObject);
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        JSONObject jSONObjectM70181b = m70181b(this, new JSONObject());
        afterToJson(jSONObjectM70181b);
        return jSONObjectM70181b;
    }
}
