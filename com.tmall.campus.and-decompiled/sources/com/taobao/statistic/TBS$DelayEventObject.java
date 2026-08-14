package com.taobao.statistic;

import java.util.Properties;

/* JADX INFO: loaded from: classes6.dex */
public class TBS$DelayEventObject {
    public long mTimestamp = 0;
    public Properties mProperties = null;
    public String mBeginOrEnd = "begin";

    public void setTimestamp(long j) {
        this.mTimestamp = j;
    }

    public long getTimestamp() {
        return this.mTimestamp;
    }

    public void setProperties(Properties properties) {
        this.mProperties = properties;
    }

    public Properties getProperties() {
        return this.mProperties;
    }

    public void setBegin() {
        this.mBeginOrEnd = "begin";
    }

    public boolean isBegin() {
        return this.mBeginOrEnd.equals("begin");
    }
}
