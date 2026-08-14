package org.android.netutil;

/* JADX INFO: loaded from: classes8.dex */
public class PingEntry {
    public int seq = 0;
    public int hop = 0;
    public double rtt = -2.0d;

    public void initWith(int i, int i2, double d) {
        this.seq = i;
        this.hop = i2;
        this.rtt = d;
    }
}
