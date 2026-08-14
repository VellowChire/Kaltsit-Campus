package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.filter;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.filter.complain.ComplainModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.filter.frequency.StrategyFrequencyModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.filter.unite.UniteControlModel;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class StrategyFilterModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "complain")
    private ComplainModel complainModel;

    @InterfaceC6439ng(key = "frequency")
    private List<StrategyFrequencyModel> frequencyModels;

    @InterfaceC6439ng(key = "minTime")
    private int minTime;

    @InterfaceC6439ng(key = "uniteControl")
    @Deprecated
    private UniteControlModel uniteControlModel;

    public StrategyFilterModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public ComplainModel getComplainModel() {
        return this.complainModel;
    }

    public List<StrategyFrequencyModel> getFrequencyModels() {
        return this.frequencyModels;
    }

    public int getMinTime() {
        return this.minTime;
    }

    @Deprecated
    public UniteControlModel getUniteControlModel() {
        return this.uniteControlModel;
    }
}
