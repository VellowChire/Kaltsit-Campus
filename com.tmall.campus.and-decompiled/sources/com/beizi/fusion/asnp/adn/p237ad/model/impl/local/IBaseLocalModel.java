package com.beizi.fusion.asnp.adn.p237ad.model.impl.local;

import com.beizi.fusion.AbstractC6495pg;
import com.beizi.fusion.AbstractC6517qa;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class IBaseLocalModel extends AbstractC6517qa {
    public IBaseLocalModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    private String parseToJson() {
        return AbstractC6495pg.m23790b(this).toString();
    }

    @Override // com.beizi.fusion.AbstractC6517qa, com.beizi.fusion.InterfaceC6253hd
    public String toJsonString() {
        JSONObject jSONObject = this.mJsonObject;
        return jSONObject != null ? jSONObject.toString() : parseToJson();
    }
}
