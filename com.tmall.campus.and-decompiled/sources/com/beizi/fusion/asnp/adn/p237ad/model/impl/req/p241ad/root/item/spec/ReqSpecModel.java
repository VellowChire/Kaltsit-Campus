package com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.item.spec;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.ASNPJsonRequestModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.item.spec.ext.ReqSpecExtModel;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class ReqSpecModel extends ASNPJsonRequestModel {

    @InterfaceC6439ng(key = "ext")
    private ReqSpecExtModel ext;

    @InterfaceC6439ng(key = "sdk")
    private String sdk;

    @InterfaceC6439ng(key = "sdkver")
    private String sdkVersion;

    @InterfaceC6439ng(key = "strategyMD5")
    private String strategyMD5;

    @InterfaceC6439ng(key = "tagid")
    private String tagID;

    public void setExt(ReqSpecExtModel reqSpecExtModel) {
        this.ext = reqSpecExtModel;
    }

    public void setSdk(String str) {
        this.sdk = str;
    }

    public void setSdkVersion(String str) {
        this.sdkVersion = str;
    }

    public void setStrategyMD5(String str) {
        this.strategyMD5 = str;
    }

    public void setTagID(String str) {
        this.tagID = str;
    }
}
