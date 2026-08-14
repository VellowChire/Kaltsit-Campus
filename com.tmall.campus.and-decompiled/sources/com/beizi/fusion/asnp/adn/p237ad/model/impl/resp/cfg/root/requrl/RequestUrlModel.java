package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.requrl;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class RequestUrlModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "adUrl")
    private String adURL;

    @InterfaceC6439ng(key = "configUrl")
    private String configURL;

    @InterfaceC6439ng(key = "cacheAdUrl")
    private String preloadAdURL;

    @InterfaceC6439ng(key = "cacheImageUrl")
    private String preloadImageUrl;

    @InterfaceC6439ng(key = "version")
    private String version;

    public RequestUrlModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public String getAdURL() {
        return this.adURL;
    }

    public String getConfigURL() {
        return this.configURL;
    }

    public String getPreloadAdURL() {
        return this.preloadAdURL;
    }

    public String getPreloadImageUrl() {
        return this.preloadImageUrl;
    }

    public String getVersion() {
        return this.version;
    }
}
