package com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.ASNPJsonRequestModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.app.ReqAppModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.dev.ReqDeviceModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.ext.ReqContextExtModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.reg.ReqRegsModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.user.ReqUserModel;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class ReqContextModel extends ASNPJsonRequestModel {

    @InterfaceC6439ng(key = "app")
    private ReqAppModel app;

    @InterfaceC6439ng(key = "device")
    private ReqDeviceModel device;

    @InterfaceC6439ng(key = "ext")
    private ReqContextExtModel extModel;

    @InterfaceC6439ng(key = "regs")
    private ReqRegsModel regs;

    @InterfaceC6439ng(key = "user")
    private ReqUserModel user;

    public void setApp(ReqAppModel reqAppModel) {
        this.app = reqAppModel;
    }

    public void setDevice(ReqDeviceModel reqDeviceModel) {
        this.device = reqDeviceModel;
    }

    public void setExtModel(ReqContextExtModel reqContextExtModel) {
        this.extModel = reqContextExtModel;
    }

    public void setRegs(ReqRegsModel reqRegsModel) {
        this.regs = reqRegsModel;
    }

    public void setUser(ReqUserModel reqUserModel) {
        this.user = reqUserModel;
    }
}
