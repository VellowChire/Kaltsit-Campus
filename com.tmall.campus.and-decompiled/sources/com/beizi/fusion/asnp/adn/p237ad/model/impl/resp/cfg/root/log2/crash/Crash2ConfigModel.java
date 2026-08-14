package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.log2.crash;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class Crash2ConfigModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "close")
    private int close;

    @InterfaceC6439ng(key = "url")
    private String url;

    public Crash2ConfigModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public boolean isClose() {
        return this.close == 1;
    }
}
