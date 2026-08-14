package com.taobao.tao.log.logger;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.taobao.tao.log.LogCategory;
import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TLogNative;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class MetricLogger extends ILogger implements Serializable {
    public static final int METRIC_TRIGGER_LAUNCH = 1;
    public static final int METRIC_TRIGGER_MANUAL = 4;
    public static final int METRIC_TRIGGER_PAGE = 2;
    public static final int METRIC_TRIGGER_SCHEDULE = 3;
    public static final int METRIC_TYPE_APP = 1;
    public static final int METRIC_TYPE_CUSTOM = 2;
    private static final String TAG = "MetricLog";

    @JSONField(name = "id")
    private String pageID = null;

    @JSONField(name = TimeDisplaySetting.TIME_DISPLAY_SETTING)
    private long time = System.currentTimeMillis();

    @JSONField(name = "trigger")
    private int trigger;

    @JSONField(name = "type")
    private int type;

    public static MetricLogger builder(int type, int trigger) {
        return new MetricLogger(type, trigger);
    }

    private MetricLogger(int type, int trigger) {
        this.type = type;
        this.trigger = trigger;
    }

    public MetricLogger setPageID(String pageID) {
        this.pageID = pageID;
        return this;
    }

    public MetricLogger setTime(long time) {
        setData(TimeDisplaySetting.TIME_DISPLAY_SETTING, String.valueOf(time));
        return this;
    }

    public MetricLogger setData(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            if (this.data == null) {
                this.data = new HashMap();
            }
            this.data.putAll(map);
        }
        return this;
    }

    public MetricLogger setData(String key, String value) {
        if (this.data == null) {
            this.data = new HashMap();
        }
        this.data.put(key, value);
        return this;
    }

    public MetricLogger setData(Map.Entry<String, String> entry) {
        if (this.data == null) {
            this.data = new HashMap();
        }
        this.data.put(entry.getKey(), entry.getValue());
        return this;
    }

    @Override // com.taobao.tao.log.logger.ILogger
    public void log() {
        Map<String, String> map = this.data;
        if (map == null || map.isEmpty()) {
            return;
        }
        TLogNative.writeLog(LogCategory.MetricLog, LogLevel.I, TAG, "", toString());
    }

    public int getType() {
        return this.type;
    }

    public int getTrigger() {
        return this.trigger;
    }

    public String getPageID() {
        return this.pageID;
    }
}
