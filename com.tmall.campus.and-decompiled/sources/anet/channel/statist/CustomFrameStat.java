package anet.channel.statist;

import anet.channel.status.NetworkStatusHelper;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "CustomFrame")
public class CustomFrameStat extends StatObject {

    @Dimension
    public String connType;

    @Dimension
    public int dataChannel;

    @Dimension
    public int dataQoS;

    @Dimension
    public int errCode;

    @Dimension
    public String host;

    @Dimension
    public boolean isAccs;

    @Dimension
    public int ret = 0;

    @Dimension
    public String netType = NetworkStatusHelper.getStatus().toString();

    public String toString() {
        return "CustomFrameStat{host='" + this.host + DinamicTokenizer.TokenSQ + ", isAccs=" + this.isAccs + ", ret=" + this.ret + ", errCode=" + this.errCode + ", netType='" + this.netType + ", connType='" + this.connType + ", dataChannel=" + this.dataChannel + ", dataQoS=" + this.dataQoS + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
