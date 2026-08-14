package com.kwad.sdk.p1162m.p1164b.p1165a;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.utils.C15548ac;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.m.b.a.c */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C15445c extends AbstractC14472a {
    public int aYH;
    public List<C15444b> bnB;

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        for (C15444b c15444b : this.bnB) {
            C15548ac.putValue(jSONObject, c15444b.key, c15444b.value);
        }
        C15548ac.putValue(jSONObject, "func_ratio_count", this.aYH);
        JSONObject jSONObject2 = new JSONObject();
        C15548ac.putValue(jSONObject2, "ranger", jSONObject);
        return jSONObject2;
    }
}
