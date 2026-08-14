package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.speed;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class SpeedModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "isAnimation")
    private int isAnimation;

    @InterfaceC6439ng(key = "isImageSpeed")
    private int isImageSpeed;

    @InterfaceC6439ng(key = "isPlaceHolder")
    private int isPlaceHolder;

    public SpeedModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public boolean isAnimation() {
        return this.isAnimation == 1;
    }

    public boolean isImageSpeed() {
        return this.isImageSpeed == 1;
    }

    public boolean isPlaceHolder() {
        return this.isPlaceHolder == 1;
    }
}
