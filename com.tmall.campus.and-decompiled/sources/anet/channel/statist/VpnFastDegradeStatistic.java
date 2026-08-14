package anet.channel.statist;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "vpn_fast_degrade_monitor")
public class VpnFastDegradeStatistic extends RequestMonitor {
    public VpnFastDegradeStatistic(RequestStatistic requestStatistic) {
        super(requestStatistic);
    }
}
