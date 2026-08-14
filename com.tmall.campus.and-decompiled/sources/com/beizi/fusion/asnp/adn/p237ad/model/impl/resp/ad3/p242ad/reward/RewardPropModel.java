package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.reward;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.reward.ctrl.EndCardPageModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.reward.ctrl.PrimarySkipCtrlModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.reward.ctrl.PrivilegePageModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.reward.ctrl.RetainPageModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.reward.ctrl.RewardConditionModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class RewardPropModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "rewarded")
    private RewardConditionModel conditionModel;

    @InterfaceC6439ng(key = "endCard")
    private EndCardPageModel endCardModel;

    @InterfaceC6439ng(key = "forceEndCard")
    private int forceEndCard;

    @InterfaceC6439ng(key = "skipCtrl")
    private PrimarySkipCtrlModel primarySkipCtrlModel;

    @InterfaceC6439ng(key = "privilege")
    private PrivilegePageModel privilegePageModel;

    @InterfaceC6439ng(key = "privilegeTime")
    private int privilegeTime;

    @InterfaceC6439ng(key = "privilegeType")
    private int privilegeType;

    @InterfaceC6439ng(key = "retain")
    private RetainPageModel retainPageModel;

    public RewardPropModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public RewardConditionModel getConditionModel() {
        return this.conditionModel;
    }

    public EndCardPageModel getEndCardModel() {
        return this.endCardModel;
    }

    public int getEndCardType() {
        EndCardPageModel endCardPageModel = this.endCardModel;
        if (endCardPageModel != null) {
            return endCardPageModel.getType();
        }
        return 0;
    }

    public int getForceEndCard() {
        return this.forceEndCard;
    }

    public PrimarySkipCtrlModel getPrimarySkipCtrlModel() {
        return this.primarySkipCtrlModel;
    }

    public PrivilegePageModel getPrivilegePageModel() {
        return this.privilegePageModel;
    }

    public int getPrivilegeTime() {
        return this.privilegeTime;
    }

    public int getPrivilegeType() {
        return this.privilegeType;
    }

    public RetainPageModel getRetainPageModel() {
        return this.retainPageModel;
    }
}
