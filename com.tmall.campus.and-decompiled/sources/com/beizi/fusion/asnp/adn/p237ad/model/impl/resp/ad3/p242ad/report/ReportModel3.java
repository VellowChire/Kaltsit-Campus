package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.rule.CSensorModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.rule.ClkModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.rule.ShowModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.rule.TSensorModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ReportModel3 extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "clk")
    private ClkModel clk;

    @InterfaceC6439ng(key = "csensor")
    private CSensorModel csensor;

    @InterfaceC6439ng(key = "show")
    private ShowModel show;

    @InterfaceC6439ng(key = "tsensor")
    private TSensorModel tsensor;

    public ReportModel3(JSONObject jSONObject) {
        super(jSONObject);
    }

    public CSensorModel getCSensor() {
        return this.csensor;
    }

    public ClkModel getClk() {
        return this.clk;
    }

    public ShowModel getShow() {
        return this.show;
    }

    public TSensorModel getTSensor() {
        return this.tsensor;
    }
}
