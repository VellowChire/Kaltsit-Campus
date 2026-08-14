package com.alibaba.android.initscheduler;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class InitScheduler {
    public static HashMap<String, InitFlow> flowMap = new HashMap<>();

    public static void registerInitFlow(Map<String, InitFlow> map) {
        if (map != null) {
            flowMap.putAll(map);
        }
    }

    public static void execute(String str) {
        InitFlow initFlow;
        if (str == null || (initFlow = flowMap.get(str)) == null) {
            return;
        }
        initFlow.execute(str);
    }
}
