package anet.channel.statist;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "caton_total_monitor")
public class CatonTotalStatistic extends StatObject {

    @Measure
    public int catonCount;

    @Dimension
    public String endTime;

    @Dimension
    public boolean isNetworkChange;

    @Dimension
    public String startTime;

    public CatonTotalStatistic(String str, String str2, boolean z, int i) {
        this.startTime = str;
        this.endTime = str2;
        this.isNetworkChange = z;
        this.catonCount = i;
    }
}
