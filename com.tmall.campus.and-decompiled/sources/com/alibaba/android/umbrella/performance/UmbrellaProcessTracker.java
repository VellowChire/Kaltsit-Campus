package com.alibaba.android.umbrella.performance;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.alibaba.android.umbrella.performance.ProcessEvent;
import com.alibaba.android.umbrella.trace.UmbrellaSimple;
import com.alibaba.android.umbrella.trace.UmbrellaUtils;
import java.lang.Thread;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class UmbrellaProcessTracker {
    private static Handler trackHandler;
    private static HandlerThread trackHandlerThread = new HandlerThread("Umbrella-Performance-Trace-thread");
    private static final ConcurrentHashMap<String, Long> sPageList = new ConcurrentHashMap<>();

    private static synchronized void init() {
        if (trackHandlerThread.getState() == Thread.State.NEW) {
            trackHandlerThread.start();
            trackHandler = new Handler(trackHandlerThread.getLooper()) { // from class: com.alibaba.android.umbrella.performance.UmbrellaProcessTracker.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    super.handleMessage(message);
                    ProcessEvent processEvent = (ProcessEvent) message.obj;
                    int i = processEvent.eventType;
                    if (i == 3) {
                        ProcessRecord.recordProcess(processEvent);
                        return;
                    }
                    if (i == 4) {
                        ProcessRecord.recordSubProcess(processEvent);
                        return;
                    }
                    if (i == 1) {
                        ProcessRecord.register(processEvent);
                        return;
                    }
                    if (i == 2) {
                        ProcessRecord.recordArgs(processEvent);
                        return;
                    }
                    if (i == 5) {
                        ProcessRecord.commitPerformance(processEvent);
                        return;
                    }
                    if (i == 7) {
                        ProcessRecord.setChildBizName(processEvent);
                    } else if (i == 6) {
                        ProcessRecord.addAbInfo(processEvent);
                    } else if (i == 8) {
                        ProcessRecord.recordOtherProcess(processEvent);
                    }
                }
            };
        }
    }

    public static void register(String str) {
        if (UmbrellaUtils.checkForceCloseAndBizName(str)) {
            return;
        }
        if ((UmbrellaSimple.isOpenGrayReport() && UmbrellaSimple.getIsGrayVersion()) || UmbrellaSimple.getPerformancePageSampleResult(str)) {
            if (trackHandlerThread.getState() == Thread.State.NEW) {
                init();
            }
            recordBiz(str);
            sendProcessEvent(new ProcessEvent.ProcessEventBuilder(str).eventType(1).build());
        }
    }

    public static void commit(String str) {
        if (UmbrellaUtils.checkForceCloseAndBizName(str) || !isContainBiz(str)) {
            return;
        }
        removeBiz(str);
        sendProcessEvent(new ProcessEvent.ProcessEventBuilder(str, 0L).eventType(5).build());
    }

    public static void addProcess(String str, UmbrellaProcess umbrellaProcess, long j) {
        if (UmbrellaUtils.checkForceCloseAndBizName(str) || umbrellaProcess == null || !isContainBiz(str)) {
            return;
        }
        sendProcessEvent(new ProcessEvent.ProcessEventBuilder(str).eventType(3).umbrellaProcess(umbrellaProcess).costTime(j).build());
    }

    public static void addSubProcess(String str, UmbrellaProcess umbrellaProcess, String str2, long j) {
        if (UmbrellaUtils.checkForceCloseAndBizName(str) || umbrellaProcess == null || TextUtils.isEmpty(str2) || !isContainBiz(str)) {
            return;
        }
        sendProcessEvent(new ProcessEvent.ProcessEventBuilder(str).eventType(4).umbrellaProcess(umbrellaProcess).eventPoint(str2).costTime(j).build());
    }

    public static void addArgs(String str, Map<String, String> map) {
        if (UmbrellaUtils.checkForceCloseAndBizName(str) || map == null || map.size() < 1 || !isContainBiz(str)) {
            return;
        }
        sendProcessEvent(new ProcessEvent.ProcessEventBuilder(str).eventType(2).args(map).build());
    }

    public static void addArgs(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        HashMap map = new HashMap();
        map.put(str2, str3);
        addArgs(str, map);
    }

    public static void setChildBizName(String str, String str2) {
        if (UmbrellaUtils.checkForceCloseAndBizName(str) || TextUtils.isEmpty(str2) || !isContainBiz(str)) {
            return;
        }
        sendProcessEvent(new ProcessEvent.ProcessEventBuilder(str).eventType(7).childBizName(str2).build());
    }

    public static void addAbTestInfo(String str, String str2, String str3) {
        if (UmbrellaUtils.checkForceCloseAndBizName(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || !isContainBiz(str)) {
            return;
        }
        sendProcessEvent(new ProcessEvent.ProcessEventBuilder(str).eventType(6).abId(str2).abBucket(str3).build());
    }

    public static void addPageLoad(String str, long j) {
        if (UmbrellaUtils.checkForceCloseAndBizName(str) || !isContainBiz(str)) {
            return;
        }
        sendProcessEvent(new ProcessEvent.ProcessEventBuilder(str).eventType(3).umbrellaProcess(UmbrellaProcess.PAGELOAD).costTime(j).build());
    }

    public static void addOtherProcess(String str, String str2, long j) {
        if (UmbrellaUtils.checkForceCloseAndBizName(str) || TextUtils.isEmpty(str2) || !isContainBiz(str)) {
            return;
        }
        sendProcessEvent(new ProcessEvent.ProcessEventBuilder(str).eventType(8).costTime(j).eventPoint(str2).build());
    }

    private static void sendProcessEvent(ProcessEvent processEvent) {
        Handler handler = trackHandler;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage();
            messageObtainMessage.obj = processEvent;
            trackHandler.sendMessage(messageObtainMessage);
        }
    }

    private static boolean isContainBiz(String str) {
        Long l;
        ConcurrentHashMap<String, Long> concurrentHashMap = sPageList;
        if (!concurrentHashMap.containsKey(str) || (l = concurrentHashMap.get(str)) == null) {
            return false;
        }
        if (System.currentTimeMillis() - l.longValue() < 20000) {
            return true;
        }
        removeBiz(str);
        return false;
    }

    private static void recordBiz(String str) {
        sPageList.put(str, Long.valueOf(System.currentTimeMillis()));
    }

    private static void removeBiz(String str) {
        sPageList.remove(str);
    }
}
