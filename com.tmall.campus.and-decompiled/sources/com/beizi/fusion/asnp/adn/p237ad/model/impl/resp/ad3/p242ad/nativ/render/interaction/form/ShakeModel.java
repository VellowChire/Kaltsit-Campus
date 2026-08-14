package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form.par.StatusParamModel;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ShakeModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "angle")
    private StatusParamModel angle;

    @InterfaceC6439ng(key = "axial")
    private StatusParamModel axial;

    @InterfaceC6439ng(key = MUSMonitor.MODULE_MEASURE_KEY_COUNT)
    private StatusParamModel count;

    @InterfaceC6439ng(key = "endAmplitude")
    private StatusParamModel endAmplitude;

    @InterfaceC6439ng(key = "startAmplitude")
    private StatusParamModel startAmplitude;

    public ShakeModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public StatusParamModel getAxial() {
        return this.axial;
    }

    public StatusParamModel getCount() {
        return this.count;
    }

    public StatusParamModel getEndAmplitude() {
        return this.endAmplitude;
    }

    public StatusParamModel getRegulatoryAngle() {
        return this.angle;
    }

    public StatusParamModel getStartAmplitude() {
        return this.startAmplitude;
    }
}
