package com.taobao.analysis.flow;

/* JADX INFO: loaded from: classes6.dex */
public class Flow {
    public String activityName;
    public long downstream;
    public long enterPagePoint;
    public boolean isBackground;
    public int netType;
    public long pageStayTimes;
    public String refer;
    public long reqCount;
    public long upstream;
    public String url;

    public Flow() {
    }

    public Flow(String str, String str2, String str3, boolean z, int i, long j, long j2) {
        this.refer = str;
        this.activityName = str2;
        this.url = str3;
        this.isBackground = z;
        this.netType = i;
        this.upstream = j;
        this.downstream = j2;
    }

    public Flow(String str, String str2, String str3, boolean z, long j, long j2) {
        this.refer = str;
        this.activityName = str2;
        this.url = str3;
        this.isBackground = z;
        this.upstream = j;
        this.downstream = j2;
    }
}
