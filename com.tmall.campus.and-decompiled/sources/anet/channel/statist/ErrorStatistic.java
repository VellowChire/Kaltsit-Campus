package anet.channel.statist;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "ErrorStatistic")
public class ErrorStatistic extends StatObject {

    @Dimension
    public volatile String illegalUrlType;

    @Dimension
    public volatile int statusCode;

    @Dimension
    public volatile String url = "";

    public ErrorStatistic(String str, int i) {
        this.illegalUrlType = "";
        this.statusCode = 0;
        this.illegalUrlType = str;
        this.statusCode = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(256);
        sb.append("[ErrorStatistic] illegalUrlType=");
        sb.append(this.illegalUrlType);
        sb.append(",statusCode=");
        sb.append(this.statusCode);
        sb.append(",url=");
        sb.append(this.url);
        return sb.toString();
    }
}
