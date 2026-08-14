package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.update;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.AdvertCacheDBModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class UpdateModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "checkInterval")
    private int checkInterval;

    @InterfaceC6439ng(key = AdvertCacheDBModel.COLUMN_EXPIRE_TIME)
    private long expireTime;

    @InterfaceC6439ng(key = "maxExpireTime")
    private long maxExpireTime;

    @InterfaceC6439ng(key = "version")
    private String version;

    public UpdateModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public int getCheckInterval() {
        return this.checkInterval;
    }

    public long getExpireTime() {
        return this.expireTime;
    }

    public long getMaxExpireTime() {
        return this.maxExpireTime;
    }

    public String getVersion() {
        return this.version;
    }
}
