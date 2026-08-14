package com.taobao.accs.p1451ut.statistics;

import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class MonitorStatistic implements UTInterface {
    private static final long COMMIT_INTERVAL = 1200000;
    private static final String PAGE = "MONITOR";
    private static final String TAG = "MonitorStatistic";
    public int connType;
    public boolean networkAvailable;
    public String proxy;
    public long startServiceTime;
    public int status;
    public boolean threadIsalive;
    public String url;
    private long lastCommitTime = 0;
    public boolean tcpConnected = false;
    public int messageNum = 0;
    public int unHandleMessageNum = 0;

    @Override // com.taobao.accs.p1451ut.statistics.UTInterface
    public void commitUT() {
        String strValueOf;
        String strValueOf2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ALog.Level level = ALog.Level.D;
        if (ALog.isPrintLog(level)) {
            ALog.m78454d(TAG, "commitUT interval:" + (jCurrentTimeMillis - this.lastCommitTime) + " interval1:" + (jCurrentTimeMillis - this.startServiceTime), new Object[0]);
        }
        if (jCurrentTimeMillis - this.lastCommitTime <= COMMIT_INTERVAL || jCurrentTimeMillis - this.startServiceTime <= 60000) {
            return;
        }
        HashMap map = new HashMap();
        String str = null;
        try {
            String strValueOf3 = String.valueOf(this.messageNum);
            try {
                strValueOf2 = String.valueOf(this.unHandleMessageNum);
                try {
                    strValueOf = String.valueOf(221);
                    try {
                        map.put("connStatus", String.valueOf(this.status));
                        map.put("connType", String.valueOf(this.connType));
                        map.put("tcpConnected", String.valueOf(this.tcpConnected));
                        map.put(AtomString.ATOM_proxy, String.valueOf(this.proxy));
                        map.put("startServiceTime", String.valueOf(this.startServiceTime));
                        map.put("commitTime", String.valueOf(jCurrentTimeMillis));
                        map.put("networkAvailable", String.valueOf(this.networkAvailable));
                        map.put("threadIsalive", String.valueOf(this.threadIsalive));
                        map.put("url", this.url);
                        if (ALog.isPrintLog(level)) {
                            try {
                                ALog.m78454d(TAG, UTMini.getCommitInfo(66001, strValueOf3, strValueOf2, strValueOf, map), new Object[0]);
                            } catch (Throwable th) {
                                th = th;
                                str = strValueOf3;
                                ALog.m78454d(TAG, UTMini.getCommitInfo(66001, str, strValueOf2, strValueOf, map) + TextNode.PADDING_TEXT + th.toString(), new Object[0]);
                            }
                        }
                        try {
                            UTMini.getInstance().commitEvent(66001, PAGE, strValueOf3, strValueOf2, strValueOf, map);
                            this.lastCommitTime = jCurrentTimeMillis;
                        } catch (Throwable th2) {
                            th = th2;
                            str = strValueOf3;
                            strValueOf = strValueOf;
                            strValueOf2 = strValueOf2;
                            ALog.m78454d(TAG, UTMini.getCommitInfo(66001, str, strValueOf2, strValueOf, map) + TextNode.PADDING_TEXT + th.toString(), new Object[0]);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    strValueOf = null;
                }
            } catch (Throwable th5) {
                th = th5;
                strValueOf = null;
                strValueOf2 = null;
            }
        } catch (Throwable th6) {
            th = th6;
            strValueOf = null;
            strValueOf2 = null;
        }
    }
}
