package com.alibaba.motu.crashreporter;

import android.os.Process;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ThreadHelper {
    public static Method READ_PROC_FILE;
    public static final int[] PROCESS_STATS_FORMAT_NAME = {4128};
    public static final int PID = Process.myPid();
    public static final File PROCESS_FILE = new File("/proc/" + Process.myPid() + "/task/");

    static {
        try {
            Method method = Process.class.getMethod("readProcFile", String.class, int[].class, String[].class, long[].class, float[].class);
            READ_PROC_FILE = method;
            method.setAccessible(true);
        } catch (Exception unused) {
        }
    }

    public static String getThreads2String() {
        try {
            List<ThreadInfo> listThreadInfos = threadInfos();
            HashMap map = new HashMap();
            Iterator<ThreadInfo> it = listThreadInfos.iterator();
            while (it.hasNext()) {
                String threadName = it.next().getThreadName();
                Integer num = (Integer) map.get(threadName);
                if (num == null) {
                    map.put(threadName, 1);
                } else {
                    map.put(threadName, Integer.valueOf(num.intValue() + 1));
                }
            }
            ArrayList arrayList = new ArrayList(map.entrySet());
            Collections.sort(arrayList, new Comparator<Map.Entry<String, Integer>>() { // from class: com.alibaba.motu.crashreporter.ThreadHelper.1
                @Override // java.util.Comparator
                public int compare(Map.Entry<String, Integer> entry, Map.Entry<String, Integer> entry2) {
                    return entry2.getValue().compareTo(entry.getValue());
                }
            });
            return arrayList.toString();
        } catch (Throwable unused) {
            return "exception";
        }
    }

    public static List<ThreadInfo> threadInfos() {
        String[] list;
        ArrayList arrayList = new ArrayList();
        try {
            File file = PROCESS_FILE;
            if (file.isDirectory() && (list = file.list()) != null) {
                for (String str : list) {
                    int tid = getTid(str);
                    String strLoadThreadName = "";
                    if (tid != -1) {
                        strLoadThreadName = loadThreadName(tid);
                    }
                    arrayList.add(new ThreadInfo(tid, strLoadThreadName));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public static int getTid(String str) {
        if (str == null) {
            return -1;
        }
        int iLastIndexOf = str.lastIndexOf("\\.");
        if (iLastIndexOf != -1) {
            str = str.substring(iLastIndexOf + 1);
        }
        return Integer.valueOf(str).intValue();
    }

    public static String loadThreadName(int i) {
        String[] strArr = new String[1];
        try {
            READ_PROC_FILE.invoke(null, "/proc/" + PID + "/task/" + i + "/comm", PROCESS_STATS_FORMAT_NAME, strArr, null, null);
        } catch (Exception unused) {
        }
        String str = strArr[0];
        if (str.charAt(str.length() - 1) == '\n') {
            String str2 = strArr[0];
            return str2.substring(0, str2.length() - 1);
        }
        return strArr[0];
    }
}
