package com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.user;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.ASNPJsonRequestModel;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class ReqUserModel extends ASNPJsonRequestModel {

    @InterfaceC6439ng(key = "data")
    private JSONArray data;

    @InterfaceC6439ng(key = "ext")
    private JSONObject ext;

    @InterfaceC6439ng(key = "forbidSensor")
    private int forbidSensor;

    /* JADX INFO: renamed from: id */
    @InterfaceC6439ng(key = "id")
    private String f23077id;

    public void setData(JSONArray jSONArray) {
        this.data = jSONArray;
    }

    public void setExt(JSONObject jSONObject) {
        this.ext = jSONObject;
    }

    public void setForbidSensor(int i) {
        this.forbidSensor = i;
    }

    public void setId(String str) {
        this.f23077id = str;
    }
}
