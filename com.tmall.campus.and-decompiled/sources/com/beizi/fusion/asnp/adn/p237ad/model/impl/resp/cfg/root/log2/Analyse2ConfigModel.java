package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.log2;

import com.beizi.fusion.AbstractC6379m0;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.log2.crash.Crash2ConfigModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.log2.event.Analyse2EventModel;
import com.bykv.p828vk.component.ttvideo.utils.AVErrorInfo;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class Analyse2ConfigModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = AVErrorInfo.CRASH)
    private Crash2ConfigModel crash;

    @InterfaceC6439ng(key = "customData")
    private String customData;
    private final String customID;

    @InterfaceC6439ng(key = "acceptEncrypt")
    private String encrypt;

    @InterfaceC6439ng(key = "event")
    private List<Analyse2EventModel> events;

    @InterfaceC6439ng(key = "version")
    private String versionMd5;

    public Analyse2ConfigModel(JSONObject jSONObject) {
        super(jSONObject);
        this.customID = AbstractC6379m0.m22882e();
    }

    public Crash2ConfigModel getCrash() {
        return this.crash;
    }

    public String getVersionMd5() {
        return this.versionMd5;
    }
}
