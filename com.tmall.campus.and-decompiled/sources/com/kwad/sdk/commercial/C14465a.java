package com.kwad.sdk.commercial;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14465a extends C15131a {
    public double aJs;
    public List<C14487f> aJt;
    public String minVersion;

    @Override // com.kwad.sdk.core.response.p1125a.C15131a
    public final String toString() {
        return "RefineConfRatio{defaultRatio=" + this.aJs + ", minVersion='" + this.minVersion + DinamicTokenizer.TokenSQ + ", ruleSet=" + this.aJt + DinamicTokenizer.TokenRBR;
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.putValue(jSONObject, "default_ratio", this.aJs);
        C15548ac.putValue(jSONObject, "min_version", this.minVersion);
        C15548ac.putValue(jSONObject, "rule_set", this.aJt);
        afterToJson(jSONObject);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.aJs = jSONObject.optDouble("default_ratio", 0.0d);
        this.minVersion = jSONObject.optString("min_version", "");
        List<JSONObject> listM70819h = C15548ac.m70819h(jSONObject.optJSONArray("rule_set"));
        if (listM70819h != null) {
            this.aJt = new ArrayList();
            for (JSONObject jSONObject2 : listM70819h) {
                C14487f c14487f = new C14487f();
                c14487f.parseJson(jSONObject2);
                this.aJt.add(c14487f);
            }
        }
    }
}
