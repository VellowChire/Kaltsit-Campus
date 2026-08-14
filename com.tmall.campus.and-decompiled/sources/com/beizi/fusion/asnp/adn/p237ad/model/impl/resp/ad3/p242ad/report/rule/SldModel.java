package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.rule;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class SldModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "clk")
    private String clk;

    @InterfaceC6439ng(key = "other")
    private String other;

    @InterfaceC6439ng(key = "scroll")
    private String scroll;

    @InterfaceC6439ng(key = "shake")
    private String shake;

    @InterfaceC6439ng(key = "turn")
    private String turn;

    public SldModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public String getClk() {
        return this.clk;
    }

    public String getOther() {
        return this.other;
    }

    public String getScroll() {
        return this.scroll;
    }

    public String getShake() {
        return this.shake;
    }

    public String getTurn() {
        return this.turn;
    }
}
