package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form.axis;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form.par.StatusParamModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class AxisModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "angle")
    private StatusParamModel angle;

    @InterfaceC6439ng(key = "animation")
    private int animation;

    @InterfaceC6439ng(key = "direction")
    private StatusParamModel direction;

    public AxisModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public StatusParamModel getAngle() {
        return this.angle;
    }

    public int getAnimation() {
        return this.animation;
    }

    public StatusParamModel getDirection() {
        return this.direction;
    }
}
