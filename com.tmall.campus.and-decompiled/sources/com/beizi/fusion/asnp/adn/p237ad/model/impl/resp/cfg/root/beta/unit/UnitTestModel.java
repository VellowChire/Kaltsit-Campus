package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.beta.unit;

import com.beizi.fusion.AbstractC6379m0;
import com.beizi.fusion.AbstractC6531qo;
import com.beizi.fusion.InterfaceC6434nb;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.taobao.android.weex_framework.util.AtomString;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class UnitTestModel extends ASNPJsonResponseModel implements InterfaceC6434nb {

    @InterfaceC6439ng(key = "duration")
    private String mBetaDuration;

    @InterfaceC6439ng(key = "endTime")
    private String mBetaEndTime;

    @InterfaceC6439ng(key = "planId")
    private String mBetaPlanID;

    @InterfaceC6439ng(key = "startTime")
    private String mBetaStartTime;

    @InterfaceC6439ng(key = AtomString.ATOM_EXT_random)
    private String mRandomProbability;

    public UnitTestModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    @Override // com.beizi.fusion.InterfaceC6434nb
    public String getBetaTestPlanID() {
        return this.mBetaPlanID;
    }

    @Override // com.beizi.fusion.InterfaceC6434nb
    public long getDurationMillisecond() {
        return AbstractC6531qo.m24046j(this.mBetaDuration);
    }

    @Override // com.beizi.fusion.InterfaceC6434nb
    public long getEndTimestamp() {
        return AbstractC6531qo.m24046j(this.mBetaEndTime);
    }

    @Override // com.beizi.fusion.InterfaceC6434nb
    public int getRandomProbability() {
        return AbstractC6531qo.m24045i(this.mRandomProbability);
    }

    @Override // com.beizi.fusion.InterfaceC6434nb
    public String getSDKBizID() {
        return AbstractC6379m0.m22882e();
    }

    @Override // com.beizi.fusion.InterfaceC6434nb
    public long getStartTimestamp() {
        return AbstractC6531qo.m24046j(this.mBetaStartTime);
    }
}
