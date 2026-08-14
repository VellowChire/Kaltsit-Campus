package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.reward.ctrl;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class RewardConditionModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "browse")
    private int browse;

    @InterfaceC6439ng(key = MUSMonitor.MODULE_MEASURE_KEY_COUNT)
    private int count;

    @InterfaceC6439ng(key = "install")
    private int install;

    @InterfaceC6439ng(key = TypedValues.CycleType.S_WAVE_PERIOD)
    private int period;

    public RewardConditionModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public int getBrowse() {
        return this.browse;
    }

    public int getCount() {
        return this.count;
    }

    public int getInstall() {
        return this.install;
    }

    public int getPeriod() {
        return this.period;
    }
}
