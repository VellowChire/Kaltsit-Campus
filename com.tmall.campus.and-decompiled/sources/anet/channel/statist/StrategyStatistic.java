package anet.channel.statist;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "strategy_statistic")
public class StrategyStatistic extends StatObject {

    @Dimension
    public String nameType;

    @Dimension
    public String netType;

    @Dimension
    public String process;

    @Dimension
    public double hour = -1.0d;

    @Measure
    public int hostStrategyMapSize = 0;

    @Measure
    public int ipStrategyListSize = 0;

    @Measure
    public int historyItemMapSize = 0;

    @Measure
    public int connHistoryItemSize = 0;

    public String toString() {
        return "[StrategyStatistic] process='" + this.process + DinamicTokenizer.TokenSQ + ", netType='" + this.netType + DinamicTokenizer.TokenSQ + ", nameType='" + this.nameType + DinamicTokenizer.TokenSQ + ", hour='" + this.hour + DinamicTokenizer.TokenSQ + ", hostStrategyMapSize=" + this.hostStrategyMapSize + ", ipStrategyListSize=" + this.ipStrategyListSize + ", historyItemMapSize=" + this.historyItemMapSize + ", connHistoryItemSize=" + this.connHistoryItemSize;
    }
}
