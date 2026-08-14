package com.taobao.analysis.fulltrace;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import android.util.Pair;
import anet.channel.util.ALog;
import com.ali.user.open.core.util.ParamsConstants;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class NWFullTracePlugin extends WVApiPlugin {
    public static void register() {
        try {
            WVPluginManager.registerPlugin("NWFullTracePlugin", NWFullTracePlugin.class);
        } catch (Throwable unused) {
            ALog.m356e("falco.NWFullTracePlugin", "[register]error", null, new Object[0]);
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, final String str2, final WVCallBackContext wVCallBackContext) {
        if (!"commitModuleTrace".equals(str)) {
            return false;
        }
        ThreadPoolExecutorFactory.submitWVPluginTask(new Runnable() { // from class: com.taobao.analysis.fulltrace.NWFullTracePlugin.1
            @Override // java.lang.Runnable
            public void run() {
                NWFullTracePlugin.this.commitModuleTrace(str2, wVCallBackContext);
            }
        });
        return false;
    }

    public final void commitModuleTrace(String str, WVCallBackContext wVCallBackContext) {
        if (TextUtils.isEmpty(str)) {
            wVCallBackContext.error("params null.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(ParamsConstants.Key.PARAM_TRACE_ID);
            String string2 = jSONObject.getString("module");
            String strOptString = jSONObject.optString("tag");
            JSONObject jSONObject2 = jSONObject.getJSONObject("stages");
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONArray jSONArray = jSONObject2.getJSONArray(next);
                map.put(next, new Pair(Long.valueOf(jSONArray.getLong(0)), Long.valueOf(jSONArray.getLong(1))));
            }
            FullTraceAnalysis.getInstance().commitModuleTrace(string, string2, strOptString, map);
            wVCallBackContext.success();
        } catch (JSONException e) {
            ALog.m355e("falco.NWFullTracePlugin", "[commitModuleTrace]json error", null, e, new Object[0]);
            wVCallBackContext.error("JSON parse error.");
        } catch (Exception e2) {
            ALog.m355e("falco.NWFullTracePlugin", "[commitModuleTrace]error", null, e2, new Object[0]);
            wVCallBackContext.error("commitModuleTrace error.");
        }
    }
}
