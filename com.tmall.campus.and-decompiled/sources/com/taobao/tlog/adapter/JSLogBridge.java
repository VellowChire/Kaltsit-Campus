package com.taobao.tlog.adapter;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.StrategyEventDBModel;
import com.taobao.tao.log.LogLevel;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class JSLogBridge extends WVApiPlugin {
    private static final String GETLOGLEVEL = "getLogLevel";
    private static final String LOGD = "logd";
    private static final String LOGE = "loge";
    private static final String LOGI = "logi";
    private static final String LOGV = "logv";
    private static final String LOGW = "logw";
    private static final String TRACE_D = "traced";
    private static final String TRACE_I = "tracei";
    private static final String tlogBridgeName = "tlogBridge";

    public static void init() {
        WVPluginManager.registerPlugin(tlogBridgeName, JSLogBridge.class, true);
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (!TextUtils.isEmpty(str) && wVCallBackContext != null) {
            if (GETLOGLEVEL.equals(str)) {
                WVResult wVResult = new WVResult();
                wVResult.addData("logLevel", AdapterForTLog.getLogLevel());
                wVCallBackContext.success(wVResult);
                return true;
            }
            if (LOGV.equals(str)) {
                logv(str2, wVCallBackContext);
                return true;
            }
            if (LOGD.equals(str)) {
                logd(str2, wVCallBackContext);
                return true;
            }
            if (LOGI.equals(str)) {
                logi(str2, wVCallBackContext);
                return true;
            }
            if (LOGW.equals(str)) {
                logw(str2, wVCallBackContext);
                return true;
            }
            if (LOGE.equals(str)) {
                loge(str2, wVCallBackContext);
                return true;
            }
            if (TRACE_I.equals(str)) {
                traceLog(LogLevel.I, str2, wVCallBackContext);
                return true;
            }
            if (TRACE_D.equals(str)) {
                traceLog(LogLevel.D, str2, wVCallBackContext);
                return true;
            }
        }
        return false;
    }

    public void logv(String str, WVCallBackContext wVCallBackContext) {
        LogBody log = getLog(str);
        if (log != null) {
            AdapterForTLog.logv(log.tag, str);
            wVCallBackContext.success();
        } else {
            wVCallBackContext.error("the tag is null!");
        }
    }

    public void logd(String str, WVCallBackContext wVCallBackContext) {
        LogBody log = getLog(str);
        if (log != null) {
            AdapterForTLog.logd(log.tag, str);
            wVCallBackContext.success();
        } else {
            wVCallBackContext.error("the tag is null!");
        }
    }

    public void logi(String str, WVCallBackContext wVCallBackContext) {
        LogBody log = getLog(str);
        if (log != null) {
            AdapterForTLog.logi(log.tag, str);
            wVCallBackContext.success();
        } else {
            wVCallBackContext.error("the tag is null!");
        }
    }

    public void logw(String str, WVCallBackContext wVCallBackContext) {
        LogBody log = getLog(str);
        if (log != null) {
            AdapterForTLog.logw(log.tag, str);
            wVCallBackContext.success();
        } else {
            wVCallBackContext.error("the tag is null!");
        }
    }

    public void loge(String str, WVCallBackContext wVCallBackContext) {
        LogBody log = getLog(str);
        if (log != null) {
            AdapterForTLog.loge(log.tag, str);
            wVCallBackContext.success();
        } else {
            wVCallBackContext.error("the tag is null!");
        }
    }

    private void traceLog(LogLevel logLevel, String str, WVCallBackContext wVCallBackContext) {
        try {
            if (TextUtils.isEmpty(str)) {
                wVCallBackContext.error("the content is null!");
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("cntID", "");
            String strOptString2 = jSONObject.optString("refID", "");
            String strOptString3 = jSONObject.optString("module", "");
            String strOptString4 = jSONObject.optString("tag", "");
            long jOptLong = jSONObject.optLong(StrategyEventDBModel.COLUMN_EVENT_TIME, System.currentTimeMillis());
            String strOptString5 = jSONObject.optString("eventName", "");
            String strOptString6 = jSONObject.optString(StrategyEventDBModel.COLUMN_EVENT_CODE, "");
            String strOptString7 = jSONObject.optString("codeMsg", "");
            int iOptInt = jSONObject.optInt("eventType", 0);
            String strOptString8 = jSONObject.optString("bizCode", "");
            String strOptString9 = jSONObject.optString("ext", "");
            if (TextUtils.isEmpty(strOptString5)) {
                wVCallBackContext.error("the eventName is null!");
                return;
            }
            if (C209831.$SwitchMap$com$taobao$tao$log$LogLevel[logLevel.ordinal()] == 1) {
                AdapterForTraceLog.event(strOptString, strOptString2, strOptString3, strOptString4, jOptLong, strOptString5, strOptString6, strOptString7, iOptInt, strOptString8, strOptString9);
            } else {
                AdapterForTraceLog.debugEvent(strOptString, strOptString2, strOptString3, strOptString4, jOptLong, strOptString5, strOptString6, strOptString7, iOptInt, strOptString8, strOptString9);
            }
            wVCallBackContext.success();
        } catch (JSONException e) {
            e.printStackTrace();
            wVCallBackContext.error("the json is invalid!");
        }
    }

    /* JADX INFO: renamed from: com.taobao.tlog.adapter.JSLogBridge$1 */
    public static /* synthetic */ class C209831 {
        static final /* synthetic */ int[] $SwitchMap$com$taobao$tao$log$LogLevel;

        static {
            int[] iArr = new int[LogLevel.values().length];
            $SwitchMap$com$taobao$tao$log$LogLevel = iArr;
            try {
                iArr[LogLevel.I.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$tao$log$LogLevel[LogLevel.D.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private LogBody getLog(String str) {
        try {
            LogBody logBody = new LogBody();
            JSONObject jSONObject = new JSONObject(str);
            logBody.tag = jSONObject.optString("tag", "jsTag");
            logBody.data = jSONObject.optString("content", "");
            return logBody;
        } catch (JSONException unused) {
            return null;
        }
    }

    public class LogBody {
        String data;
        String module;
        String tag;

        public LogBody() {
        }
    }
}
