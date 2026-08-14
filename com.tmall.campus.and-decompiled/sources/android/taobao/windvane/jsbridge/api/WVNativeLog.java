package android.taobao.windvane.jsbridge.api;

import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVCommonConfigData;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.riverlogger.RVLLog;

/* JADX INFO: loaded from: classes.dex */
public class WVNativeLog extends WVApiPlugin {
    public int mUsedSize = 0;

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("write".equals(str)) {
            return write(str2, wVCallBackContext);
        }
        return false;
    }

    public final boolean write(String str, WVCallBackContext wVCallBackContext) {
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        if (!wVCommonConfigData.enableNativeLogApi || wVCallBackContext == null || wVCallBackContext.getWebview() == null) {
            return false;
        }
        try {
            JSONObject object = JSON.parseObject(str);
            if (object == null) {
                return false;
            }
            String string = object.getString("ext");
            String string2 = object.getString(MediationConstant.KEY_ERROR_MSG);
            if (string != null) {
                this.mUsedSize += string.length();
            }
            if (string2 != null) {
                this.mUsedSize += string2.length();
            }
            if (this.mUsedSize >= wVCommonConfigData.tlogMaxSizeKB) {
                wVCallBackContext.error("FAILED", "累计的日志已超过单个页面写入客户端日志的上限 " + wVCommonConfigData.tlogMaxSizeKB + "KB");
                return false;
            }
            RVLLog.log("JS/TraceLog", wVCallBackContext.getPid(), str);
            wVCallBackContext.success();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
