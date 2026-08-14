package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.rule;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class TSensorModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "accx")
    private int accx;

    @InterfaceC6439ng(key = "accy")
    private int accy;

    @InterfaceC6439ng(key = "accz")
    private int accz;

    @InterfaceC6439ng(key = "aglx")
    private int aglx;

    @InterfaceC6439ng(key = "agly")
    private int agly;

    @InterfaceC6439ng(key = "aglz")
    private int aglz;

    @InterfaceC6439ng(key = "sld")
    private SldModel sld;

    @InterfaceC6439ng(key = "type")
    private int type;

    public TSensorModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public int getAccx() {
        return this.accx;
    }

    public int getAccy() {
        return this.accy;
    }

    public int getAccz() {
        return this.accz;
    }

    public int getAglx() {
        return this.aglx;
    }

    public int getAgly() {
        return this.agly;
    }

    public int getAglz() {
        return this.aglz;
    }

    public SldModel getSld() {
        return this.sld;
    }

    public int getType() {
        return this.type;
    }
}
