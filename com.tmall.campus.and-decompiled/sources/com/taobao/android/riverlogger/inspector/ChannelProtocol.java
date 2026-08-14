package com.taobao.android.riverlogger.inspector;

import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class ChannelProtocol {
    public static final String Code = "code";
    public static final String Error = "error";

    /* JADX INFO: renamed from: Id */
    static final String f71252Id = "id";
    public static final String Message = "message";
    public static final String Method = "method";
    public static final String Params = "params";
    public static final String ResponseId = "responseId";
    public static final String Result = "result";
    public static final String SessionId = "sessionId";

    public static JSONObject getError(int i, @NonNull String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", i);
            if (str == null) {
                str = "failed";
            }
            jSONObject2.put("message", str);
            jSONObject.put("error", jSONObject2);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
