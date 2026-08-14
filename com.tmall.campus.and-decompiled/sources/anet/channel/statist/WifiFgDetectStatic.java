package anet.channel.statist;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "wifi_fg_detect_monitor")
public class WifiFgDetectStatic extends StatObject {

    @Dimension
    public String url;

    @Dimension
    public int ret = 0;

    @Dimension
    public String uniqueId = "";

    @Measure
    public volatile long detectTime = 0;

    public WifiFgDetectStatic(String str) {
        this.url = "";
        this.url = str;
    }
}
