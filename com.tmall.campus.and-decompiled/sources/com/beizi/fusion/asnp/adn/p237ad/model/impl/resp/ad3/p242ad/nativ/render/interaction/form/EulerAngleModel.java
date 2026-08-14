package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form.axis.AxisModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class EulerAngleModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "xAxis")
    private AxisModel xAxis;

    @InterfaceC6439ng(key = "yAxis")
    private AxisModel yAxis;

    @InterfaceC6439ng(key = "zAxis")
    private AxisModel zAxis;

    public EulerAngleModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public AxisModel getXAxis() {
        return this.xAxis;
    }

    public AxisModel getYAxis() {
        return this.yAxis;
    }

    public AxisModel getZAxis() {
        return this.zAxis;
    }
}
