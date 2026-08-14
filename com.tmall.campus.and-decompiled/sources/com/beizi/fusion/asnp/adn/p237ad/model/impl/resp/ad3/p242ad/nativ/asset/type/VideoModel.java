package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.type;

import com.baidu.mobads.sdk.api.IAdInterListener;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class VideoModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "adm")
    private String adm;

    @InterfaceC6439ng(key = "curl")
    private String curl;

    @InterfaceC6439ng(key = "videoDuration")
    private int duration;

    @InterfaceC6439ng(key = "url")
    private String url;

    @InterfaceC6439ng(key = "videoCover")
    private String videoCover;

    @InterfaceC6439ng(key = IAdInterListener.AdReqParam.HEIGHT)
    private int videoHeight;

    @InterfaceC6439ng(key = "w")
    private int videoWidth;

    public VideoModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public String getAdm() {
        return this.adm;
    }

    public String getCurl() {
        return this.curl;
    }

    public int getDuration() {
        return this.duration;
    }

    public String getUrl() {
        return this.url;
    }

    public String getVideoCover() {
        return this.videoCover;
    }

    public int getVideoHeight() {
        return this.videoHeight;
    }

    public int getVideoWidth() {
        return this.videoWidth;
    }
}
