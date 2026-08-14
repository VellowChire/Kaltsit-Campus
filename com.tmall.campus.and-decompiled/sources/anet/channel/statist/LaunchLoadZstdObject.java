package anet.channel.statist;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "launch_load_zstd")
public class LaunchLoadZstdObject extends StatObject {

    @Dimension
    public String dictFile;

    @Dimension
    public String indexList;

    @Dimension
    public String type;

    @Dimension
    public int ret = 0;
    public int flag = -2;

    public LaunchLoadZstdObject(String str) {
        this.type = str;
    }
}
