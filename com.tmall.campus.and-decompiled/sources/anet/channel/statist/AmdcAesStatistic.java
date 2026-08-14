package anet.channel.statist;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "amdcAseResult")
public class AmdcAesStatistic extends StatObject {

    @Dimension
    public String amdcAesResult;

    @Measure
    public volatile long amdcAesTime;

    @Dimension
    public String amdcAesType;
}
