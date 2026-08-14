package com.taobao.tao.log;

/* JADX INFO: loaded from: classes6.dex */
public enum LogCategory {
    CodeLog("CodeLog", 1),
    TraceEventLog("TraceEventLog", 2),
    SceneLog("SceneLog", 3),
    PageLog("PageLog", 4),
    EventLog("EventLog", 5),
    MetricLog("MetricLog", 6),
    SpanLog("SpanLog", 7);

    private int index;
    private String name;

    LogCategory(String name, int index) {
        this.name = name;
        this.index = index;
    }

    public String getName() {
        return this.name;
    }

    public int getIndex() {
        return this.index;
    }

    public static String getName(int index) {
        for (LogCategory logCategory : values()) {
            if (logCategory.getIndex() == index) {
                return logCategory.name;
            }
        }
        return null;
    }
}
