package com.taobao.android.weex.inspector;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.ext.WeexApmExtendImpl;
import com.taobao.android.weex_framework.performance.WMInstanceApm;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class WeexProcedureInspector {
    public static JSONObject getProcedure(WeexInstanceImpl weexInstanceImpl) {
        WeexApmExtendImpl weexApmExtendImpl = (WeexApmExtendImpl) weexInstanceImpl.getExtend(WeexApmExtendImpl.class);
        WMInstanceApm apm = weexApmExtendImpl != null ? weexApmExtendImpl.getApm() : null;
        if (apm == null) {
            return getErrorResult(102, "Instance apm not found");
        }
        try {
            try {
                String procedureString = apm.getIWMApmMonitorAdapter().toProcedureString();
                if (procedureString == null) {
                    return getErrorResult(104, "Procedure data is null");
                }
                JSONObject jSONObject = new JSONObject(procedureString);
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("success", true);
                    jSONObject2.put("result", jSONObject);
                } catch (JSONException unused) {
                }
                return jSONObject2;
            } catch (JSONException unused2) {
                return getErrorResult(105, "Procedure data is invalid");
            }
        } catch (NoSuchMethodError unused3) {
            return getErrorResult(103, "Can not get procedure data");
        }
    }

    private static JSONObject getErrorResult(int i, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("success", false);
            jSONObject.put("errorCode", i);
            jSONObject.put(MediationConstant.KEY_ERROR_MSG, str);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
