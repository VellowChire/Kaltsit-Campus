package com.taobao.monitor.procedure.model;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class Event {
    public final String name;
    public Map<String, Object> properties;
    public final long timestamp;

    public Event(String str, Map<String, Object> map) {
        this(str, System.currentTimeMillis());
        this.properties = map;
    }

    public Event(String str, long j) {
        this.name = str;
        this.timestamp = j;
    }

    public String name() {
        return this.name;
    }

    public long timestamp() {
        return this.timestamp;
    }

    public Map<String, Object> properties() {
        return this.properties;
    }

    public String toString() {
        return "Event{name='" + this.name + DinamicTokenizer.TokenSQ + ", timestamp=" + this.timestamp + DinamicTokenizer.TokenRBR;
    }
}
