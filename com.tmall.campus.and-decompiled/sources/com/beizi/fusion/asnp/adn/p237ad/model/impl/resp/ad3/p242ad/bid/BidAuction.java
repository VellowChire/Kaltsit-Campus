package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.bid;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.taobao.android.weex_framework.util.AtomString;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class BidAuction extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "customData")
    private String customData;

    @InterfaceC6439ng(key = "isClose")
    private int isClose;

    @InterfaceC6439ng(key = "maxRate")
    private String maxRate;

    @InterfaceC6439ng(key = "minRate")
    private String minRate;

    @InterfaceC6439ng(key = AtomString.ATOM_EXT_random)
    private int random;

    @InterfaceC6439ng(key = "secondPrice")
    private int secondPrice;

    @InterfaceC6439ng(key = "sortRaise")
    private int sortRaise;

    @InterfaceC6439ng(key = "type")
    private int type;

    public BidAuction(JSONObject jSONObject) {
        super(jSONObject);
    }

    public String getCustomData() {
        return this.customData;
    }

    public int getIsClose() {
        return this.isClose;
    }

    public String getMaxRate() {
        return this.maxRate;
    }

    public String getMinRate() {
        return this.minRate;
    }

    public int getRandom() {
        return this.random;
    }

    public int getSecondPrice() {
        return this.secondPrice;
    }

    public int getSortRaise() {
        return this.sortRaise;
    }

    public int getType() {
        return this.type;
    }
}
