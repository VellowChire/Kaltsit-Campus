package com.beizi.fusion;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.qa */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6517qa implements InterfaceC6253hd {
    private boolean hasParseException = false;
    protected JSONObject mJsonObject;

    public AbstractC6517qa(JSONObject jSONObject) {
        this.mJsonObject = jSONObject;
        parseFormJson(jSONObject);
    }

    public JSONObject asJsonObject() {
        return this.mJsonObject;
    }

    public boolean hasParseException() {
        return this.hasParseException;
    }

    public void parseFormJson(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                AbstractC6495pg.m23783a(this, jSONObject);
            } catch (JSONException unused) {
                this.hasParseException = true;
            }
        }
    }

    @Override // com.beizi.fusion.InterfaceC6253hd
    public String toJsonString() {
        JSONObject jSONObject = this.mJsonObject;
        return jSONObject != null ? jSONObject.toString() : "";
    }
}
