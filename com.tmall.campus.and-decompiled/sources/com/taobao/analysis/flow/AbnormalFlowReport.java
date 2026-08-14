package com.taobao.analysis.flow;

import android.annotation.TargetApi;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.taobao.analysis.util.NetAnalyUtils;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.MUSAppMonitor;
import com.taobao.orange.OrangeConfig;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AbnormalFlowReport {
    public static volatile AbnormalFlowReport flowReport = null;
    public static long maxFileSize = 0;
    public static long maxMemoryRecord = 0;
    public static long maxUnitTimeFlow = 0;
    public static boolean needMonitor = false;
    public long enterAppPoint;
    public final List<Flow> pageFLowList = new ArrayList();
    public boolean firstInit = true;

    public static AbnormalFlowReport getInstance() {
        if (flowReport == null) {
            synchronized (AbnormalFlowReport.class) {
                try {
                    if (flowReport == null) {
                        flowReport = new AbnormalFlowReport();
                    }
                } finally {
                }
            }
        }
        return flowReport;
    }

    public synchronized void commitAbnormalFlow(String str, String str2, String str3, boolean z, long j, long j2) {
        try {
            if (needMonitor && maxUnitTimeFlow != 0 && maxMemoryRecord != 0 && maxFileSize != 0) {
                if (this.firstInit) {
                    setEnterAppPoint();
                    this.firstInit = false;
                }
                String strConvertUrl = (TextUtils.isEmpty(str3) || str3.length() <= 128) ? str3 : NetAnalyUtils.convertUrl(str3);
                if (this.pageFLowList.size() <= maxMemoryRecord) {
                    if (NetAnalyUtils.isLogger) {
                        Log.i("falco.AbnormalFlow", "commitAbnormalFlow to pageFLowList");
                    }
                    this.pageFLowList.add(new Flow(str, str2, strConvertUrl, z, NetAnalyUtils.curNetType, j, j2));
                } else {
                    if (NetAnalyUtils.isLogger) {
                        Log.i("falco.AbnormalFlow", "tryCommitAbnormalFlow as more than maxMemoryRecord");
                    }
                    tryCommitAbnormalFlow(false);
                }
            }
        } finally {
        }
    }

    public synchronized void tryCommitAbnormalFlow(boolean z) {
        try {
            if (this.enterAppPoint != 0 && needMonitor && maxUnitTimeFlow != 0 && maxMemoryRecord != 0 && maxFileSize != 0) {
                long j = 0;
                for (Flow flow : this.pageFLowList) {
                    j += flow.upstream + flow.downstream;
                }
                long jCurrentTimeMillis = (System.currentTimeMillis() - this.enterAppPoint) * maxUnitTimeFlow;
                if (NetAnalyUtils.isLogger) {
                    Log.i("falco.AbnormalFlow", "tryCommitAbnormalFlow allstream:" + j + " maxflow:" + jCurrentTimeMillis);
                }
                if (j > jCurrentTimeMillis) {
                    writeToTlogAbnormalFile(this.pageFLowList);
                    AppMonitor.Counter.commit("networkPrefer", "invalidFlow", null, this.pageFLowList.size());
                }
                if (z) {
                    this.enterAppPoint = 0L;
                } else {
                    this.enterAppPoint = System.currentTimeMillis();
                }
                this.pageFLowList.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setEnterAppPoint() {
        Log.i("falco.AbnormalFlow", "setEnterAppPoint");
        this.enterAppPoint = System.currentTimeMillis();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a7 A[Catch: all -> 0x0029, Exception -> 0x0117, TryCatch #4 {Exception -> 0x0117, all -> 0x0029, blocks: (B:5:0x0004, B:7:0x0012, B:9:0x0018, B:11:0x0025, B:14:0x002c, B:16:0x003b, B:19:0x0052, B:20:0x005d, B:22:0x0063, B:31:0x008c, B:35:0x00a9, B:39:0x00ba, B:41:0x00e1, B:42:0x00fc, B:38:0x00b8, B:34:0x00a7, B:27:0x0078, B:29:0x0084, B:43:0x0108, B:18:0x0047), top: B:59:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b8 A[Catch: all -> 0x0029, Exception -> 0x0117, TryCatch #4 {Exception -> 0x0117, all -> 0x0029, blocks: (B:5:0x0004, B:7:0x0012, B:9:0x0018, B:11:0x0025, B:14:0x002c, B:16:0x003b, B:19:0x0052, B:20:0x005d, B:22:0x0063, B:31:0x008c, B:35:0x00a9, B:39:0x00ba, B:41:0x00e1, B:42:0x00fc, B:38:0x00b8, B:34:0x00a7, B:27:0x0078, B:29:0x0084, B:43:0x0108, B:18:0x0047), top: B:59:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e1 A[Catch: all -> 0x0029, Exception -> 0x0117, TryCatch #4 {Exception -> 0x0117, all -> 0x0029, blocks: (B:5:0x0004, B:7:0x0012, B:9:0x0018, B:11:0x0025, B:14:0x002c, B:16:0x003b, B:19:0x0052, B:20:0x005d, B:22:0x0063, B:31:0x008c, B:35:0x00a9, B:39:0x00ba, B:41:0x00e1, B:42:0x00fc, B:38:0x00b8, B:34:0x00a7, B:27:0x0078, B:29:0x0084, B:43:0x0108, B:18:0x0047), top: B:59:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fc A[SYNTHETIC] */
    @TargetApi(8)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void writeToTlogAbnormalFile(List<Flow> list) {
        BufferedWriter bufferedWriter;
        String str;
        String str2;
        if (list == null) {
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            File externalFilesDir = NetAnalyUtils.context.getExternalFilesDir("logs");
            if (externalFilesDir.exists() && externalFilesDir.isDirectory()) {
                File file = new File(externalFilesDir, "abnormalFlowLog.log");
                if (!file.exists()) {
                    file.createNewFile();
                }
                if (file.length() > maxFileSize * 1000) {
                    bufferedWriter = new BufferedWriter(new FileWriter(file, false));
                } else {
                    bufferedWriter = new BufferedWriter(new FileWriter(file, true));
                }
                bufferedWriter2 = bufferedWriter;
                StringBuilder sb = new StringBuilder();
                for (Flow flow : this.pageFLowList) {
                    String str3 = "";
                    if (TextUtils.isEmpty(flow.refer)) {
                        str = "other";
                    } else {
                        String[] strArrSplitRefer = NetAnalyUtils.splitRefer(flow.refer);
                        String str4 = strArrSplitRefer[0];
                        if (strArrSplitRefer.length >= 2) {
                            str2 = strArrSplitRefer[1];
                            str = str4;
                            sb.setLength(0);
                            sb.append(str);
                            sb.append(DinamicTokenizer.TokenCMA);
                            sb.append(str2);
                            sb.append(DinamicTokenizer.TokenCMA);
                            sb.append(!TextUtils.isEmpty(flow.activityName) ? "" : flow.activityName);
                            sb.append(DinamicTokenizer.TokenCMA);
                            if (TextUtils.isEmpty(flow.url)) {
                                str3 = flow.url;
                            }
                            sb.append(str3);
                            sb.append(DinamicTokenizer.TokenCMA);
                            sb.append(flow.isBackground ? 1 : 0);
                            sb.append(DinamicTokenizer.TokenCMA);
                            sb.append(flow.netType);
                            sb.append(DinamicTokenizer.TokenCMA);
                            sb.append(flow.upstream);
                            sb.append(DinamicTokenizer.TokenCMA);
                            sb.append(flow.downstream);
                            if (!NetAnalyUtils.isLogger) {
                                Log.i("falco.AbnormalFlow", "writeToTlogAbnormalFile: " + sb.toString());
                            }
                            bufferedWriter2.write(sb.toString());
                            bufferedWriter2.newLine();
                        } else {
                            str = str4;
                        }
                    }
                    str2 = "";
                    sb.setLength(0);
                    sb.append(str);
                    sb.append(DinamicTokenizer.TokenCMA);
                    sb.append(str2);
                    sb.append(DinamicTokenizer.TokenCMA);
                    sb.append(!TextUtils.isEmpty(flow.activityName) ? "" : flow.activityName);
                    sb.append(DinamicTokenizer.TokenCMA);
                    if (TextUtils.isEmpty(flow.url)) {
                    }
                    sb.append(str3);
                    sb.append(DinamicTokenizer.TokenCMA);
                    sb.append(flow.isBackground ? 1 : 0);
                    sb.append(DinamicTokenizer.TokenCMA);
                    sb.append(flow.netType);
                    sb.append(DinamicTokenizer.TokenCMA);
                    sb.append(flow.upstream);
                    sb.append(DinamicTokenizer.TokenCMA);
                    sb.append(flow.downstream);
                    if (!NetAnalyUtils.isLogger) {
                    }
                    bufferedWriter2.write(sb.toString());
                    bufferedWriter2.newLine();
                }
                bufferedWriter2.flush();
            }
            if (bufferedWriter2 == null) {
                return;
            }
        } catch (Exception unused) {
            if (bufferedWriter2 == null) {
                return;
            }
        } catch (Throwable th) {
            if (bufferedWriter2 != null) {
                try {
                    bufferedWriter2.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
        try {
            bufferedWriter2.close();
        } catch (IOException unused3) {
        }
    }

    public static void getAbnormalFlowConfig(String str) {
        needMonitor = Boolean.parseBoolean(OrangeConfig.getInstance().getConfig(str, "needMonitor", "false"));
        maxUnitTimeFlow = Long.parseLong(OrangeConfig.getInstance().getConfig(str, "maxUnitTimeFlow", "100"));
        maxMemoryRecord = Long.parseLong(OrangeConfig.getInstance().getConfig(str, "maxMemoryRecord", "50"));
        maxFileSize = Long.parseLong(OrangeConfig.getInstance().getConfig(str, "maxFileSize", MUSAppMonitor.DownloadErrorCode.DOWNLOAD_ERROR));
    }
}
