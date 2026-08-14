package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.ext;

import com.anythink.core.p215e.C5273l;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p243bl.BlackListModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ResponseExtModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "blackInfo")
    private BlackListModel blackList;

    @InterfaceC6439ng(key = "switchBack")
    private int switchBack;

    @InterfaceC6439ng(key = "updateCfg")
    private boolean updateConfig;

    @InterfaceC6439ng(key = C5273l.a.f18687ac)
    private long updateTime;

    public ResponseExtModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public BlackListModel getBlackList() {
        return this.blackList;
    }

    public int getSwitchBack() {
        return this.switchBack;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public boolean isUpdateConfig() {
        return this.updateConfig;
    }
}
