package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.reward.ctrl;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class PrivilegePageModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "action")
    private int action;

    @InterfaceC6439ng(key = "probability")
    private int probability;

    @InterfaceC6439ng(key = "remain")
    private int remain;

    public PrivilegePageModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public int getAction() {
        return this.action;
    }

    public int getProbability() {
        return this.probability;
    }

    public int getRemain() {
        return this.remain;
    }
}
