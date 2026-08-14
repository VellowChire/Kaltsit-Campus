package com.taobao.android.ultron.datamodel.util;

import android.os.Process;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class TimeTrace {
    private static final boolean DBG = true;
    public static final String STAGE_BEFORE_NETWORK = "beforeRequestTime";
    public static final String STAGE_NETWORK = "requestTime";
    public static final String STAGE_PROCESS_DATA = "dataParseTime";
    public static final String STAGE_PROCESS_DATA_ULTRON = "processData_ultron";
    public static final String STAGE_RENDER = "renderTime";
    public static final String STAGE_TOTAL = "containerTotalTime";
    private static final int pid = Process.myPid();
    private static final Map<String, Long> map = new HashMap();
    private static final Map<String, Double> apmTimeMap = new HashMap();
    public static boolean perfApm = true;

    public static void beginSection(String str) {
        if (perfApm) {
            map.put(str, Long.valueOf(System.currentTimeMillis()));
            Log.e("TmqTimeTrace." + pid + "." + str, "beginSection");
        }
    }

    public static void endSection(String str) {
        Map<String, Long> map2;
        Long l;
        if (!perfApm || (l = (map2 = map).get(str)) == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        map2.remove(str);
        long jLongValue = jCurrentTimeMillis - l.longValue();
        apmTimeMap.put(str, Double.valueOf(jLongValue));
        Log.e("TmqTimeTrace." + pid + "." + str, String.valueOf(jLongValue));
    }

    public static Map<String, Double> getApmTimeMap() {
        return apmTimeMap;
    }
}
