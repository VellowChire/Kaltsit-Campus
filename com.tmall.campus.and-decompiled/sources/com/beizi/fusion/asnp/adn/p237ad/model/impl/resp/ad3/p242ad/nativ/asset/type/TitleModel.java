package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.type;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.taobao.android.dinamic.DinamicConstant;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class TitleModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = DinamicConstant.LENGTH_PREFIX)
    private int length;

    @InterfaceC6439ng(key = "text")
    private String text;

    public TitleModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public int getLength() {
        return this.length;
    }

    public String getText() {
        return this.text;
    }
}
