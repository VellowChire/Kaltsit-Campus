package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.notify;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.anim.RenderAnimModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class NotifyPropModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "animate")
    private RenderAnimModel anim;

    @InterfaceC6439ng(key = "bindInfo")
    private String bindId;

    @InterfaceC6439ng(key = "delay")
    private int delay;

    @InterfaceC6439ng(key = "remain")
    private int remain;

    public NotifyPropModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public RenderAnimModel getAnim() {
        return this.anim;
    }

    public String getBindId() {
        return this.bindId;
    }

    public int getDelay() {
        return this.delay;
    }

    public int getRemain() {
        return this.remain;
    }
}
