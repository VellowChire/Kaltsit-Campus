package com.taobao.slide.stat;

/* JADX INFO: loaded from: classes6.dex */
public class MonitorProxy {
    public static volatile IBizStat bizStat;

    public static void setBizStatMonitor(IBizStat iBizStat) {
        bizStat = new Proxy(iBizStat);
    }

    public static IBizStat getBizStat() {
        return bizStat;
    }

    public static class Proxy implements IBizStat {
        public IBizStat bizStat;

        public Proxy(IBizStat iBizStat) {
            this.bizStat = iBizStat;
        }

        @Override // com.taobao.slide.stat.IBizStat
        public void commitUse(BizStatData bizStatData) {
            IBizStat iBizStat = this.bizStat;
            if (iBizStat != null) {
                iBizStat.commitUse(bizStatData);
            }
        }

        @Override // com.taobao.slide.stat.IBizStat
        public void commitDownload(BizStatData bizStatData) {
            IBizStat iBizStat = this.bizStat;
            if (iBizStat != null) {
                iBizStat.commitDownload(bizStatData);
            }
        }
    }
}
