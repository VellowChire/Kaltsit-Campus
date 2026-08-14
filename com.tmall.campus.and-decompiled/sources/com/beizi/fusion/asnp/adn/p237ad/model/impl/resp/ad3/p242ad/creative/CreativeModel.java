package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.creative;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import org.json.JSONObject;
import p007cj.mobile.utils.videocache.sourcestorage.DatabaseSourceInfoStorage;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class CreativeModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = InnoMain.INNO_KEY_CID)
    private String creativeId;

    @InterfaceC6439ng(key = "mid")
    private String materialID;

    @InterfaceC6439ng(key = DatabaseSourceInfoStorage.COLUMN_MIME)
    private String mime;

    public CreativeModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public String getCreativeId() {
        return this.creativeId;
    }

    public String getMaterialID() {
        return this.materialID;
    }

    public String getMime() {
        return this.mime;
    }
}
