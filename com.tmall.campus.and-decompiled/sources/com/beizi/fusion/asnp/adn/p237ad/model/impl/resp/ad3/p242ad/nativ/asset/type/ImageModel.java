package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.type;

import com.baidu.mobads.sdk.api.IAdInterListener;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ImageModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = IAdInterListener.AdReqParam.HEIGHT)
    private int imageHeight;

    @InterfaceC6439ng(key = "w")
    private int imageWidth;

    @InterfaceC6439ng(key = "placeHolder")
    private String placeHolder;

    @InterfaceC6439ng(key = "type")
    private int type;

    @InterfaceC6439ng(key = "url")
    private String url;

    public ImageModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public int getImageHeight() {
        return this.imageHeight;
    }

    public int getImageWidth() {
        return this.imageWidth;
    }

    public String getPlaceHolder() {
        return this.placeHolder;
    }

    public int getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }
}
