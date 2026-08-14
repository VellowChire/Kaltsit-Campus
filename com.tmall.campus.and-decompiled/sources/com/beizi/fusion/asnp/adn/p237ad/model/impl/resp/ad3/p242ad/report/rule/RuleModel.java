package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.rule;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class RuleModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "calExposureTime")
    private int calExposureTime;

    @InterfaceC6439ng(key = "calRandomNum")
    private int calRandomNum;

    @InterfaceC6439ng(key = "repDelay")
    private int repDelay;

    @InterfaceC6439ng(key = "repRandomDelay")
    private int repRandomDelay;

    @InterfaceC6439ng(key = "type")
    private int type;

    public RuleModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public int getCallbackExposureTime() {
        return this.calExposureTime;
    }

    public int getCallbackRandomNum() {
        return this.calRandomNum;
    }

    public int getRepDelay() {
        return this.repDelay;
    }

    public int getRepRandomDelay() {
        return this.repRandomDelay;
    }

    public int getType() {
        return this.type;
    }
}
