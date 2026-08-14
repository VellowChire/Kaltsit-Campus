package com.taobao.analysis.stat;

import anet.channel.statist.Dimension;
import anet.channel.statist.Measure;
import anet.channel.statist.Monitor;
import anet.channel.statist.StatObject;
import com.taobao.analysis.flow.AbnormalReferFlow;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@Monitor(module = "networkPrefer", monitorPoint = "AbnormalFlowMonitor")
public class AbnormalFlowStatistic extends StatObject {

    @Dimension
    public volatile String activityName;

    @Measure
    public double bgDataSize;

    @Dimension
    public volatile long currentTime;

    @Measure
    public double fgDataSize;

    @Dimension
    public int flowType;

    @Dimension
    public volatile String refer;

    @Measure
    public double useTime;

    @Dimension
    public String abnormalFlag = "abnormalUser";

    @Dimension
    public String bgUrl = "";

    @Dimension
    public String fgUrl = "";

    public AbnormalFlowStatistic(String str, String str2, AbnormalReferFlow.AbnormalFlow abnormalFlow, long j, int i, double d) {
        this.flowType = i;
        this.currentTime = j;
        this.useTime = d;
        this.refer = str;
        this.activityName = str2;
        this.bgDataSize = abnormalFlow.bgDataSize;
        this.fgDataSize = abnormalFlow.fgDataSize;
        for (Map.Entry<String, Integer> entry : abnormalFlow.fgUrlList.entrySet()) {
            this.fgUrl += "[(reqCount:" + entry.getValue() + ")" + entry.getKey() + "]";
        }
        for (Map.Entry<String, Integer> entry2 : abnormalFlow.bgUrlList.entrySet()) {
            this.bgUrl += "[(reqCount:" + entry2.getValue() + ")" + entry2.getKey() + "]";
        }
    }
}
