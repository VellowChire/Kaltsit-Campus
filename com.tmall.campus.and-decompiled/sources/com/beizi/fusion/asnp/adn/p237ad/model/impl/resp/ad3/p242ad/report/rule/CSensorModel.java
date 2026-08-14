package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.rule;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class CSensorModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "acc")
    private int acc;

    @InterfaceC6439ng(key = "agl")
    private int agl;

    @InterfaceC6439ng(key = "dit")
    private String dit;

    @InterfaceC6439ng(key = "dut")
    private int dut;

    @InterfaceC6439ng(key = "type")
    private int type;

    public CSensorModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public int getAcc() {
        return this.acc;
    }

    public int getAgl() {
        return this.agl;
    }

    public String getDit() {
        return this.dit;
    }

    public int getDut() {
        return this.dut;
    }

    public int getType() {
        return this.type;
    }
}
