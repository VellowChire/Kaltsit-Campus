package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.ext.ResponseExtModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.s2s.S2SAdVerifyModel;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class AdResponseModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "ad")
    private List<AdItemModel> adItemModelList;

    @InterfaceC6439ng(key = "s2s")
    private S2SAdVerifyModel s2SAdVerifyModel;

    @InterfaceC6439ng(key = "ext")
    private ResponseExtModel updateRequireModel;

    public AdResponseModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public List<AdItemModel> getAdItemList() {
        return this.adItemModelList;
    }

    public ResponseExtModel getExtraResponse() {
        return this.updateRequireModel;
    }

    public S2SAdVerifyModel getS2SAdVerify() {
        return this.s2SAdVerifyModel;
    }
}
