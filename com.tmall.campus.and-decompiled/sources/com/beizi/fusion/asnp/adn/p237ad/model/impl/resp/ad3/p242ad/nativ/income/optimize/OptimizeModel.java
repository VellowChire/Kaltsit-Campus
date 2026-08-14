package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.optimize;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.optimize.par.ClickAreaParams;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.optimize.par.SlideParams;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class OptimizeModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "clickArea")
    private ClickAreaParams clickArea;

    @InterfaceC6439ng(key = "closeClickNum")
    private int closeClickNum;

    @InterfaceC6439ng(key = "slideNum")
    private int holdSlideNum;

    @InterfaceC6439ng(key = "adSlide")
    private SlideParams slide;

    @InterfaceC6439ng(key = "touchDownNum")
    private int touchDownNum;

    public OptimizeModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public ClickAreaParams getClickArea() {
        return this.clickArea;
    }

    public int getCloseClickNum() {
        return this.closeClickNum;
    }

    public int getHoldSlideNum() {
        return this.holdSlideNum;
    }

    public SlideParams getSlide() {
        return this.slide;
    }

    public int getTouchDownNum() {
        return this.touchDownNum;
    }
}
