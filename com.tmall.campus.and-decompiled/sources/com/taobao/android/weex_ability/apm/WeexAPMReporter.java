package com.taobao.android.weex_ability.apm;

import com.alibaba.fastjson.JSONObject;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class WeexAPMReporter {
    private HashMap<String, String> firstScreenInfo;
    private ConcurrentHashMap<String, Long> performanceInfo = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, String> propertyInfo = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, JSONObject> bizInfo = new ConcurrentHashMap<>();

    public ConcurrentHashMap<String, JSONObject> getBizInfo() {
        return this.bizInfo;
    }

    public void setBizInfo(ConcurrentHashMap<String, JSONObject> concurrentHashMap) {
        this.bizInfo = concurrentHashMap;
    }

    public ConcurrentHashMap<String, Long> getPerformanceInfo() {
        return this.performanceInfo;
    }

    public void setPerformanceInfo(ConcurrentHashMap<String, Long> concurrentHashMap) {
        this.performanceInfo = concurrentHashMap;
    }

    public ConcurrentHashMap<String, String> getPropertyInfo() {
        return this.propertyInfo;
    }

    public void setPropertyInfo(ConcurrentHashMap<String, String> concurrentHashMap) {
        this.propertyInfo = concurrentHashMap;
    }

    public HashMap<String, String> getFirstScreenInfo() {
        return this.firstScreenInfo;
    }

    public void setFirstScreenInfo(HashMap<String, String> map) {
        this.firstScreenInfo = map;
    }
}
