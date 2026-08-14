package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.optimize.par;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ClickAreaParams extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "durationTime")
    private int duration;

    @InterfaceC6439ng(key = "height")
    private String height;

    @InterfaceC6439ng(key = "horizontalSpace")
    private String horizontalSpace;

    @InterfaceC6439ng(key = "needTime")
    private int needTime;

    @InterfaceC6439ng(key = "randomNum")
    private int randomNum;

    @InterfaceC6439ng(key = "reference")
    private int reference;

    @InterfaceC6439ng(key = "verticalSpace")
    private String verticalSpace;

    @InterfaceC6439ng(key = "width")
    private String width;

    public ClickAreaParams(JSONObject jSONObject) {
        super(jSONObject);
    }

    public int getDuration() {
        return this.duration;
    }

    public String getHeight() {
        return this.height;
    }

    public String getHorizontalSpace() {
        return this.horizontalSpace;
    }

    public int getNeedTime() {
        return this.needTime;
    }

    public int getRandomNum() {
        return this.randomNum;
    }

    public int getReference() {
        return this.reference;
    }

    public String getVerticalSpace() {
        return this.verticalSpace;
    }

    public String getWidth() {
        return this.width;
    }
}
