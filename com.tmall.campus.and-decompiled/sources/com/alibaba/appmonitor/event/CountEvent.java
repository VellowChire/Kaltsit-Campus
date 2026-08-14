package com.alibaba.appmonitor.event;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex_framework.monitor.MUSMonitor;

/* JADX INFO: loaded from: classes2.dex */
public class CountEvent extends Event {
    public int count;
    public double value;

    public synchronized void addValue(double d, Long l) {
        this.value += d;
        this.count++;
        super.commit(l);
    }

    @Override // com.alibaba.appmonitor.event.Event
    public synchronized JSONObject dumpToJSONObject() {
        JSONObject jSONObjectDumpToJSONObject;
        jSONObjectDumpToJSONObject = super.dumpToJSONObject();
        jSONObjectDumpToJSONObject.put(MUSMonitor.MODULE_MEASURE_KEY_COUNT, (Object) Integer.valueOf(this.count));
        jSONObjectDumpToJSONObject.put("value", (Object) Double.valueOf(this.value));
        return jSONObjectDumpToJSONObject;
    }

    @Override // com.alibaba.appmonitor.event.Event, com.alibaba.appmonitor.pool.Reusable
    public synchronized void fill(Object... objArr) {
        super.fill(objArr);
        this.value = 0.0d;
        this.count = 0;
    }
}
