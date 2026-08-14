package com.beizi.fusion.model;

import androidx.annotation.NonNull;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.StrategyEventDBModel;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class FreqItem {

    @JsonNode(key = "componentType")
    private int componentType;

    @JsonNode(key = StrategyEventDBModel.COLUMN_EVENT_CODE)
    private String eventCode;

    @JsonNode(key = "interval")
    private long interval = LongCompanionObject.MAX_VALUE;

    @JsonNode(key = MUSMonitor.MODULE_MEASURE_KEY_COUNT)
    private int count = Integer.MAX_VALUE;

    public int getComponentType() {
        return this.componentType;
    }

    public int getCount() {
        return this.count;
    }

    public String getEventCode() {
        return this.eventCode;
    }

    public long getInterval() {
        return this.interval;
    }

    public void setComponentType(int i) {
        this.componentType = i;
    }

    public void setCount(int i) {
        this.count = i;
    }

    public void setEventCode(String str) {
        this.eventCode = str;
    }

    public void setInterval(long j) {
        this.interval = j;
    }

    @NonNull
    public String toString() {
        return "FreqItem{interval=" + this.interval + ", count=" + this.count + ", eventCode='" + this.eventCode + DinamicTokenizer.TokenSQ + ", componentType=" + this.componentType + DinamicTokenizer.TokenRBR;
    }
}
