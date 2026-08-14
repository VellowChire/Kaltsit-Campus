package com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.ASNPJsonRequestModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.ReqContextModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.item.ReqItemModel;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class AdRequestModel extends ASNPJsonRequestModel {

    @InterfaceC6439ng(key = "at")
    private int bidModel;

    @InterfaceC6439ng(key = "tmax")
    private int bidTimeout;

    @InterfaceC6439ng(key = AtomString.ATOM_EXT_context)
    private ReqContextModel context;

    @InterfaceC6439ng(key = "country_CN")
    private int country_CN;

    @InterfaceC6439ng(key = "cur")
    private List<String> currency;

    @InterfaceC6439ng(key = "ext")
    private JSONObject ext;

    /* JADX INFO: renamed from: id */
    @InterfaceC6439ng(key = "id")
    private String f23074id;

    @InterfaceC6439ng(key = "item")
    private List<ReqItemModel> item;

    @InterfaceC6439ng(key = AtomString.ATOM_EXT_test)
    private int test;

    public void setBidModel(int i) {
        this.bidModel = i;
    }

    public void setBidTimeout(int i) {
        this.bidTimeout = i;
    }

    public void setContext(ReqContextModel reqContextModel) {
        this.context = reqContextModel;
    }

    public void setCountryCN(int i) {
        this.country_CN = i;
    }

    public void setCurrency(List<String> list) {
        this.currency = list;
    }

    public void setExt(JSONObject jSONObject) {
        this.ext = jSONObject;
    }

    public void setId(String str) {
        this.f23074id = str;
    }

    public void setItem(List<ReqItemModel> list) {
        this.item = list;
    }

    public void setTest(int i) {
        this.test = i;
    }
}
