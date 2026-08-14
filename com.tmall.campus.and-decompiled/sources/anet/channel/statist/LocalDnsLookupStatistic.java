package anet.channel.statist;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "LocalDnsLookupStatistic")
public class LocalDnsLookupStatistic extends StatObject {

    @Dimension
    public volatile String host;

    @Dimension
    public volatile String useMcc;

    @Measure
    public volatile int isUseHTTP3 = -1;

    @Measure
    public volatile int isUseHTTP2 = -1;

    @Measure
    public volatile long buildStrategyCostTime = 0;

    @Measure
    public volatile long sumCostTime = 0;
    public long startTime = 0;

    public LocalDnsLookupStatistic(String str) {
        this.host = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(256);
        sb.append("[LocalDnsLookupStatistic] host=");
        sb.append(this.host);
        sb.append(",sumCostTime=");
        sb.append(this.sumCostTime);
        sb.append(",buildStrategyCostTime=");
        sb.append(this.buildStrategyCostTime);
        sb.append(",useMcc=");
        sb.append(this.useMcc);
        sb.append(",isUseHTTP3=");
        sb.append(this.isUseHTTP3);
        sb.append(",isUseHTTP2=");
        sb.append(this.isUseHTTP2);
        return sb.toString();
    }
}
