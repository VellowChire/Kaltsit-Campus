package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.filter.unite;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.taobao.android.weex_framework.util.AtomString;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class UniteControlModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "duration")
    private long duration;

    @InterfaceC6439ng(key = AtomString.ATOM_EXT_random)
    private int random;

    public UniteControlModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    @Deprecated
    public long getDuration() {
        return this.duration;
    }

    @Deprecated
    public int getRandom() {
        return this.random;
    }
}
