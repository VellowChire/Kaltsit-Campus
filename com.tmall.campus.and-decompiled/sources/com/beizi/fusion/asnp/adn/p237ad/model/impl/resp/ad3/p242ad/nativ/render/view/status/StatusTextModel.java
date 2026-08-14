package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view.status;

import android.text.TextUtils;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class StatusTextModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "finals")
    private String finalText;

    @InterfaceC6439ng(key = "normal")
    private String normal;

    @InterfaceC6439ng(key = "select")
    private String selected;

    public StatusTextModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public String getFinalText() {
        return TextUtils.isEmpty(this.finalText) ? getNormal() : this.finalText;
    }

    public String getNormal() {
        return TextUtils.isEmpty(this.normal) ? "" : this.normal;
    }

    public String getSelected() {
        return TextUtils.isEmpty(this.selected) ? getNormal() : this.selected;
    }
}
