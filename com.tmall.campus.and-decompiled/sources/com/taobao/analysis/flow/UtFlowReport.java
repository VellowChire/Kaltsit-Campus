package com.taobao.analysis.flow;

/* JADX INFO: loaded from: classes6.dex */
public class UtFlowReport {
    public static volatile UtFlowReport flowReport;
    public long ut_downstream;
    public long ut_upstream;

    public static UtFlowReport getInstance() {
        if (flowReport == null) {
            synchronized (UtFlowReport.class) {
                try {
                    if (flowReport == null) {
                        flowReport = new UtFlowReport();
                    }
                } finally {
                }
            }
        }
        return flowReport;
    }

    public synchronized void commitUtFlow(long j, long j2) {
        this.ut_upstream += j;
        this.ut_downstream += j2;
    }

    public synchronized void tryCommitUtFlow() {
        SingleFlowReport.getInstance().commitFlow("ut", true, null, null, null, null, this.ut_upstream, this.ut_downstream);
        this.ut_upstream = 0L;
        this.ut_downstream = 0L;
    }
}
