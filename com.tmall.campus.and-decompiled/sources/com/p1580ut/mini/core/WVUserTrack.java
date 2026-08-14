package com.p1580ut.mini.core;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.util.Log;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.StringUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.UTHybridHelper;
import com.p1580ut.mini.internal.UTTeamWork;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class WVUserTrack extends WVApiPlugin {
    private Context getContextWrapper() {
        Context baseContext = this.mContext;
        try {
            if (baseContext instanceof Activity) {
                return baseContext;
            }
            if (baseContext instanceof MutableContextWrapper) {
                baseContext = ((MutableContextWrapper) baseContext).getBaseContext();
            }
            return !(baseContext instanceof Activity) ? this.mContext : baseContext;
        } catch (Throwable unused) {
            return this.mContext;
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) throws IllegalAccessException, InstantiationException {
        if ("toUT".equals(str)) {
            toUT(str2, wVCallBackContext);
            return true;
        }
        if ("toUT2".equalsIgnoreCase(str)) {
            toUT2(str2, wVCallBackContext);
            return true;
        }
        if ("turnOnUTRealtimeDebug".equals(str)) {
            turnOnUTRealtimeDebug(str2, wVCallBackContext);
            return true;
        }
        if ("turnOffUTRealtimeDebug".equals(str)) {
            turnOffUTRealtimeDebug(str2, wVCallBackContext);
            return true;
        }
        if ("turnOnRealtimeDebug".equals(str)) {
            turnOnAppMonitorRealtimeDebug(str2, wVCallBackContext);
            return true;
        }
        if ("turnOffRealtimeDebug".equals(str)) {
            turnOffAppMonitorRealtimeDebug(str2, wVCallBackContext);
            return true;
        }
        if ("selfCheck".equals(str)) {
            selfCheck(str2, wVCallBackContext);
            return true;
        }
        if ("skipPage".equals(str)) {
            Logger.m1865d("WVUserTrack", "skipPage");
            try {
                UTAnalytics.getInstance().getDefaultTracker().skipPage(getContextWrapper());
                wVCallBackContext.success();
            } catch (Throwable unused) {
                wVCallBackContext.error();
            }
            return true;
        }
        if ("updateNextPageUtparam".equals(str)) {
            Logger.m1865d("WVUserTrack", "updateNextPageUtparam params", str2);
            try {
                UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparam(str2);
                wVCallBackContext.success();
            } catch (Throwable unused2) {
                wVCallBackContext.error();
            }
            return true;
        }
        if ("updateSessionProperties".equals(str)) {
            Logger.m1865d("WVUserTrack", "updateSessionProperties params", str2);
            try {
                UTAnalytics.getInstance().updateSessionProperties(transStringToMap(str2));
                wVCallBackContext.success();
            } catch (Throwable unused3) {
                wVCallBackContext.error();
            }
            return true;
        }
        if (!"updatePageProperties".equals(str)) {
            return false;
        }
        Logger.m1865d("WVUserTrack", "updatePageProperties");
        try {
            UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(getContextWrapper(), transStringToMap(str2));
            wVCallBackContext.success();
        } catch (Throwable unused4) {
            wVCallBackContext.error();
        }
        return true;
    }

    public final void toUT(String str, WVCallBackContext wVCallBackContext) throws IllegalAccessException, InstantiationException {
        Map<String, String> mapTransStringToMap;
        Context contextWrapper = getContextWrapper();
        if (contextWrapper != null && (mapTransStringToMap = transStringToMap(str)) != null) {
            UTHybridHelper.getInstance().h5UT(mapTransStringToMap, contextWrapper);
        }
        wVCallBackContext.success();
    }

    public void toUT2(String str, WVCallBackContext wVCallBackContext) throws IllegalAccessException, InstantiationException {
        Map<String, String> mapTransStringToMap;
        Context contextWrapper = getContextWrapper();
        if (contextWrapper != null && (mapTransStringToMap = transStringToMap(str)) != null) {
            UTHybridHelper.getInstance().h5UT2(mapTransStringToMap, contextWrapper);
        }
        wVCallBackContext.success();
    }

    private Map<String, String> transStringToMap(String str) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!StringUtils.isEmpty(next)) {
                    String string = jSONObject.getString(next);
                    if (!StringUtils.isEmpty(string)) {
                        map.put(next, string);
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return map;
    }

    public final void selfCheck(String str, WVCallBackContext wVCallBackContext) {
        if (isEmpty(str)) {
            return;
        }
        try {
            String string = JSON.parseObject(str).get("utap_sample").toString();
            Log.i("selfCheck", "utap_sample:" + string);
            String strSelfCheck = UTAnalytics.getInstance().selfCheck(string);
            Log.i("selfCheck", "result:" + strSelfCheck);
            WVResult wVResult = new WVResult();
            wVResult.addData("result", strSelfCheck);
            wVCallBackContext.success(wVResult);
        } catch (com.alibaba.fastjson.JSONException unused) {
            wVCallBackContext.error();
        }
    }

    public final void turnOnUTRealtimeDebug(String str, WVCallBackContext wVCallBackContext) {
        if (!isEmpty(str)) {
            try {
                com.alibaba.fastjson.JSONObject object = JSON.parseObject(str);
                Set<String> setKeySet = object.keySet();
                HashMap map = new HashMap();
                if (setKeySet != null && setKeySet.size() > 0) {
                    for (String str2 : setKeySet) {
                        map.put(str2, object.get(str2).toString());
                    }
                    UTTeamWork.getInstance().turnOnRealTimeDebug(map);
                }
            } catch (com.alibaba.fastjson.JSONException unused) {
                wVCallBackContext.error();
            }
        }
        wVCallBackContext.success();
    }

    public final void turnOffUTRealtimeDebug(String str, WVCallBackContext wVCallBackContext) {
        try {
            UTTeamWork.getInstance().turnOffRealTimeDebug();
        } catch (com.alibaba.fastjson.JSONException unused) {
            wVCallBackContext.error();
        }
        wVCallBackContext.success();
    }

    public final void turnOnAppMonitorRealtimeDebug(String str, WVCallBackContext wVCallBackContext) {
        if (!isEmpty(str)) {
            try {
                com.alibaba.fastjson.JSONObject object = JSON.parseObject(str);
                Set<String> setKeySet = object.keySet();
                HashMap map = new HashMap();
                if (setKeySet != null && setKeySet.size() > 0) {
                    for (String str2 : setKeySet) {
                        map.put(str2, object.get(str2).toString());
                    }
                    AppMonitor.turnOnRealTimeDebug(map);
                }
            } catch (com.alibaba.fastjson.JSONException unused) {
                wVCallBackContext.error();
            }
        }
        wVCallBackContext.success();
    }

    public final void turnOffAppMonitorRealtimeDebug(String str, WVCallBackContext wVCallBackContext) {
        try {
            AppMonitor.turnOffRealTimeDebug();
        } catch (com.alibaba.fastjson.JSONException unused) {
            wVCallBackContext.error();
        }
        wVCallBackContext.success();
    }

    private boolean isEmpty(String str) {
        return str == null || "".equals(str);
    }
}
