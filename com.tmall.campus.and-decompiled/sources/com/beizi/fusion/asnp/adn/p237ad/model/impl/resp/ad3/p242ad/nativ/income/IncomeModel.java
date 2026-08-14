package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.land.LandingOptimizeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.optimize.OptimizeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.speed.SpeedModel;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class IncomeModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "auto")
    public int invoke;

    @InterfaceC6439ng(key = "lpOptimize")
    private LandingOptimizeModel landingOptimizeModel;

    @InterfaceC6439ng(key = "nativeOptimize")
    private List<OptimizeModel> optimizeModelList;

    @InterfaceC6439ng(key = "speed")
    private SpeedModel speedModel;

    public IncomeModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public int getInvoke() {
        return this.invoke;
    }

    public LandingOptimizeModel getLandingOptimizeModel() {
        return this.landingOptimizeModel;
    }

    public List<OptimizeModel> getOptimizeModelList() {
        return this.optimizeModelList;
    }

    public SpeedModel getSpeedModel() {
        return this.speedModel;
    }
}
