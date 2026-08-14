package anet.channel.statist;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "strategy_file_statistic")
public class StrategyFileStatistic extends StatObject {

    @Measure
    public long costTime = 0;

    @Dimension
    public boolean isAmdcParcelableEnable;

    @Dimension
    public int type;

    public StrategyFileStatistic(int i, boolean z) {
        this.type = i;
        this.isAmdcParcelableEnable = z;
    }

    public String toString() {
        return "[StrategyFileStatistic] type= " + this.type + "costTime= " + this.costTime + ", isAmdcParcelableEnable= " + this.isAmdcParcelableEnable;
    }
}
