package org.android.netutil;

/* JADX INFO: loaded from: classes8.dex */
public class PingResponse {
    public PingEntry[] results;
    public String localIPStr = null;
    public String lastHopIPStr = null;
    public int errcode = 0;
    public int successCnt = 0;

    public void registerWatcher(PingTaskWatcher pingTaskWatcher) {
    }

    public PingResponse(int i) {
        this.results = null;
        this.results = new PingEntry[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.results[i2] = new PingEntry();
        }
    }

    public void appendEntry(int i, int i2, double d) {
        this.results[i].initWith(i, i2, d);
        if (d >= 0.0d) {
            this.successCnt++;
        }
    }

    public void setLocalIPStr(String str) {
        this.localIPStr = str;
    }

    public void setLastHopIPStr(String str) {
        this.lastHopIPStr = str;
    }

    public void setEndWithErrcode(int i) {
        this.errcode = i;
    }

    public String getLocalIPStr() {
        return this.localIPStr;
    }

    public String getLastHopIPStr() {
        return this.lastHopIPStr;
    }

    public int getErrcode() {
        return this.errcode;
    }

    public PingEntry[] getResults() {
        return this.results;
    }

    public int getSuccessCnt() {
        return this.successCnt;
    }
}
