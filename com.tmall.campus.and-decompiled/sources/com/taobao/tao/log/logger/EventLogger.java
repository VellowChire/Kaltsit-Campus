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
public class EventLogger extends ILogger implements Serializable {
    public static final int EVENT_TYPE_BACKGROUND = 3;
    public static final int EVENT_TYPE_CHANGE = 6;
    public static final int EVENT_TYPE_CLICK = 7;
    public static final int EVENT_TYPE_CUSTOM = 8;
    public static final int EVENT_TYPE_EXCEPTION = 5;
    public static final int EVENT_TYPE_FOREGROUND = 2;
    public static final int EVENT_TYPE_LAUNCH = 1;
    public static final int EVENT_TYPE_NET_CHANGE = 4;
    protected static final String TAG = "EventLog";

    @JSONField(name = "type")
    private int eventType;

    @JSONField(name = "id")
    private String pageID = null;

    public static EventLogger builder(int eventType) {
        return new EventLogger(eventType);
    }

    public EventLogger(int eventType) {
        this.eventType = eventType;
    }

    public EventLogger setTime(long time) {
        setData(TimeDisplaySetting.TIME_DISPLAY_SETTING, String.valueOf(time));
        return this;
    }

    public EventLogger setPageID(String pageID) {
        this.pageID = pageID;
        return this;
    }

    public EventLogger setData(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            if (this.data == null) {
                this.data = new HashMap();
            }
            this.data.putAll(map);
        }
        return this;
    }

    public EventLogger setData(String key, String value) {
        if (this.data == null) {
            this.data = new HashMap();
        }
        this.data.put(key, value);
        return this;
    }

    public EventLogger setData(Map.Entry<String, String> entry) {
        if (this.data == null) {
            this.data = new HashMap();
        }
        this.data.put(entry.getKey(), entry.getValue());
        return this;
    }

    @Override // com.taobao.tao.log.logger.ILogger
    public void log() {
        TLogNative.writeLog(LogCategory.EventLog, LogLevel.I, TAG, "", toString());
    }

    public int getEventType() {
        return this.eventType;
    }

    public String getPageID() {
        return this.pageID;
    }
}
