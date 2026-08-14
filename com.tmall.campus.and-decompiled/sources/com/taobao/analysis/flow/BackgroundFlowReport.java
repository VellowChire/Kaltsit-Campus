package com.taobao.analysis.flow;

import anet.channel.appmonitor.AppMonitor;
import anet.channel.util.ALog;
import com.taobao.analysis.stat.BgFlowReportStatistic;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class BackgroundFlowReport {
    public static volatile int backgroundFlowMaxMinuteValue = 60;
    public static volatile BackgroundFlowReport backgroundFlowReportInstance = null;
    public static boolean isBackgroundFlowReportMonitor = true;
    public final ThreadPoolExecutor backgroundFlowExecutor;

    /* JADX INFO: renamed from: ip */
    public String f71177ip;
    public String lastIp;
    public boolean isOneHourFlag = false;
    public final HashMap<String, Integer> connectCountList = new HashMap<>();
    public long flowStartTime = -1;
    public long flowEndTime = -1;
    public long lastGapStartTime = -1;
    public long lastGapEndTime = -1;
    public long firstTime = System.currentTimeMillis();
    public double lastFlowSize = 0.0d;
    public double flowSize = 0.0d;
    public double lastFlowTime = 0.0d;
    public long flowTime = 0;
    public int timePeriod = 0;

    public BackgroundFlowReport() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(128), new ThreadFactory() { // from class: com.taobao.analysis.flow.BackgroundFlowReport.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "falco.BackgroundFlowReport");
            }
        });
        this.backgroundFlowExecutor = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public static BackgroundFlowReport getInstance() {
        if (backgroundFlowReportInstance == null) {
            synchronized (BackgroundFlowReport.class) {
                try {
                    if (backgroundFlowReportInstance == null) {
                        backgroundFlowReportInstance = new BackgroundFlowReport();
                    }
                } finally {
                }
            }
        }
        return backgroundFlowReportInstance;
    }

    public void commitBackgroundFlowReport(final boolean z, final String str, final long j, final long j2, final long j3, final long j4) {
        ThreadPoolExecutor threadPoolExecutor = this.backgroundFlowExecutor;
        if (threadPoolExecutor == null) {
            return;
        }
        threadPoolExecutor.submit(new Runnable() { // from class: com.taobao.analysis.flow.BackgroundFlowReport.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    BackgroundFlowReport.this.handerBgFlow(z, str, j, j2, j3, j4);
                } catch (Throwable th) {
                    ALog.m355e("falco.BackgroundFlowReport", "run commitBackgroundFlowReport failed", null, th, new Object[0]);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handerBgFlow(boolean z, String str, long j, long j2, long j3, long j4) throws URISyntaxException {
        long j5;
        long j6;
        boolean z2 = false;
        boolean z3 = ((System.currentTimeMillis() - this.firstTime) / 1000) / 60 >= ((long) backgroundFlowMaxMinuteValue);
        this.isOneHourFlag = z3;
        if (z3) {
            this.timePeriod++;
        }
        if (z) {
            this.lastFlowSize = this.flowSize;
            this.lastFlowTime = this.flowTime;
            this.lastIp = this.f71177ip;
            String host = new URI(str).getHost();
            this.f71177ip = host;
            String str2 = this.lastIp;
            if (str2 == null || str2.equals(host)) {
                z2 = true;
            } else {
                commitNetworkInfoBg();
            }
            this.flowSize += (((j + j2) * 1.0d) / 1024.0d) / 1024.0d;
            long j7 = this.flowStartTime;
            if (j7 == -1 && this.flowEndTime == -1) {
                this.flowStartTime = j4;
                this.flowEndTime = j3;
                this.flowTime += j3 - j4;
            } else {
                long j8 = this.flowEndTime;
                if (j8 >= j4) {
                    long j9 = this.lastGapStartTime;
                    if (j9 != -1) {
                        long j10 = this.lastGapEndTime;
                        if (j10 == -1 || j4 >= j10) {
                            j5 = -1;
                            j6 = -1;
                        } else {
                            j6 = j9 > j4 ? j9 - j4 : 0L;
                            j5 = j10 < j3 ? j3 - j10 : 0L;
                            this.lastGapStartTime = Math.min(j9, j4);
                            this.lastGapEndTime = Math.max(this.lastGapEndTime, j3);
                        }
                        if (j6 == -1 && j5 == -1) {
                            long j11 = this.flowStartTime;
                            j6 = j11 > j4 ? j11 - j4 : 0L;
                            long j12 = this.flowEndTime;
                            long j13 = j12 < j3 ? j3 - j12 : 0L;
                            this.flowStartTime = Math.min(j11, j4);
                            this.flowEndTime = Math.max(this.flowEndTime, j3);
                            j5 = j13;
                        }
                        this.flowTime += j6 + j5;
                    }
                } else {
                    this.lastGapStartTime = j7;
                    this.lastGapEndTime = j8;
                    this.flowStartTime = j4;
                    this.flowEndTime = j3;
                    this.flowTime += j3 - j4;
                }
            }
            if (!z2) {
                return;
            }
        }
        if (this.isOneHourFlag) {
            commitNetworkInfoBg();
        }
    }

    public final void clear() {
        this.lastFlowSize = 0.0d;
        this.lastFlowTime = 0.0d;
        this.lastIp = null;
        this.connectCountList.clear();
        this.flowSize = 0.0d;
        this.firstTime = System.currentTimeMillis();
        this.flowTime = 0L;
    }

    public void commitNetworkInfoBackground() {
        this.backgroundFlowExecutor.submit(new Runnable() { // from class: com.taobao.analysis.flow.BackgroundFlowReport.3
            @Override // java.lang.Runnable
            public void run() {
                BackgroundFlowReport.this.commitNetworkInfoBg();
            }
        });
    }

    public final void commitNetworkInfoBg() {
        if (this.lastFlowSize == 0.0d) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, Integer> entry : this.connectCountList.entrySet()) {
                if (entry.getKey() != null) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                } else {
                    jSONObject.put("unknown", entry.getValue());
                }
            }
            AppMonitor.getInstance().commitStat(new BgFlowReportStatistic(jSONObject.toString(), this.lastIp, this.lastFlowSize, (this.lastFlowTime * 1.0d) / 1000.0d, this.timePeriod, getConnectCount()));
            clear();
        } catch (JSONException unused) {
            ALog.m356e("falco.BackgroundFlowReport", "commitNetworkInfoBg JSONObject failed", null, new Object[0]);
        }
    }

    public final int getConnectCount() {
        Iterator<Map.Entry<String, Integer>> it = this.connectCountList.entrySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += it.next().getValue().intValue();
        }
        return iIntValue;
    }

    public void createConnectCount(String str, String str2, final String str3) {
        this.backgroundFlowExecutor.submit(new Runnable() { // from class: com.taobao.analysis.flow.BackgroundFlowReport.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AtomicInteger atomicInteger = new AtomicInteger(0);
                    Iterator it = BackgroundFlowReport.this.connectCountList.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        if (((String) entry.getKey()).equals(str3)) {
                            entry.setValue(Integer.valueOf(((Integer) entry.getValue()).intValue() + 1));
                            atomicInteger.set(1);
                            break;
                        }
                    }
                    if (atomicInteger.get() == 0) {
                        BackgroundFlowReport.this.connectCountList.put(str3, 1);
                    }
                } catch (Throwable th) {
                    ALog.m355e("falco.BackgroundFlowReport", "createConnectCount failed", null, th, new Object[0]);
                }
            }
        });
    }

    public static void setBackgroundFlowMaxMinuteValue(int i) {
        backgroundFlowMaxMinuteValue = i;
    }

    public static void setBackgroundFlowReportMonitor(boolean z) {
        isBackgroundFlowReportMonitor = z;
    }

    public static boolean isBackgroundFlowReportMonitor() {
        return isBackgroundFlowReportMonitor;
    }
}
