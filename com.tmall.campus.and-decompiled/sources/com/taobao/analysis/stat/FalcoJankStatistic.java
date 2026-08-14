package com.taobao.analysis.stat;

import anet.channel.statist.Dimension;
import anet.channel.statist.Measure;
import anet.channel.statist.Monitor;
import anet.channel.statist.StatObject;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes6.dex */
@Monitor(module = "falco", monitorPoint = "jankContinuousV2")
public class FalcoJankStatistic extends StatObject {

    @Dimension
    public String afc_id;

    @Dimension
    public String apiList;

    @Measure
    public int jankCount;

    @Dimension
    public String pageList;

    @Measure
    public int popCount;

    @Dimension
    public int processId;

    @Dimension
    public long processStart;

    @Dimension
    public String processType;

    @Measure
    public int pushCount;

    @Measure
    public int slowJankCount;

    @Measure
    public int totalCount;

    @Dimension
    public String type;

    public String toString() {
        return "FalcoJankStatistic{afc_id='" + this.afc_id + DinamicTokenizer.TokenSQ + ", processId=" + this.processId + ", processType='" + this.processType + DinamicTokenizer.TokenSQ + ", processStart=" + this.processStart + ", pushCount=" + this.pushCount + ", popCount=" + this.popCount + ", pageList='" + this.pageList + DinamicTokenizer.TokenSQ + ", type='" + this.type + DinamicTokenizer.TokenSQ + ", totalCount=" + this.totalCount + ", jankCount=" + this.jankCount + ", slowJankCount=" + this.slowJankCount + ", apiList='" + this.apiList + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
