package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.basic;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.ConfigResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ADNConfigResponse extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "code")
    private int code;

    @InterfaceC6439ng(key = "data")
    private ConfigResponseModel data;

    @InterfaceC6439ng(key = "msg")
    private String msg;

    public ADNConfigResponse(JSONObject jSONObject) {
        super(jSONObject);
    }

    public int getCode() {
        return this.code;
    }

    public ConfigResponseModel getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public boolean isResponseValid() {
        return (hasParseException() || this.code != 200 || this.data == null) ? false : true;
    }
}
