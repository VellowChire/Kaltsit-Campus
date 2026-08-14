package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.link;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class LinkModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "urlfb")
    private String deeplink;

    @InterfaceC6439ng(key = "urldw")
    private String downloadURL;

    @InterfaceC6439ng(key = "dwPrompt")
    private int dwPrompt;

    @InterfaceC6439ng(key = "interactType")
    private int interact_type;

    @InterfaceC6439ng(key = "url")
    private String linkURL;

    @InterfaceC6439ng(key = "urlmk")
    private String marketURL;

    @InterfaceC6439ng(key = "urlulk")
    private String universalLink;

    @InterfaceC6439ng(key = "webIntercept")
    private int webIntercept;

    @InterfaceC6439ng(key = "miniext")
    private String wxExtraData;

    @InterfaceC6439ng(key = "minicanvas")
    private String wxNativeCanvas;

    @InterfaceC6439ng(key = "miniid")
    private String wxOriginalId;

    @InterfaceC6439ng(key = "minipath")
    private String wxProgramPath;

    public LinkModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public String getDeeplink() {
        return this.deeplink;
    }

    public String getDownloadURL() {
        return this.downloadURL;
    }

    public int getInteractType() {
        return this.interact_type;
    }

    public String getLandingPageURL() {
        return this.linkURL;
    }

    public String getMarketURL() {
        return this.marketURL;
    }

    public String getUniversalLink() {
        return this.universalLink;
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

    public boolean shouldWebIntercept() {
        return this.webIntercept == 1;
    }

    public boolean showDownloadPrompt() {
        return this.dwPrompt == 1;
    }
}
