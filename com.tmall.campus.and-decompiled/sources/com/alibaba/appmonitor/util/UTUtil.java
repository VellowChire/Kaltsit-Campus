package com.alibaba.appmonitor.util;

import com.alibaba.analytics.core.model.Log;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.core.store.LogStoreMgr;
import com.alibaba.appmonitor.delegate.AppMonitorDelegate;
import com.alibaba.appmonitor.delegate.SdkMeta;
import com.alibaba.appmonitor.event.Event;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.appmonitor.event.UTEvent;
import com.alibaba.appmonitor.model.UTDimensionValueSet;
import com.alibaba.appmonitor.pool.BalancedPool;
import com.alibaba.appmonitor.pool.ReuseJSONArray;
import com.alibaba.fastjson.JSON;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class UTUtil {
    public static void uploadEvent(Map<UTDimensionValueSet, List<Event>> map) {
        Integer eventId;
        for (Map.Entry<UTDimensionValueSet, List<Event>> entry : map.entrySet()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            UTDimensionValueSet key = entry.getKey();
            List<Event> value = entry.getValue();
            if (value.size() != 0 && (eventId = key.getEventId()) != null) {
                EventType eventType = EventType.getEventType(eventId.intValue());
                int i = 0;
                UTEvent uTEvent = (UTEvent) BalancedPool.getInstance().poll(UTEvent.class, new Object[0]);
                uTEvent.eventId = eventId.intValue();
                uTEvent.args.putAll(AppMonitorDelegate.getGlobalArgsMap());
                if (key.getMap() != null) {
                    uTEvent.args.putAll(key.getMap());
                    uTEvent.args.remove("commitDay");
                }
                HashMap map2 = new HashMap();
                map2.put(AtomString.ATOM_meta, SdkMeta.getSDKMetaData());
                ReuseJSONArray reuseJSONArray = (ReuseJSONArray) BalancedPool.getInstance().poll(ReuseJSONArray.class, new Object[0]);
                for (Event event : value) {
                    reuseJSONArray.add(event.dumpToJSONObject());
                    if (i == 0) {
                        sb.append(event.module);
                        sb2.append(event.monitorPoint);
                    } else {
                        sb.append(SymbolExpUtil.SYMBOL_COMMA);
                        sb.append(event.module);
                        sb2.append(SymbolExpUtil.SYMBOL_COMMA);
                        sb2.append(event.monitorPoint);
                    }
                    i++;
                    BalancedPool.getInstance().offer(event);
                }
                map2.put("data", reuseJSONArray);
                uTEvent.args.put(eventType.getAggregateEventArgsKey(), JSON.toJSONString(map2));
                String string = sb.toString();
                String string2 = sb2.toString();
                uTEvent.args.put(LogField.ARG1.toString(), string);
                uTEvent.args.put(LogField.ARG2.toString(), string2);
                uTEvent.arg1 = string;
                uTEvent.arg2 = string2;
                sendUTEventWithPlugin(uTEvent);
                BalancedPool.getInstance().offer(reuseJSONArray);
            }
            BalancedPool.getInstance().offer(key);
        }
    }

    public static void sendRealDebugEvent(UTDimensionValueSet uTDimensionValueSet, Event event) {
        Integer eventId = uTDimensionValueSet.getEventId();
        if (eventId != null) {
            EventType eventType = EventType.getEventType(eventId.intValue());
            UTEvent uTEvent = (UTEvent) BalancedPool.getInstance().poll(UTEvent.class, new Object[0]);
            uTEvent.eventId = 6699;
            uTEvent.arg1 = event.module;
            uTEvent.arg2 = event.monitorPoint;
            uTEvent.args.putAll(AppMonitorDelegate.getGlobalArgsMap());
            if (uTDimensionValueSet.getMap() != null) {
                uTEvent.args.putAll(uTDimensionValueSet.getMap());
                uTEvent.args.remove("commitDay");
            }
            HashMap map = new HashMap();
            map.put(AtomString.ATOM_meta, SdkMeta.getSDKMetaData());
            map.put("_event_id", eventId);
            ReuseJSONArray reuseJSONArray = (ReuseJSONArray) BalancedPool.getInstance().poll(ReuseJSONArray.class, new Object[0]);
            reuseJSONArray.add(event.dumpToJSONObject());
            BalancedPool.getInstance().offer(event);
            map.put("data", reuseJSONArray);
            uTEvent.args.put(eventType.getAggregateEventArgsKey(), JSON.toJSONString(map));
            uTEvent.args.put(LogField.EVENTID.toString(), String.valueOf(6699));
            sendUTEventWithPlugin(uTEvent);
            BalancedPool.getInstance().offer(reuseJSONArray);
        }
    }

    public static void sendAppException(UTEvent uTEvent) {
        if (uTEvent == null) {
            return;
        }
        LogStoreMgr.getInstance().add(new Log(uTEvent.page, String.valueOf(uTEvent.eventId), uTEvent.arg1, uTEvent.arg2, uTEvent.arg3, uTEvent.args));
        BalancedPool.getInstance().offer(uTEvent);
    }

    public static void sendUTEventWithPlugin(UTEvent uTEvent) {
        LogStoreMgr.getInstance().add(new Log(uTEvent.page, String.valueOf(uTEvent.eventId), uTEvent.arg1, uTEvent.arg2, uTEvent.arg3, uTEvent.args));
        BalancedPool.getInstance().offer(uTEvent);
    }
}
