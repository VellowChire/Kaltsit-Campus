package com.beizi.fusion.asnp.adn.p237ad.cache.p239ad.pre.model;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class PreCacheAdModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "result")
    private List<PreCacheSpaceAdModel> spaceAdModelList;

    public PreCacheAdModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public List m19871a() {
        return this.spaceAdModelList;
    }
}
