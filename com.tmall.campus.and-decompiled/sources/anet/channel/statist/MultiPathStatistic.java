package anet.channel.statist;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "multi_path_monitor")
public class MultiPathStatistic extends RequestMonitor {
    public MultiPathStatistic(RequestStatistic requestStatistic) {
        super(requestStatistic);
    }
}
