package anet.channel.statist;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "HandoverSignalStatistic")
public class HandoverSignalStatistic extends StatObject {

    @Dimension
    public volatile String brand;

    @Dimension
    public volatile String errorMsg;

    @Dimension
    public volatile String scene;

    @Measure
    public volatile int handoverSignalState = -1;

    @Measure
    public volatile int isServiceState = -1;

    @Measure
    public volatile int isSignalChanged = -1;

    @Measure
    public volatile int oriSignalLevel = -1;

    @Measure
    public volatile int signalLevel = -1;

    @Measure
    public volatile int oriGsmSignalLevel = -1;

    @Measure
    public volatile int gsmSignalLevel = -1;

    public HandoverSignalStatistic(String str) {
        this.scene = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(256);
        sb.append("[HandoverSignalStatistic] scene=");
        sb.append(this.scene);
        sb.append(",brand=");
        sb.append(this.brand);
        sb.append(",errorMsg=");
        sb.append(this.errorMsg);
        sb.append(",handoverSignalState=");
        sb.append(this.handoverSignalState);
        sb.append(",isServiceState=");
        sb.append(this.isServiceState);
        sb.append(",isSignalChanged=");
        sb.append(this.isSignalChanged);
        sb.append(",oriSignalLevel=");
        sb.append(this.oriSignalLevel);
        sb.append(",signalLevel=");
        sb.append(this.signalLevel);
        sb.append(",oriGsmSignalLevel=");
        sb.append(this.oriGsmSignalLevel);
        sb.append(",gsmSignalLevel=");
        sb.append(this.gsmSignalLevel);
        return sb.toString();
    }
}
