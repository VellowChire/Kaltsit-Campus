package com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.ext;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.ASNPJsonRequestModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.ext.install.ReqAppInstallModel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ReqContextExtModel extends ASNPJsonRequestModel {

    @InterfaceC6439ng(key = "appInstall")
    private List<ReqAppInstallModel> appInstall;

    @InterfaceC6439ng(key = "blackListVersion")
    private String blackListVersion;

    public void setAppInstall(List<ReqAppInstallModel> list) {
        this.appInstall = list;
    }

    public void setBlackListVersion(String str) {
        this.blackListVersion = str;
    }
}
