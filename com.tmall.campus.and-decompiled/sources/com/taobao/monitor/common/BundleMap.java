package com.taobao.monitor.common;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class BundleMap implements Serializable {
    private final Map<String, Object> data;

    public BundleMap(Map<String, Object> map) {
        this.data = map;
    }

    public Map<String, Object> getData() {
        return this.data;
    }
}
