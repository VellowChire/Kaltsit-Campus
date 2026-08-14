package com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.app;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.ASNPJsonRequestModel;
import p1609qm.p1610qm.p1611qm.C25842a;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class ReqAppModel extends ASNPJsonRequestModel {

    @InterfaceC6439ng(key = "appId")
    private String appId;

    @InterfaceC6439ng(key = "bundle")
    private String bundle;

    @InterfaceC6439ng(key = "install")
    private long install;

    @InterfaceC6439ng(key = "name")
    private String name;

    @InterfaceC6439ng(key = C25842a.f78984d)
    private long update;

    @InterfaceC6439ng(key = "ver")
    private String ver;

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setBundle(String str) {
        this.bundle = str;
    }

    public void setInstall(long j) {
        this.install = j;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setUpdate(long j) {
        this.update = j;
    }

    public void setVer(String str) {
        this.ver = str;
    }
}
