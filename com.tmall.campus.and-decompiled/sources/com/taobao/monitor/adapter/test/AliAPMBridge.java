package com.taobao.monitor.adapter.test;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.procedure.IProcedure;
import com.taobao.monitor.procedure.ProcedureManagerProxy;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class AliAPMBridge extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("beginSubtask".equals(str)) {
            return beginSubtask(str2, wVCallBackContext);
        }
        if ("endSubtask".equals(str)) {
            return endSubtask(str2, wVCallBackContext);
        }
        if ("addSubTask".equals(str)) {
            return addSubTask(str2, wVCallBackContext);
        }
        return false;
    }

    public final boolean beginSubtask(String str, WVCallBackContext wVCallBackContext) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject object = JSON.parseObject(str);
            String string = object.getString("taskName");
            long jLongValue = object.getLong("beginTimestamp").longValue();
            if (TextUtils.isEmpty(string)) {
                wVCallBackContext.error("'taskName' Parameter missing");
                return false;
            }
            if (jLongValue <= 0) {
                wVCallBackContext.error("'beginTimestamp' Parameter invalid");
                return false;
            }
            Object webview = wVCallBackContext.getWebview();
            if (webview instanceof View) {
                ProcedureManagerProxy.PROXY.getProcedure((View) webview).onSubTaskBegin(string, TimeUtils.currentTimeToUptime(jLongValue));
                return true;
            }
            wVCallBackContext.error("IWVWebView invalid");
            return false;
        } catch (Exception e) {
            wVCallBackContext.error(e.getMessage());
            return false;
        }
    }

    public final boolean endSubtask(String str, WVCallBackContext wVCallBackContext) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject object = JSON.parseObject(str);
            String string = object.getString("taskName");
            long jLongValue = object.getLong("endTimestamp").longValue();
            JSONObject jSONObject = object.getJSONObject("extra");
            if (TextUtils.isEmpty(string)) {
                wVCallBackContext.error("'taskName' Parameter missing");
                return false;
            }
            if (jLongValue <= 0) {
                wVCallBackContext.error("'endTimestamp' Parameter invalid");
                return false;
            }
            Object webview = wVCallBackContext.getWebview();
            if (webview instanceof View) {
                ProcedureManagerProxy.PROXY.getProcedure((View) webview).onSubTaskSuccess(string, TimeUtils.currentTimeToUptime(jLongValue), jSONObject == null ? null : (Map) JSON.toJavaObject(jSONObject, Map.class));
                return true;
            }
            wVCallBackContext.error("IWVWebView invalid");
            return false;
        } catch (Exception e) {
            wVCallBackContext.error(e.getMessage());
            return false;
        }
    }

    public final boolean addSubTask(String str, WVCallBackContext wVCallBackContext) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject object = JSON.parseObject(str);
            String string = object.getString("taskName");
            long jLongValue = object.getLong("beginTimestamp").longValue();
            long jLongValue2 = object.getLong("endTimestamp").longValue();
            JSONObject jSONObject = object.getJSONObject("extra");
            if (TextUtils.isEmpty(string)) {
                wVCallBackContext.error("'taskName' Parameter missing");
                return false;
            }
            if (jLongValue <= 0) {
                wVCallBackContext.error("'beginTimestamp' Parameter invalid");
                return false;
            }
            if (jLongValue2 <= 0) {
                wVCallBackContext.error("'endTimestamp' Parameter invalid");
                return false;
            }
            Object webview = wVCallBackContext.getWebview();
            if (webview instanceof View) {
                Map<String, Object> map = jSONObject == null ? null : (Map) JSON.toJavaObject(jSONObject, Map.class);
                IProcedure procedure = ProcedureManagerProxy.PROXY.getProcedure((View) webview);
                procedure.onSubTaskBegin(string, TimeUtils.currentTimeToUptime(jLongValue));
                procedure.onSubTaskSuccess(string, TimeUtils.currentTimeToUptime(jLongValue2), map);
                return true;
            }
            wVCallBackContext.error("IWVWebView invalid");
            return false;
        } catch (Exception e) {
            wVCallBackContext.error(e.getMessage());
            return false;
        }
    }
}
