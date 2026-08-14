package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p243bl;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class BlackListModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "list")
    private List<String> blackList;

    @InterfaceC6439ng(key = "version")
    private String version;

    public BlackListModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public List<String> getBlackList() {
        return this.blackList;
    }

    public String getVersion() {
        return this.version;
    }
}
