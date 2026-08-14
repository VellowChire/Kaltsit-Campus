package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.StrategyEventDBModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.cache.AdCacheModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.filter.StrategyFilterModel;
import com.taobao.android.weex_framework.util.AtomString;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class StrategyModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "adCache")
    private AdCacheModel adCache;

    @InterfaceC6439ng(key = AtomString.ATOM_EXT_filter)
    private StrategyFilterModel filter;

    @InterfaceC6439ng(key = StrategyEventDBModel.COLUMN_SPACE_ID)
    private String spaceID;

    @InterfaceC6439ng(key = "version")
    private String version;

    public StrategyModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public AdCacheModel getAdCache() {
        return this.adCache;
    }

    public StrategyFilterModel getFilter() {
        return this.filter;
    }

    public String getSpaceID() {
        return this.spaceID;
    }

    public String getVersion() {
        return this.version;
    }
}
