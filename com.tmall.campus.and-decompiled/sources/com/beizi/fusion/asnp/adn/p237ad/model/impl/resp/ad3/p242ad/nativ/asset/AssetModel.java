package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.type.ImageModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.type.TitleModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.type.VideoModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class AssetModel extends ASNPJsonResponseModel {

    /* JADX INFO: renamed from: id */
    @InterfaceC6439ng(key = "id")
    private String f23079id;

    @InterfaceC6439ng(key = "image")
    private ImageModel image;

    @InterfaceC6439ng(key = "title")
    private TitleModel title;

    @InterfaceC6439ng(key = "video")
    private VideoModel video;

    public AssetModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public String getId() {
        return this.f23079id;
    }

    public ImageModel getImage() {
        return this.image;
    }

    public TitleModel getTitle() {
        return this.title;
    }

    public VideoModel getVideo() {
        return this.video;
    }
}
