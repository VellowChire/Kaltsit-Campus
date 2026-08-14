package anet.channel.statist;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "process_statistic")
public class ProcessStatistic extends StatObject {

    @Dimension
    public boolean isProcessNameUpdateEnable;

    @Dimension
    public int newRet = 0;

    @Dimension
    public int ret = 0;

    @Measure
    public long costTime = -1;

    public String toString() {
        return "[StrategyStatistic] ret='" + this.ret + DinamicTokenizer.TokenSQ + "newRet='" + this.newRet + DinamicTokenizer.TokenSQ + "costTime='" + this.costTime + DinamicTokenizer.TokenSQ + ", isProcessNameUpdateEnable='" + this.isProcessNameUpdateEnable;
    }
}
