package com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.reg;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.ASNPJsonRequestModel;
import com.p1274qq.p1275e.comm.managers.setting.GlobalSetting;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class ReqRegsModel extends ASNPJsonRequestModel {

    @InterfaceC6439ng(key = GlobalSetting.CCPA)
    private int CCPA;

    @InterfaceC6439ng(key = GlobalSetting.COPPA)
    private int COPPA;

    @InterfaceC6439ng(key = GlobalSetting.GDPR)
    private int GDPR;

    public void setCCPA(int i) {
        this.CCPA = i;
    }

    public void setCOPPA(int i) {
        this.COPPA = i;
    }

    public void setGDPR(int i) {
        this.GDPR = i;
    }
}
