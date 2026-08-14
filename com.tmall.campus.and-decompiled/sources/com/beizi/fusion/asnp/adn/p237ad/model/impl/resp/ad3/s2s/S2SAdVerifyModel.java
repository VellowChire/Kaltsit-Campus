package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.s2s;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.StrategyEventDBModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class S2SAdVerifyModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "adType")
    private String s2sAdType;

    @InterfaceC6439ng(key = "reqId")
    private String s2sReqId;

    @InterfaceC6439ng(key = StrategyEventDBModel.COLUMN_SPACE_ID)
    private String s2sSpaceId;

    public S2SAdVerifyModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public String getS2sAdType() {
        return this.s2sAdType;
    }

    public String getS2sReqId() {
        return this.s2sReqId;
    }

    public String getS2sSpaceId() {
        return this.s2sSpaceId;
    }
}
