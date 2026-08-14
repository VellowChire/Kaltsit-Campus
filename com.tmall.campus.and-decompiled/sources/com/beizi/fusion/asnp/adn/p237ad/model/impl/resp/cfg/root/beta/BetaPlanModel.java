package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.beta;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.beta.unit.UnitTestModel;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class BetaPlanModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "release")
    private List<String> release;

    @InterfaceC6439ng(key = "unitTest")
    private List<UnitTestModel> unitTestModelList;

    @InterfaceC6439ng(key = "version")
    private String versionMd5;

    public BetaPlanModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public List<String> getRelease() {
        return this.release;
    }

    public List<UnitTestModel> getUnitTestModelList() {
        return this.unitTestModelList;
    }

    public String getVersionMd5() {
        return this.versionMd5;
    }
}
