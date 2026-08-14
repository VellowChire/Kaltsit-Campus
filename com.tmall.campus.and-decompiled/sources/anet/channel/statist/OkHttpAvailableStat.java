package anet.channel.statist;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "okhttp_available")
public class OkHttpAvailableStat extends StatObject {

    @Dimension
    public String error;

    @Dimension
    public int ret;

    public OkHttpAvailableStat(int i) {
        this.ret = i;
    }
}
