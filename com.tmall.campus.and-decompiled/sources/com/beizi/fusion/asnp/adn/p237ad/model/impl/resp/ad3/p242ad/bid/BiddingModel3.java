package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.bid;

import com.anythink.core.p212d.p214b.C5255e;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class BiddingModel3 extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "auction")
    private BidAuction auction;

    @InterfaceC6439ng(key = "burl")
    private String burl;

    @InterfaceC6439ng(key = "lurl")
    private String lurl;

    @InterfaceC6439ng(key = C5255e.a.f18114h)
    private double price;

    @InterfaceC6439ng(key = "purl")
    private String purl;

    public BiddingModel3(JSONObject jSONObject) {
        super(jSONObject);
    }

    public BidAuction getAuction() {
        return this.auction;
    }

    public String getBiddingURL() {
        return this.purl;
    }

    public String getLoseURL() {
        return this.lurl;
    }

    public double getPrice() {
        return this.price;
    }

    public String getWinURL() {
        return this.burl;
    }
}
