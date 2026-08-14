package anet.channel.flow;

import anet.channel.statist.RequestStatistic;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class DayFlowStat implements Serializable {
    public OneFlowStat oneFlowStat;
    public int startUpCount = 0;

    public DayFlowStat(RequestStatistic requestStatistic, OneFlowStat oneFlowStat) {
        this.oneFlowStat = oneFlowStat;
    }
}
