package anet.channel.flow;

import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.statist.RequestStatistic;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class SingleFlowStat implements Serializable {
    public String host;
    public String launchTime;
    public OneFlowStat oneFlowStat;
    public String url;

    public SingleFlowStat(RequestStatistic requestStatistic, OneFlowStat oneFlowStat) {
        this.launchTime = null;
        this.host = null;
        this.url = null;
        this.oneFlowStat = oneFlowStat;
        this.url = requestStatistic.url;
        this.host = requestStatistic.host;
        this.launchTime = GlobalAppRuntimeInfo.getLaunchTime();
    }
}
