package com.taobao.analysis.flow;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.util.ALog;
import com.taobao.adaemon.ADaemon;
import com.taobao.analysis.stat.ChannelFlowStatistic;
import com.taobao.analysis.stat.SingleFlowStatistic;
import com.taobao.analysis.util.NetAnalyUtils;

/* JADX INFO: loaded from: classes6.dex */
public class SingleFlowReport {
    public static volatile SingleFlowReport flowReport;
    public volatile boolean channelFlowMonitorEnable;
    public SharedPreferences preferences;

    public SingleFlowReport() {
        this.channelFlowMonitorEnable = true;
        AppMonitor.getInstance().register(SingleFlowStatistic.class);
        AppMonitor.getInstance().register(ChannelFlowStatistic.class);
        Context context = NetAnalyUtils.getContext();
        if (context != null) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            this.preferences = defaultSharedPreferences;
            this.channelFlowMonitorEnable = defaultSharedPreferences.getBoolean("channel_flow_monitor", true);
        }
    }

    public static SingleFlowReport getInstance() {
        if (flowReport == null) {
            synchronized (SingleFlowReport.class) {
                try {
                    if (flowReport == null) {
                        flowReport = new SingleFlowReport();
                    }
                } finally {
                }
            }
        }
        return flowReport;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void commitFlow(String str, boolean z, String str2, String str3, String str4, String str5, long j, long j2) {
        String str6;
        String strConvertUrl;
        if (j == 0 && j2 == 0) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str6 = "other";
        } else {
            String[] strArrSplitRefer = NetAnalyUtils.splitRefer(str);
            str6 = strArrSplitRefer[0];
            String str7 = strArrSplitRefer.length >= 2 ? strArrSplitRefer[1] : null;
            if (TextUtils.isEmpty(str3)) {
                strConvertUrl = str3.length() >= 128 ? NetAnalyUtils.convertUrl(str3) : str3;
            } else {
                strConvertUrl = null;
            }
            String str8 = !TextUtils.isEmpty(str4) ? str6 : str4;
            if (!NetAnalyUtils.isLogger) {
                Log.i("falco.SingleFlow", "commitSingleFlow refer: " + str6 + " biz:" + str7 + " isback: " + z + " protocol:" + str2 + " reqid:" + strConvertUrl + " acti:" + str8 + " url:" + str5 + " up:" + j + " down:" + j2);
            }
            SingleFlowStatistic singleFlowStatistic = new SingleFlowStatistic(str6, str7, z, str2, strConvertUrl, str8, str5, j, j2);
            AppMonitor.getInstance().commitStat(singleFlowStatistic);
            if (this.channelFlowMonitorEnable || !NetAnalyUtils.isChannelProcess()) {
            }
            ChannelFlowStatistic channelFlowStatistic = new ChannelFlowStatistic(singleFlowStatistic);
            try {
                boolean zIsProcessAlive = ADaemon.isProcessAlive(NetAnalyUtils.getMainProcess());
                channelFlowStatistic.isMainProcessAlive = zIsProcessAlive;
                if (zIsProcessAlive) {
                    channelFlowStatistic.isBackground = ADaemon.isProcessBackground(NetAnalyUtils.getMainProcess());
                } else {
                    channelFlowStatistic.isBackground = true;
                }
                AppMonitor.getInstance().commitStat(channelFlowStatistic);
                return;
            } catch (Throwable unused) {
                ALog.m356e("falco.SingleFlow", "channel flow commit error.", null, new Object[0]);
                return;
            }
        }
        if (TextUtils.isEmpty(str3)) {
        }
        if (!TextUtils.isEmpty(str4)) {
        }
        if (!NetAnalyUtils.isLogger) {
        }
        SingleFlowStatistic singleFlowStatistic2 = new SingleFlowStatistic(str6, str7, z, str2, strConvertUrl, str8, str5, j, j2);
        AppMonitor.getInstance().commitStat(singleFlowStatistic2);
        if (this.channelFlowMonitorEnable) {
        }
    }

    public void setChannelFlowMonitorEnable(boolean z) {
        if (this.channelFlowMonitorEnable == z) {
            return;
        }
        this.channelFlowMonitorEnable = z;
        SharedPreferences sharedPreferences = this.preferences;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putBoolean("channel_flow_monitor", this.channelFlowMonitorEnable).apply();
        }
    }
}
