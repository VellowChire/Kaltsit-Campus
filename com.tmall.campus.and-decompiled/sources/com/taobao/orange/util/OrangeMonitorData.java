package com.taobao.orange.util;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes6.dex */
public class OrangeMonitorData {
    public PerformanceStat performance = new PerformanceStat();

    public class PerformanceStat {
        public boolean bootType;
        public int downgradeType;
        public long ioTime;
        public int monitorType;
        public int persistCount;
        public long persistTime;
        public int requestCount;
        public int restoreCount;
        public long restoreTime;

        public PerformanceStat() {
        }

        public String toString() {
            return "PerformanceStat{bootType='" + this.bootType + DinamicTokenizer.TokenSQ + ", downgradeType='" + this.downgradeType + DinamicTokenizer.TokenSQ + ", monitorType='" + this.monitorType + DinamicTokenizer.TokenSQ + ", requestCount='" + this.requestCount + DinamicTokenizer.TokenSQ + ", persistCount='" + this.persistCount + DinamicTokenizer.TokenSQ + ", restoreCount='" + this.restoreCount + DinamicTokenizer.TokenSQ + ", persistTime='" + this.persistTime + DinamicTokenizer.TokenSQ + ", restoreTime='" + this.restoreTime + DinamicTokenizer.TokenSQ + ", ioTime='" + this.ioTime + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
        }
    }
}
