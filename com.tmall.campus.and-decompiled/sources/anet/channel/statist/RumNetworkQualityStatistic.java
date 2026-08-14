package anet.channel.statist;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "rum_network_quality")
public class RumNetworkQualityStatistic extends StatObject {

    @Dimension
    public volatile int type = -1;

    @Measure
    public volatile double bandwidth = -1.0d;

    @Measure
    public volatile double frttAvgIDC = -1.0d;

    @Measure
    public volatile double frttMaxIDC = -1.0d;

    @Measure
    public volatile double frttAvgCDN = -1.0d;

    @Measure
    public volatile double frttMaxCDN = -1.0d;

    @Measure
    public volatile double srttMaxIDC = -1.0d;

    @Measure
    public volatile double srttMaxCDN = -1.0d;

    @Measure
    public volatile double lossratioMaxIDC = -1.0d;

    @Measure
    public volatile double lossratioMaxCDN = -1.0d;

    public RumNetworkQualityStatistic(int i, double d, double d2, double d3, double d4, double d5) {
        initRumIDC(i, d, d2, d3, d4, d5);
    }

    public RumNetworkQualityStatistic(double d, int i, double d2, double d3, double d4, double d5) {
        initRumCDN(d, i, d2, d3, d4, d5);
    }

    public RumNetworkQualityStatistic(int i, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        initRumIDC(i, d, d2, d3, d4, d5);
        initRumCDN(d, i, d6, d7, d8, d9);
    }

    public void initRumCDN(double d, int i, double d2, double d3, double d4, double d5) {
        this.bandwidth = d;
        this.type = i;
        this.frttAvgCDN = d2;
        this.frttMaxCDN = d3;
        this.srttMaxCDN = d4;
        this.lossratioMaxCDN = d5;
    }

    public void initRumIDC(int i, double d, double d2, double d3, double d4, double d5) {
        this.bandwidth = d;
        this.type = i;
        this.frttAvgIDC = d2;
        this.frttMaxIDC = d3;
        this.srttMaxIDC = d4;
        this.lossratioMaxIDC = d5;
    }
}
