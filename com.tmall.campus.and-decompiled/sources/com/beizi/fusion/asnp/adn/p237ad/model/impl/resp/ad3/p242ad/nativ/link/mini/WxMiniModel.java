package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.link.mini;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class WxMiniModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "wxExtraData")
    private String wxExtraData;

    @InterfaceC6439ng(key = "wxCanvas")
    private String wxNativeCanvas;

    @InterfaceC6439ng(key = "wxOriginalId")
    private String wxOriginalId;

    @InterfaceC6439ng(key = "wxProgramPath")
    private String wxProgramPath;

    public WxMiniModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public String getWxExtraData() {
        return this.wxExtraData;
    }

    public String getWxNativeCanvas() {
        return this.wxNativeCanvas;
    }

    public String getWxOriginalId() {
        return this.wxOriginalId;
    }

    public String getWxProgramPath() {
        return this.wxProgramPath;
    }
}
