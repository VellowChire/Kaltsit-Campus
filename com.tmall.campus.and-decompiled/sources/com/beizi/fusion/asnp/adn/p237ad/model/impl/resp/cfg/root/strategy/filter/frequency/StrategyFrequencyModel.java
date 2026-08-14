package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.filter.frequency;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.StrategyEventDBModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class StrategyFrequencyModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "absoluteTime")
    private long[] absoluteTime;

    @InterfaceC6439ng(key = MUSMonitor.MODULE_MEASURE_KEY_COUNT)
    private int count;

    @InterfaceC6439ng(key = StrategyEventDBModel.COLUMN_EVENT_CODE)
    private String eventCode;

    @InterfaceC6439ng(key = "relativeTime")
    private long relativeTime;

    public StrategyFrequencyModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public long[] getAbsoluteTime() {
        return this.absoluteTime;
    }

    public int getCount() {
        return this.count;
    }

    public String getEventCode() {
        return this.eventCode;
    }

    public long getRelativeTime() {
        return this.relativeTime;
    }
}
