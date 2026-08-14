package com.alibaba.android.halo.monitor;

import android.content.Context;
import com.alibaba.android.halo.monitor.bean.ModuleInfo;
import com.alibaba.android.halo.monitor.sender.ArmsMonitorSenderAdapter;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public class MonitorFactory {
    public static Map<String, BaseMonitor> monitorMap = new HashMap();
    public static SenderAdapter senderAdapter;

    public interface SenderAdapter {
        void commit(String str, String str2, String str3);
    }

    public static AlarmMonitor register(String str) {
        AlarmMonitor alarmMonitor = new AlarmMonitor();
        alarmMonitor.setCommitToRemote(false).setUp(new ModuleInfo("halo-trade-sdk", "page_default", "", "bizCode", "appCode", ""));
        return (AlarmMonitor) register(str, alarmMonitor);
    }

    public static <T extends BaseMonitor> T register(String str, @NotNull T t) {
        monitorMap.put(str, t);
        return t;
    }

    public static <T extends BaseMonitor> T find(String str) {
        if (!monitorMap.containsKey(str)) {
            register(str);
        }
        return (T) monitorMap.get(str);
    }

    public static void setUp(Context context) {
        setUp(new ArmsMonitorSenderAdapter(context));
    }

    public static void setUp(SenderAdapter senderAdapter2) {
        senderAdapter = senderAdapter2;
    }
}
