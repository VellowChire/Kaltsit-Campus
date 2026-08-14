package com.alibaba.analytics.core.selfmonitor.exception;

import android.content.Context;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.utils.AppInfoUtil;
import com.alibaba.analytics.utils.StringUtils;
import com.alibaba.appmonitor.delegate.SdkMeta;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.appmonitor.event.UTEvent;
import com.alibaba.appmonitor.pool.BalancedPool;
import com.alibaba.appmonitor.pool.ReuseJSONArray;
import com.alibaba.appmonitor.pool.ReuseJSONObject;
import com.alibaba.appmonitor.util.UTUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ExceptionEventBuilder {

    public enum ExceptionType {
        UT,
        AP,
        COMMON
    }

    public static void log(ExceptionType exceptionType, Throwable th) {
        if (th != null) {
            try {
                UTEvent uTEvent = (UTEvent) BalancedPool.getInstance().poll(UTEvent.class, new Object[0]);
                EventType eventType = EventType.ALARM;
                uTEvent.eventId = eventType.getEventId();
                HashMap map = new HashMap();
                map.put(AtomString.ATOM_meta, SdkMeta.getSDKMetaData());
                ReuseJSONArray reuseJSONArray = (ReuseJSONArray) BalancedPool.getInstance().poll(ReuseJSONArray.class, new Object[0]);
                reuseJSONArray.add(simulateDumpAlarmEvent(exceptionType, th));
                map.put("data", reuseJSONArray);
                uTEvent.args.put(eventType.getAggregateEventArgsKey(), JSON.toJSONString(map));
                uTEvent.arg1 = "APPMONITOR";
                uTEvent.arg2 = getPoint(exceptionType);
                UTUtil.sendAppException(uTEvent);
                BalancedPool.getInstance().offer(reuseJSONArray);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    public static String getPoint(ExceptionType exceptionType) {
        if (ExceptionType.UT == exceptionType) {
            return "ut-exception";
        }
        if (ExceptionType.COMMON == exceptionType) {
            return "ut-common-exception";
        }
        return "sdk-exception";
    }

    public static JSONObject simulateDumpAlarmEvent(ExceptionType exceptionType, Throwable th) throws IOException {
        JSONObject jSONObject = (JSONObject) BalancedPool.getInstance().poll(ReuseJSONObject.class, new Object[0]);
        Context context = Variables.getInstance().getContext();
        if (context != null) {
            jSONObject.put("pname", (Object) AppInfoUtil.getCurProcessName(context));
        }
        jSONObject.put(UTDataCollectorNodeColumn.PAGE, (Object) "APPMONITOR");
        jSONObject.put("monitorPoint", (Object) getPoint(exceptionType));
        jSONObject.put("arg", (Object) th.getClass().getSimpleName());
        jSONObject.put(TLogEventConst.PARAM_UPLOAD_SUCCESS_COUNT, (Object) 0);
        jSONObject.put("failCount", (Object) 1);
        ArrayList arrayList = new ArrayList();
        String errorMsg = getErrorMsg(th);
        if (errorMsg != null) {
            JSONObject jSONObject2 = (JSONObject) BalancedPool.getInstance().poll(ReuseJSONObject.class, new Object[0]);
            jSONObject2.put("errorCode", (Object) errorMsg);
            jSONObject2.put("errorCount", (Object) 1);
            arrayList.add(jSONObject2);
        }
        jSONObject.put(AtomString.ATOM_errors, (Object) arrayList);
        return jSONObject;
    }

    public static String getErrorMsg(Throwable th) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append(th.getClass().getName());
        StackTraceElement[] stackTrace = th.getStackTrace();
        if (stackTrace != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                sb.append(stackTraceElement.toString());
            }
        }
        String string = sb.toString();
        return StringUtils.isBlank(string) ? th.toString() : string;
    }
}
