package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view.status;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form.par.StatusParamModel;
import com.taobao.android.sopatch.common.Constants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class StatusTitleModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = Constants.Stage.DOWNLOAD)
    private StatusParamModel download;

    @InterfaceC6439ng(key = "normal")
    private StatusParamModel normal;

    public StatusTitleModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public StatusParamModel getDownload() {
        return this.download;
    }

    public StatusParamModel getNormal() {
        return this.normal;
    }
}
