package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.rule;

import com.alipay.sdk.p048m.p085s.C3770a;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ShowModel extends ASNPJsonResponseModel {

    /* JADX INFO: renamed from: av */
    @InterfaceC6439ng(key = C3770a.f5521w)
    private int f23083av;

    /* JADX INFO: renamed from: rt */
    @InterfaceC6439ng(key = "rt")
    private int f23084rt;

    public ShowModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public int getAv() {
        return this.f23083av;
    }

    public int getRt() {
        return this.f23084rt;
    }
}
