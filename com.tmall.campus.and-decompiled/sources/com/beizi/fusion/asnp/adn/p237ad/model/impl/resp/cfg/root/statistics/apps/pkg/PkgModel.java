package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.statistics.apps.pkg;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class PkgModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "link")
    private String link;

    @InterfaceC6439ng(key = "linkId")
    private String linkID;

    public PkgModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public String getLink() {
        return this.link;
    }

    public String getLinkID() {
        return this.linkID;
    }
}
