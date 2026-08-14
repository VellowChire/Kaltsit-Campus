package com.taobao.android.dinamicx;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class SimplePipelineMonitorMap {
    private Map<String, Long> consumeTimeMap;
    private Map<String, Object> extraParamMap;

    public SimplePipelineMonitorMap() {
        this.extraParamMap = new ConcurrentHashMap();
        this.consumeTimeMap = new ConcurrentHashMap();
    }

    public SimplePipelineMonitorMap(Map<String, Object> map, Map<String, Long> map2) {
        this.extraParamMap = map;
        this.consumeTimeMap = map2;
    }

    public void extraParamMapPut(String str, Integer num) {
        if (this.extraParamMap == null) {
            this.extraParamMap = new ConcurrentHashMap();
        }
        this.extraParamMap.put(str, num);
    }

    public void consumeTimeMapPut(String str, Long l) {
        if (this.consumeTimeMap == null) {
            this.consumeTimeMap = new ConcurrentHashMap();
        }
        this.consumeTimeMap.put(str, l);
    }

    public Map<String, Object> getExtraParamMap() {
        return this.extraParamMap;
    }

    public Map<String, Long> getConsumeTimeMap() {
        return this.consumeTimeMap;
    }
}
