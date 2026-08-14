package com.taobao.tao.log;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class TTraceLog {
    public static final int CLICK_EVENT = 1;
    public static final int COMMON_EVENT = 0;
    public static final String EVENT_CODE_OK = "0";
    public static final int NET_EVENT = 2;
    private static final String TAG = "TTraceLog";

    public static void event(String cntID, String refID, String module, String tag, long eventTime, String eventName, String eventCode, String codeMsg, int eventType, String bizCode, String ext) {
        eventInternal(LogLevel.I, cntID, refID, module, tag, "", eventTime, eventName, eventCode, codeMsg, eventType, bizCode, ext);
    }

    public static void event(String cntID, String refID, String module, String tag, long eventTime, String eventName, String eventCode, String codeMsg, int eventType, String ext) {
        event(cntID, refID, module, tag, eventTime, eventName, eventCode, codeMsg, eventType, "", ext);
    }

    public static void event(String cntID, String refID, String module, long eventTime, String eventName, String eventCode, String codeMsg, String ext) {
        event(cntID, refID, module, "", eventTime, eventName, eventCode, codeMsg, 0, ext);
    }

    public static void debugEvent(String cntID, String refID, String module, String tag, long eventTime, String eventName, String eventCode, String codeMsg, int eventType, String bizCode, String ext) {
        eventInternal(LogLevel.D, cntID, refID, module, tag, "", eventTime, eventName, eventCode, codeMsg, eventType, bizCode, ext);
    }

    public static void debugEvent(String cntID, String refID, String module, String tag, long eventTime, String eventName, String eventCode, String codeMsg, int eventType, String ext) {
        debugEvent(cntID, refID, module, tag, eventTime, eventName, eventCode, codeMsg, eventType, "", ext);
    }

    public static void debugEvent(String cntID, String refID, String module, long eventTime, String eventName, String eventCode, String codeMsg, String ext) {
        debugEvent(cntID, refID, module, "", eventTime, eventName, eventCode, codeMsg, 0, ext);
    }

    public static void event(LogLevel level, String cntID, String refID, String module, String tag, long eventTime, String eventName, String eventCode, String codeMsg, int eventType, String bizCode, String ext) {
        eventInternal(level, cntID, refID, module, tag, "", eventTime, eventName, eventCode, codeMsg, eventType, bizCode, ext);
    }

    private static void eventInternal(LogLevel level, String cntID, String refID, String module, String tag, String sceneID, long eventTime, String eventName, String eventCode, String codeMsg, int eventType, String bizCode, String ext) {
        try {
            TLogNative.writeTraceLog(level, module, tag, cntID, refID, sceneID, eventTime, eventName, eventCode, codeMsg, eventType, bizCode, ext);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
