package anet.channel.statist;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "background_request_monitor")
public class BackgroundStatistic extends RequestMonitor {
    public BackgroundStatistic(RequestStatistic requestStatistic) {
        super(requestStatistic);
    }
}
