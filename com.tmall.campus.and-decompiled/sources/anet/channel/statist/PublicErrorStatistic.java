package anet.channel.statist;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "PublicErrorStatistic")
public class PublicErrorStatistic extends StatObject {

    @Dimension
    public volatile String errorMsg;

    @Dimension
    public volatile String errorStackTrace;

    @Dimension
    public volatile int ret;

    @Dimension
    public volatile String scene;

    @Dimension
    public volatile String startStackTrace;

    @Dimension
    public volatile String url;

    /* JADX INFO: renamed from: v1 */
    @Measure
    public volatile long f140v1;

    /* JADX INFO: renamed from: v2 */
    @Measure
    public volatile long f141v2;

    public PublicErrorStatistic(String str) {
        this.errorMsg = "";
        this.errorStackTrace = "";
        this.startStackTrace = "";
        this.url = "";
        this.ret = -1;
        this.f140v1 = -1L;
        this.f141v2 = -1L;
        this.scene = str;
    }

    public PublicErrorStatistic(String str, String str2, String str3, String str4, long j, long j2) {
        this.errorMsg = "";
        this.errorStackTrace = "";
        this.startStackTrace = "";
        this.url = "";
        this.ret = -1;
        this.f140v1 = -1L;
        this.f141v2 = -1L;
        this.scene = str;
        this.url = str2;
        this.errorStackTrace = str3;
        this.startStackTrace = str4;
        this.f140v1 = j;
        this.f141v2 = j2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(256);
        sb.append("[PublicErrorStatistic] scene=");
        sb.append(this.scene);
        sb.append(",errorMsg=");
        sb.append(this.errorMsg);
        sb.append(",errorStackTrace=");
        sb.append(this.errorStackTrace);
        sb.append(",startStackTrace=");
        sb.append(this.startStackTrace);
        sb.append(",url=");
        sb.append(this.url);
        return sb.toString();
    }
}
