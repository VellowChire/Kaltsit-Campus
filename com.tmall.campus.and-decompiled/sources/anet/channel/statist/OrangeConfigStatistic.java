package anet.channel.statist;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "orange_config_error_stat")
public class OrangeConfigStatistic extends StatObject {

    @Dimension
    public String errorMsg;

    @Dimension
    public String nameSpace;

    public OrangeConfigStatistic(String str, String str2) {
        this.nameSpace = str;
        this.errorMsg = str2;
    }
}
