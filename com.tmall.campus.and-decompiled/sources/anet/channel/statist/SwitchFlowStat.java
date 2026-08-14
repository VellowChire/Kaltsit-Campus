package anet.channel.statist;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "switch_flow")
public class SwitchFlowStat extends StatObject {

    @Dimension
    public String host;

    @Dimension
    public String scene;

    @Dimension
    public int smoothReconnect;

    public SwitchFlowStat(String str, String str2) {
        this.host = str;
        this.scene = str2;
    }
}
