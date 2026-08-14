package anet.channel.session.dns;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DnsNavConfigTask {
    public String matchKey;
    public String matchType;
    public List<String> preConnectHost;
    public List<String> preDnsHost;

    public DnsNavConfigTask(String str, String str2, List<String> list, List<String> list2) {
        this.matchKey = str;
        this.matchType = str2;
        this.preConnectHost = list;
        this.preDnsHost = list2;
    }
}
