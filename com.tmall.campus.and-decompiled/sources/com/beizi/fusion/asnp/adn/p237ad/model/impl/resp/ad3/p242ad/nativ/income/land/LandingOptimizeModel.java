package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.land;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.taobao.android.weex_framework.util.AtomString;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class LandingOptimizeModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "againOpen")
    private int againOpen;

    @InterfaceC6439ng(key = "againOpenTime")
    private int againOpenTime;

    @InterfaceC6439ng(key = "autoOpen")
    private int autoOpen;

    @InterfaceC6439ng(key = "autoOpenType")
    private int autoOpenType;

    @InterfaceC6439ng(key = AtomString.ATOM_EXT_random)
    private int random;

    @InterfaceC6439ng(key = "repeatOpen")
    private int repeatOpen;

    @InterfaceC6439ng(key = "repeatOpenCount")
    private int repeatOpenCount;

    @InterfaceC6439ng(key = "showMask")
    private int showMask;

    @InterfaceC6439ng(key = "url")
    private String url;

    public LandingOptimizeModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public int getAgainOpen() {
        return this.againOpen;
    }

    public int getAgainOpenTime() {
        return this.againOpenTime;
    }

    public int getAutoOpen() {
        return this.autoOpen;
    }

    public int getAutoOpenType() {
        return this.autoOpenType;
    }

    public int getRandom() {
        return this.random;
    }

    public int getRepeatOpen() {
        return this.repeatOpen;
    }

    public int getRepeatOpenCount() {
        return this.repeatOpenCount;
    }

    public int getShowMask() {
        return this.showMask;
    }

    public String getUrl() {
        return this.url;
    }
}
