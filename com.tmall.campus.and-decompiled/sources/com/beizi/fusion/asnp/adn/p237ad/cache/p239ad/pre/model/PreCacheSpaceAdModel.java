package com.beizi.fusion.asnp.adn.p237ad.cache.p239ad.pre.model;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.StrategyEventDBModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.AdResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class PreCacheSpaceAdModel extends ASNPJsonResponseModel {

    /* JADX INFO: renamed from: ad */
    @InterfaceC6439ng(key = "ad")
    private AdResponseModel f23055ad;

    @InterfaceC6439ng(key = StrategyEventDBModel.COLUMN_SPACE_ID)
    private String spaceId;

    public PreCacheSpaceAdModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public AdResponseModel m19872a() {
        return this.f23055ad;
    }

    /* JADX INFO: renamed from: b */
    public String m19873b() {
        return this.spaceId;
    }
}
