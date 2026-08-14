package android.taobao.windvane.jsbridge.api;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.taobao.windvane.config.EnvEnum;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.jsbridge.IJsApiFailedCallBack;
import android.taobao.windvane.jsbridge.IJsApiSucceedCallBack;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVCallMethodContext;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.monitor.AppMonitorUtil;
import android.taobao.windvane.monitor.UserTrackUtil;
import android.taobao.windvane.runtimepermission.PermissionChecker;
import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.EnvUtil;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.webview.WVWebView;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import mtopsdk.security.util.SignConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVBase extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("isWindVaneSDK".equals(str)) {
            isWindVaneSDK(wVCallBackContext, str2);
            return true;
        }
        if ("plusUT".equals(str)) {
            plusUT(wVCallBackContext, str2);
            return true;
        }
        if ("commitUTEvent".equals(str)) {
            commitUTEvent(wVCallBackContext, str2);
            return true;
        }
        if ("isInstall".equals(str)) {
            isInstall(wVCallBackContext, str2);
            return true;
        }
        if ("isAppsInstalled".equals(str)) {
            isAppsInstalled(wVCallBackContext, str2);
            return true;
        }
        if ("copyToClipboard".equals(str)) {
            copyToClipboard(wVCallBackContext, str2);
            return true;
        }
        if ("addTailJSBridge".equals(str)) {
            addTailJSBridge(wVCallBackContext, str2);
            return true;
        }
        if ("checkPermissions".equals(str)) {
            checkPermissions(wVCallBackContext, str2);
            return true;
        }
        if (!"openBrowser".equals(str)) {
            return false;
        }
        openBrowser(wVCallBackContext, str2);
        return true;
    }

    public void addTailJSBridge(WVCallBackContext wVCallBackContext, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("className");
            String string2 = jSONObject.getString("handlerName");
            String string3 = jSONObject.getString("params");
            WVCallMethodContext wVCallMethodContext = new WVCallMethodContext();
            wVCallMethodContext.objectName = string;
            wVCallMethodContext.methodName = string2;
            wVCallMethodContext.params = string3;
            wVCallMethodContext.webview = this.mWebView;
            wVCallMethodContext.succeedCallBack = new IJsApiSucceedCallBack() { // from class: android.taobao.windvane.jsbridge.api.WVBase.1
                @Override // android.taobao.windvane.jsbridge.IJsApiSucceedCallBack
                public void succeed(String str2) {
                }
            };
            wVCallMethodContext.failedCallBack = new IJsApiFailedCallBack() { // from class: android.taobao.windvane.jsbridge.api.WVBase.2
                @Override // android.taobao.windvane.jsbridge.IJsApiFailedCallBack
                public void fail(String str2) {
                }
            };
            if (WVJsBridge.getInstance().mTailBridges == null) {
                WVJsBridge.getInstance().mTailBridges = new ArrayList<>();
            }
            WVJsBridge.getInstance().mTailBridges.add(wVCallMethodContext);
            TaoLog.m22i("Base", "addTailJSBridge : " + str);
        } catch (Exception unused) {
        }
    }

    public void isWindVaneSDK(WVCallBackContext wVCallBackContext, String str) {
        String str2;
        String str3;
        WVResult wVResult = new WVResult();
        wVResult.addData("os", "android");
        wVResult.addData("version", "8.5.0");
        wVResult.addData("debug", Boolean.valueOf(EnvUtil.isAppDebug()));
        if (TaoLog.getLogStatus()) {
            TaoLog.m17d("Base", "isWindVaneSDK: version=8.5.0");
        }
        if (EnvEnum.DAILY.equals(GlobalConfig.env)) {
            str2 = "daily";
        } else if (!EnvEnum.PRE.equals(GlobalConfig.env)) {
            str2 = "release";
        } else {
            str2 = "pre";
        }
        wVResult.addData(SignConstants.MIDDLE_PARAM_ENV, str2);
        if (!(this.mWebView instanceof WVWebView)) {
            str3 = "WVUCWebView";
        } else {
            str3 = "WVWebView";
        }
        wVResult.addData("container", str3);
        wVCallBackContext.success(wVResult);
    }

    public void plusUT(WVCallBackContext wVCallBackContext, String str) {
        JSONObject jSONObject;
        boolean z = false;
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            int i = jSONObject2.getInt("eid");
            String string = jSONObject2.getString("a1");
            String string2 = jSONObject2.getString("a2");
            String string3 = jSONObject2.getString("a3");
            String[] strArr = new String[0];
            if (jSONObject2.has("args") && (jSONObject = jSONObject2.getJSONObject("args")) != null) {
                strArr = new String[jSONObject.length()];
                Iterator<String> itKeys = jSONObject.keys();
                int i2 = 0;
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    strArr[i2] = String.format("%s=%s", next, jSONObject.getString(next));
                    i2++;
                }
            }
            if ((i >= 9100 && i < 9200) || i == 19999) {
                z = true;
                UserTrackUtil.commitEvent(i, string, string2, string3, strArr);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        WVResult wVResult = new WVResult();
        if (z) {
            wVCallBackContext.success(wVResult);
            if (TaoLog.getLogStatus()) {
                TaoLog.m17d("Base", "plusUT: param=" + str);
                return;
            }
            return;
        }
        TaoLog.m19e("Base", "plusUT: parameter error, param=" + str);
        wVResult.setResult("HY_PARAM_ERR");
        wVCallBackContext.error(wVResult);
    }

    public void commitUTEvent(WVCallBackContext wVCallBackContext, String str) {
        String[] strArr;
        boolean z = false;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt("eventId");
            String string = jSONObject.getString("arg1");
            String string2 = jSONObject.getString("arg2");
            String string3 = jSONObject.getString("arg3");
            JSONObject jSONObject2 = jSONObject.getJSONObject("args");
            if (jSONObject2 != null) {
                strArr = new String[jSONObject2.length()];
                Iterator<String> itKeys = jSONObject2.keys();
                int i2 = 0;
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    strArr[i2] = String.format("%s=%s", next, jSONObject2.getString(next));
                    i2++;
                }
            } else {
                strArr = null;
            }
            if (64403 == i) {
                z = true;
                UserTrackUtil.commitEvent(i, string, string2, string3, strArr);
            }
        } catch (JSONException unused) {
        }
        WVResult wVResult = new WVResult();
        if (z) {
            wVCallBackContext.success(wVResult);
            if (TaoLog.getLogStatus()) {
                TaoLog.m17d("Base", "commitUTEvent: param=" + str);
                return;
            }
            return;
        }
        TaoLog.m19e("Base", "commitUTEvent: parameter error, param=" + str);
        wVResult.setResult("HY_PARAM_ERR");
        wVCallBackContext.error(wVResult);
    }

    public void isInstall(WVCallBackContext wVCallBackContext, String str) {
        String string;
        try {
            reportJSAPIParams("isInstall", str);
            string = new JSONObject(str).getString("android");
        } catch (JSONException unused) {
            TaoLog.m19e("Base", "isInstall parse params error, params: " + str);
            string = null;
        }
        WVResult wVResult = new WVResult();
        boolean zIsAppInstalled = CommonUtils.isAppInstalled(this.mWebView.getContext(), string);
        if (TaoLog.getLogStatus()) {
            TaoLog.m17d("Base", "isInstall " + zIsAppInstalled + " for package " + string);
        }
        if (zIsAppInstalled) {
            wVResult.addData("version", CommonUtils.getInstalledAppVersion(this.mWebView.getContext(), string));
            wVCallBackContext.success(wVResult);
        } else {
            wVCallBackContext.error(wVResult);
        }
    }

    public void isAppsInstalled(WVCallBackContext wVCallBackContext, String str) {
        PackageInfo packageInfo;
        String str2;
        try {
            reportJSAPIParams("isAppsInstalled", str);
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            WVResult wVResult = new WVResult();
            PackageManager packageManager = this.mWebView.getContext().getPackageManager();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    try {
                        packageInfo = packageManager.getPackageInfo(jSONObject.getJSONObject(next).optString("android"), 0);
                    } catch (Exception unused) {
                        packageInfo = null;
                    }
                    if (packageInfo == null) {
                        str2 = "0";
                    } else {
                        str2 = "1";
                    }
                    wVResult.addData(next, str2);
                } catch (JSONException e) {
                    e.printStackTrace();
                    wVResult.addData(next, "0");
                }
            }
            wVResult.setSuccess();
            wVCallBackContext.success(wVResult);
        } catch (JSONException e2) {
            e2.printStackTrace();
            wVCallBackContext.error();
        }
    }

    public final void copyToClipboard(WVCallBackContext wVCallBackContext, String str) {
        WVResult wVResult = new WVResult("HY_PARAM_ERR");
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("text")) {
                    String string = jSONObject.getString("text");
                    ((ClipboardManager) this.mWebView.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(string, string));
                    WVResult wVResult2 = new WVResult("HY_SUCCESS");
                    try {
                        wVCallBackContext.success(wVResult2);
                        return;
                    } catch (JSONException e) {
                        e = e;
                        wVResult = wVResult2;
                        e.printStackTrace();
                        wVResult.addData("msg", "HY_PARAM_ERR");
                        wVCallBackContext.error(wVResult);
                    }
                }
            } catch (JSONException e2) {
                e = e2;
            }
        }
        wVResult.addData("msg", "HY_PARAM_ERR");
        wVCallBackContext.error(wVResult);
    }

    public void checkPermissions(WVCallBackContext wVCallBackContext, String str) {
        try {
            try {
                JSONArray jSONArray = new JSONObject(str).getJSONArray("permissions");
                if (jSONArray.length() < 1) {
                    wVCallBackContext.error("HY_PARAM_ERR");
                    return;
                }
                String[] strArr = new String[jSONArray.length()];
                for (int i = 0; i < jSONArray.length(); i++) {
                    strArr[i] = (String) jSONArray.get(i);
                }
                Map<String, String> mapCheckPermissions = PermissionChecker.checkPermissions(this.mContext, strArr);
                if (mapCheckPermissions != null && mapCheckPermissions.size() > 0) {
                    WVResult wVResult = new WVResult("HY_SUCCESS");
                    wVResult.addData("result", new JSONObject((Map<?, ?>) mapCheckPermissions));
                    wVCallBackContext.success(wVResult);
                    return;
                }
                wVCallBackContext.error(new WVResult("HY_FAILED"));
            } catch (JSONException e) {
                e.printStackTrace();
                WVResult wVResult2 = new WVResult("HY_PARAM_ERR");
                wVResult2.addData("reason", "JSONException: " + e);
                wVCallBackContext.error(wVResult2);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
            WVResult wVResult3 = new WVResult("HY_PARAM_ERR");
            wVResult3.addData("reason", "JSONException: " + e2);
            wVCallBackContext.error(wVResult3);
        }
    }

    public void openBrowser(WVCallBackContext wVCallBackContext, String str) {
        if (!WVCommonConfig.commonConfig.enableOpenBrowserApi) {
            WVResult wVResult = new WVResult("HY_FAILED");
            wVResult.addData("reason", "disable openBrowser");
            wVCallBackContext.error(wVResult);
            return;
        }
        try {
            String string = new JSONObject(str).getString("url");
            if (!TextUtils.isEmpty(string)) {
                this.mContext.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string)));
                wVCallBackContext.success();
            } else {
                WVResult wVResult2 = new WVResult("HY_PARAM_ERR");
                wVResult2.addData("reason", "url is null");
                wVCallBackContext.error(wVResult2);
            }
        } catch (Exception e) {
            e.printStackTrace();
            WVResult wVResult3 = new WVResult("HY_PARAM_ERR");
            wVResult3.addData("reason", "JSONException: " + e);
            wVCallBackContext.error(wVResult3);
        }
    }

    public final void reportJSAPIParams(String str, String str2) {
        if (WVCommonConfig.commonConfig.enableReportBaseAPIParams) {
            com.alibaba.fastjson.JSONObject jSONObject = new com.alibaba.fastjson.JSONObject();
            jSONObject.put("apiName", (Object) str);
            jSONObject.put("params", (Object) str2);
            AppMonitorUtil.commitSuccess("baseIsInstalled", jSONObject.toJSONString());
        }
    }
}
