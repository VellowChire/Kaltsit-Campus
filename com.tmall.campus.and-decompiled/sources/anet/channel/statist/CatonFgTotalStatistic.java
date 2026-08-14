package anet.channel.statist;

import anet.channel.status.NetworkStatusHelper;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "caton_fg_total_monitor")
public class CatonFgTotalStatistic extends CatonTotalStatistic {

    @Dimension
    public String commitType;

    @Dimension
    public String nettype;

    @Measure
    public double useTime;

    public CatonFgTotalStatistic(String str, String str2, String str3, boolean z, int i, double d) {
        super(str2, str3, z, i);
        this.useTime = 0.0d;
        this.nettype = NetworkStatusHelper.getNetworkSubType();
        this.commitType = str;
        this.useTime = d;
    }
}
