package android.taobao.windvane.extra.performance;

import android.taobao.windvane.WVPerformanceManager;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.grey.GreyPageManager;
import android.taobao.windvane.p002ha.WVHAManager;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class WVErrorManager {
    public void reportJSError(String str, String str2, String str3, String str4, boolean z) {
        if (!TextUtils.isEmpty(str) && GreyPageManager.getInstance().getGreyPageInfo(str) != null) {
            TaoLog.m17d("WVErrorManager", "found grey page: " + str);
        }
        String jsErrorRatio = WVPerformanceManager.getInstance().getConfig().getJsErrorRatio();
        if (jsErrorRatio == null || Math.random() < Double.parseDouble(jsErrorRatio)) {
            if (!WVCommonConfig.commonConfig.useNewJSerror) {
                WVHAManager.reportJSError("WINDVANE_JS_ERROR", str, str3, str2, str4, str);
                return;
            }
            if (z) {
                if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
                    return;
                }
                WVHAManager.reportJSError("WINDVANE_JS_ERROR", str, str3, str2, str4, str);
                TaoLog.m19e("WVErrorManager", "isUCWebview upload jserror message:" + str2 + " stack:" + str3);
                return;
            }
            WVHAManager.reportJSError("WINDVANE_JS_ERROR", str, str3, str2, str4, str);
            TaoLog.m19e("WVErrorManager", "notUCWebview upload jserror errorMessage:" + str2);
        }
    }
}
