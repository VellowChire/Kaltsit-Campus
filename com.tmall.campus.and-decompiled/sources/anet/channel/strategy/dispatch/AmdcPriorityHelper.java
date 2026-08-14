package anet.channel.strategy.dispatch;

import anet.channel.encode.FileHelper;
import anet.channel.util.ALog;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.kuaishou.weapon.p887p0.C13009t;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class AmdcPriorityHelper {
    public static AtomicBoolean isInit = new AtomicBoolean(false);
    public static HashMap<String, AmdcPriorityInfo> priorityInfoHashMap;

    public static synchronized void updatePriorityInfo(String str, String str2, String str3, long j) {
        if (str2 != null) {
            try {
                if (!str2.isEmpty() && str3 != null && !str3.isEmpty() && j > 0) {
                    if (priorityInfoHashMap == null) {
                        priorityInfoHashMap = new HashMap<>();
                    }
                    AmdcPriorityInfo amdcPriorityInfo = priorityInfoHashMap.get(str2);
                    List<String> copyOnWriteArrayList = amdcPriorityInfo != null ? amdcPriorityInfo.priorityHostList : null;
                    if (copyOnWriteArrayList == null) {
                        copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                    }
                    List<String> list = copyOnWriteArrayList;
                    priorityInfoHashMap.put(str2, new AmdcPriorityInfo(str2, str3, j, list));
                    ALog.m356e("anet.AmdcPriorityHelper", "[amdc priority] updatePriorityInfo!", str, C13009t.f54748i, str2, RemoteMessageConst.Notification.PRIORITY, str3, "priorityHostList", list);
                }
            } finally {
            }
        }
    }

    public static synchronized void updatePriorityHost(String str, String str2, String str3, String str4) {
        if (str2 != null) {
            if (!str2.isEmpty() && str3 != null && !str3.isEmpty() && str4 != null && !str4.isEmpty()) {
                if (!str3.equalsIgnoreCase("openCDNPrio")) {
                    ALog.m356e("anet.AmdcPriorityHelper", "[amdc priority] updatePriorityHost, tags not match!!", str, C13009t.f54748i, str2, C5735bn.f21301l, str3, "host", str4);
                    return;
                }
                HashMap<String, AmdcPriorityInfo> map = priorityInfoHashMap;
                if (map != null && !map.isEmpty()) {
                    AmdcPriorityInfo amdcPriorityInfo = priorityInfoHashMap.get(str2);
                    if (amdcPriorityInfo == null) {
                        return;
                    }
                    if (amdcPriorityInfo.priorityHostList == null) {
                        amdcPriorityInfo.priorityHostList = new CopyOnWriteArrayList();
                    }
                    if (!amdcPriorityInfo.priorityHostList.contains(str4)) {
                        amdcPriorityInfo.priorityHostList.add(str4);
                        ALog.m356e("anet.AmdcPriorityHelper", "[amdc priority] updatePriorityHost! tags=" + str3, str, "host", str4);
                    }
                    priorityInfoHashMap.put(str2, amdcPriorityInfo);
                }
            }
        }
    }

    public static synchronized void updateFile(String str) {
        if (isInit.get()) {
            FileHelper.updateFile(priorityInfoHashMap, FileHelper.getFile(str, "awcn_amdc_priority_config_dir/", "amdc_priority_config", "[amdc priority]"), "amdc_priority_config", str, "awcn_amdc_priority_temporary_dir/", "[amdc priority]");
            ALog.m356e("anet.AmdcPriorityHelper", "[amdc priority] updateFile success!", str, new Object[0]);
        }
    }

    public static AmdcPriorityInfo getPriorityInfo(String str, String str2) {
        HashMap<String, AmdcPriorityInfo> map;
        if (str2 == null || str2.isEmpty() || (map = priorityInfoHashMap) == null || map.isEmpty()) {
            return null;
        }
        AmdcPriorityInfo amdcPriorityInfo = priorityInfoHashMap.get(str2);
        if (amdcPriorityInfo != null && amdcPriorityInfo.isExpired(str)) {
            ALog.m356e("anet.AmdcPriorityHelper", "[amdc priority] getPriorityInfo, amdcPriorityInfo isExpired!", str, C13009t.f54748i, str2);
            amdcPriorityInfo.isExpired.set(true);
        }
        return amdcPriorityInfo;
    }

    public static String getPriority(int i, String str, String str2) {
        String str3;
        AmdcPriorityInfo priorityInfo = getPriorityInfo(str, str2);
        if (priorityInfo == null || (str3 = priorityInfo.uid) == null || str3.isEmpty()) {
            return null;
        }
        ALog.m356e("anet.AmdcPriorityHelper", "[amdc priority] getPriority, priority=" + priorityInfo.priority, str, "type", Integer.valueOf(i), "isExpired", Boolean.valueOf(priorityInfo.isExpired.get()));
        if (i == 1 || (i == 0 && !priorityInfo.isExpired.get())) {
            return priorityInfo.priority;
        }
        return null;
    }

    public static boolean isPriorityHost(String str, String str2, String str3) {
        AmdcPriorityInfo priorityInfo;
        String str4;
        List<String> list;
        if (str3 == null || str3.isEmpty() || (priorityInfo = getPriorityInfo(str, str2)) == null || (str4 = priorityInfo.uid) == null || str4.isEmpty() || (list = priorityInfo.priorityHostList) == null || list.isEmpty()) {
            return false;
        }
        return priorityInfo.priorityHostList.contains(str3);
    }
}
