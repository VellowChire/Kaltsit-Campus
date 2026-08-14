package com.taobao.android.riverlogger;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import com.taobao.android.riverlogger.inspector.ChannelManager;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes6.dex */
public class RVLLogAPI {
    public static void log(@NonNull String str, @Nullable String str2, @Nullable String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str3);
            RVLLevel rVLLevel = RVLLevel.parse(jSONObject.opt(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL));
            if (rVLLevel.value > RVLLog.getLogLevel().value) {
                return;
            }
            String strOptString = jSONObject.optString("event");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            RVLInfo rVLInfo = new RVLInfo(rVLLevel, str, System.currentTimeMillis());
            rVLInfo.isStructured = true;
            rVLInfo.setEvent(strOptString);
            rVLInfo.setTraceId(jSONObject.optString("id"));
            String strOptString2 = jSONObject.optString("parentId");
            if (TextUtils.isEmpty(strOptString2)) {
                rVLInfo.setParentId(str2);
            } else {
                rVLInfo.setParentId(strOptString2);
            }
            if (rVLInfo.updateErrorCode(jSONObject.opt("errorCode"))) {
                String strOptString3 = jSONObject.optString(MediationConstant.KEY_ERROR_MSG);
                if (!TextUtils.isEmpty(strOptString3)) {
                    rVLInfo.errorMsg = strOptString3;
                }
            }
            Object objOpt = jSONObject.opt("ext");
            if (objOpt != null) {
                JSONStringer jSONStringer = new JSONStringer();
                try {
                    jSONStringer.array();
                    jSONStringer.value(objOpt);
                    jSONStringer.endArray();
                    String string = jSONStringer.toString();
                    rVLInfo.ext = string.substring(1, string.length() - 1);
                } catch (JSONException unused) {
                }
            }
            RVLLog.log(rVLInfo);
        } catch (JSONException unused2) {
            RVLInfo rVLInfo2 = new RVLInfo(RVLLevel.Info, str, System.currentTimeMillis());
            rVLInfo2.ext = str3;
            RVLLog.log(rVLInfo2);
        }
    }

    public static void openRemote(@NonNull String str, @NonNull String str2, @Nullable RVLRemoteConnectCallback rVLRemoteConnectCallback) {
        if (str2 != null && str2.length() != 0) {
            ChannelManager.openRemote(str, str2, false, rVLRemoteConnectCallback);
        } else if (rVLRemoteConnectCallback != null) {
            rVLRemoteConnectCallback.finish(false, "Invalid connectId");
        }
    }

    public static void openPageRelatedRemote(@NonNull String str, @NonNull String str2, @Nullable RVLRemoteConnectCallback rVLRemoteConnectCallback) {
        if (str2 != null && str2.length() != 0) {
            ChannelManager.openRemote(str, str2, true, rVLRemoteConnectCallback);
        } else if (rVLRemoteConnectCallback != null) {
            rVLRemoteConnectCallback.finish(false, "Invalid sessionId");
        }
    }

    public static void closeRemote() {
        ChannelManager.closeRemote("user close");
    }
}
