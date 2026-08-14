package com.taobao.monitor.adapter.test;

import android.content.SharedPreferences;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import com.ali.user.open.core.util.ParamsConstants;
import com.taobao.monitor.ProcedureGlobal;
import com.taobao.monitor.adapter.common.TBAPMConstants;
import com.taobao.monitor.adapter.network.RealtimeTmqUploadSender;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.network.NetworkSenderProxy;
import com.taobao.monitor.network.ProcedureLifecycleImpl;
import com.taobao.monitor.procedure.IProcedure;
import com.taobao.monitor.procedure.ModelManager;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class H5ProcedureGetterBridge extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        DataLoggerUtils.log("H5ProcedureGetterBridge", "params", str2);
        str.hashCode();
        switch (str) {
            case "realTimeDisplay":
                return startRealtimeUpload(str2, wVCallBackContext);
            case "procedureGetter":
                return getProcedure(str2, wVCallBackContext, false);
            case "findAllProcedure":
                return getProcedure(str2, wVCallBackContext, true);
            default:
                return false;
        }
    }

    public final boolean getProcedure(String str, WVCallBackContext wVCallBackContext, boolean z) {
        try {
            DataLoggerUtils.log("H5ProcedureGetterBridge", "procedureGetter");
            String string = new JSONObject(str).getString(ParamsConstants.Key.PARAM_H5URL);
            if (TextUtils.isEmpty(string)) {
                wVCallBackContext.getWebview().getUrl();
            }
            ModelManager modelManager = ProcedureGlobal.PROCEDURE_MANAGER;
            IProcedure launcherProcedure = modelManager.getLauncherProcedure();
            String strDoSendData = "";
            if (launcherProcedure.isAlive()) {
                strDoSendData = ProcedureLifecycleImpl.doSendData(modelManager.getValue(launcherProcedure));
            }
            WVResult wVResult = new WVResult();
            wVResult.addData("startup", strDoSendData);
            if (z) {
                wVResult.addData("pages", new JSONArray((Collection<?>) modelManager.getAllPages(string)));
            } else {
                String procedureStr = modelManager.getProcedureStr(string);
                wVResult.addData("content", procedureStr);
                DataLoggerUtils.log("H5ProcedureGetterBridge", "content", procedureStr);
            }
            wVCallBackContext.success(wVResult);
            DataLoggerUtils.log("H5ProcedureGetterBridge", "startup", strDoSendData);
        } catch (Exception e) {
            wVCallBackContext.error(e.getMessage());
        }
        return true;
    }

    public final boolean startRealtimeUpload(String str, WVCallBackContext wVCallBackContext) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            boolean boolValueFromJson = getBoolValueFromJson(jSONObject, "need_launch_sample", true);
            getBoolValueFromJson(jSONObject, "need_page_sample", true);
            boolean boolValueFromJson2 = getBoolValueFromJson(jSONObject, "effect_permanently", false);
            String string = jSONObject.getString("trace_id");
            long j = jSONObject.has("trace_valid_time") ? jSONObject.getLong("trace_valid_time") : -1L;
            DynamicConstants.needLauncher = DynamicConstants.needLauncher || !boolValueFromJson;
            SharedPreferences sp = Global.instance().getSp();
            if (boolValueFromJson2) {
                TBAPMConstants.needOrange = false;
                SharedPreferences.Editor editorEdit = sp.edit();
                editorEdit.putString("realtime_display_trace_id", string);
                if (j > 0) {
                    editorEdit.putLong("realtime_trace_valid_time", j);
                }
                editorEdit.putBoolean("launcher_sample", DynamicConstants.needLauncher);
                editorEdit.apply();
            }
            TBAPMConstants.sRealtimeTraceId = string;
            TBAPMConstants.sRealtimeTraceIdSource = "scan";
            NetworkSenderProxy.instance().removeSender(RealtimeTmqUploadSender.class);
            NetworkSenderProxy.instance().addSender(new RealtimeTmqUploadSender());
            WVResult wVResult = new WVResult();
            wVResult.addData("result", "APM实时上传已打开，请退出操作，有数据后页面将进行展示");
            wVCallBackContext.success(wVResult);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            wVCallBackContext.error("参数解析异常：" + e.getMessage());
            return false;
        }
    }

    public final boolean getBoolValueFromJson(JSONObject jSONObject, String str, boolean z) {
        try {
            return jSONObject.getBoolean(str);
        } catch (JSONException e) {
            e.printStackTrace();
            return z;
        }
    }
}
