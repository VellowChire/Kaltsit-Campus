package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.optimize.par;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class SlideParams extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "distance")
    private int distance;

    @InterfaceC6439ng(key = "needTime")
    private int needTime;

    @InterfaceC6439ng(key = "randomNum")
    private int randomNum;

    public SlideParams(JSONObject jSONObject) {
        super(jSONObject);
    }

    public int getDistance() {
        return this.distance;
    }

    public int getNeedTime() {
        return this.needTime;
    }

    public int getRandomNum() {
        return this.randomNum;
    }
}
