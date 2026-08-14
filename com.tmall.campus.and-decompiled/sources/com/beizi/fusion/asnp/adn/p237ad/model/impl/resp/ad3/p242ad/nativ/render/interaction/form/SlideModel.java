package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form;

import com.beizi.fusion.AbstractC6531qo;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form.par.StatusParamModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class SlideModel extends ASNPJsonResponseModel {
    private final String TYPE_COOLING;

    @InterfaceC6439ng(key = "direction")
    private StatusParamModel slideDirection;

    @InterfaceC6439ng(key = "distance")
    private StatusParamModel slideDistance;

    public SlideModel(JSONObject jSONObject) {
        super(jSONObject);
        this.TYPE_COOLING = "Cooling";
    }

    public String getSlideDirection(String str) {
        return this.slideDirection != null ? "Cooling".equalsIgnoreCase(str) ? this.slideDirection.getCool() : this.slideDirection.getNormal() : "UP";
    }

    public int getSlideDistance(String str) {
        if (this.slideDistance != null) {
            return "Cooling".equalsIgnoreCase(str) ? AbstractC6531qo.m24045i(this.slideDistance.getCool()) : AbstractC6531qo.m24045i(this.slideDistance.getNormal());
        }
        return 0;
    }
}
