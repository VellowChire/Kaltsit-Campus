package android.taobao.windvane.jsbridge.api;

import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVConfigManager;
import android.taobao.windvane.config.WVServerConfig;
import android.taobao.windvane.config.WVUrlMatchUtils;
import android.taobao.windvane.debug.WVPageFinishJSRender;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.monitor.WVLocPerformanceMonitor;
import android.taobao.windvane.util.EnvUtil;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.webview.IWVWebView;
import android.taobao.windvane.webview.WVWebView;
import android.text.TextUtils;
import android.webkit.WebView;
import com.taobao.orange.OrangeConfig;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVDevelopTool extends WVApiPlugin {
    public static AtomicBoolean sUcRemoteDebugEnable;
    public boolean mIsDebugOpen = false;

    public final void timeoutTest(WVCallBackContext wVCallBackContext, String str) {
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("isDebugEnabled".equals(str)) {
            WVResult wVResult = new WVResult();
            wVResult.addData("global", String.valueOf(EnvUtil.isDebug()));
            wVCallBackContext.success(wVResult);
            return true;
        }
        if ("clearWindVaneCache".equals(str)) {
            clearWindVaneCache(str2, wVCallBackContext);
            return true;
        }
        if ("setWebViewDebugEnabled".equals(str)) {
            setWebViewDebugEnabled(str2, wVCallBackContext);
            return true;
        }
        if ("setWebViewFinishJs".equals(str)) {
            setWebViewFinishJs(str2, wVCallBackContext);
            return true;
        }
        if ("clearWebViewFinishJs".equals(str)) {
            clearWebViewFinishJs(str2, wVCallBackContext);
            return true;
        }
        if ("setUCEnabled".equals(str)) {
            setUCEnabled(str2, wVCallBackContext);
            return true;
        }
        if ("isUCEnabled".equals(str)) {
            isUCEnabled(str2, wVCallBackContext);
            return true;
        }
        if ("getLocPerformanceData".equals(str)) {
            getLocPerformanceData(str2, wVCallBackContext);
            return true;
        }
        if ("openSpdyforDebug".equals(str)) {
            openSpdyforDebug(str2, wVCallBackContext);
            return true;
        }
        if ("closeSpdyforDebug".equals(str)) {
            closeSpdyforDebug(str2, wVCallBackContext);
            return true;
        }
        if ("openLocPerformanceMonitor".equals(str)) {
            openLocPerformanceMonitor(str2, wVCallBackContext);
            return true;
        }
        if ("closeLocPerformanceMonitor".equals(str)) {
            closeLocPerformanceMonitor(str2, wVCallBackContext);
            return true;
        }
        if ("resetConfig".equals(str)) {
            resetConfig(wVCallBackContext, str2);
            return true;
        }
        if ("reInitConfig".equals(str)) {
            reInitConfig(wVCallBackContext, str2);
            return true;
        }
        if ("updateConfig".equals(str)) {
            updateConfig(wVCallBackContext, str2);
            return true;
        }
        if ("setDebugEnabled".equals(str)) {
            setDebugEnabled(wVCallBackContext, str2);
            return true;
        }
        if ("readMemoryStatisitcs".equals(str)) {
            readMemoryStatisitcs(wVCallBackContext, str2);
            return true;
        }
        if ("getURLContentType".equals(str)) {
            getURLContentType(wVCallBackContext, str2);
            return true;
        }
        if (!"timeoutTest".equals(str)) {
            return false;
        }
        timeoutTest(wVCallBackContext, str2);
        return true;
    }

    public static File getUCDebugDir() {
        File file = new File(GlobalConfig.context.getCacheDir(), "uc_debug");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static void setUCRemoteDebug(boolean z) {
        File file = new File(getUCDebugDir(), "uc_debug_enable");
        if (z) {
            try {
                file.createNewFile();
                return;
            } catch (IOException e) {
                TaoLog.m20e("WVDevelopTool", "set uc remote debug fail", e, new Object[0]);
                return;
            }
        }
        if (file.exists()) {
            file.delete();
        }
    }

    public static boolean isEnableUCRemoteDebug() {
        if (sUcRemoteDebugEnable == null) {
            if (GlobalConfig.context == null) {
                sUcRemoteDebugEnable = new AtomicBoolean(false);
            } else {
                sUcRemoteDebugEnable = new AtomicBoolean(new File(getUCDebugDir(), "uc_debug_enable").exists());
            }
            if (sUcRemoteDebugEnable.get() && !"always".equals(getUCRemoteDebugStrategy())) {
                setUCRemoteDebug(false);
            }
        }
        return sUcRemoteDebugEnable.get();
    }

    public static String getUCRemoteDebugStrategy() {
        return readFileContent("uc_debug_strategy");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean] */
    public static String readFileContent(String str) throws Throwable {
        BufferedReader bufferedReader;
        File file = new File(getUCDebugDir(), str);
        ?? Exists = file.exists();
        ?? r1 = 0;
        try {
            try {
                if (Exists == 0) {
                    return null;
                }
                try {
                    bufferedReader = new BufferedReader(new FileReader(file));
                    try {
                        String line = bufferedReader.readLine();
                        try {
                            bufferedReader.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        return line;
                    } catch (FileNotFoundException e2) {
                        e = e2;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        return null;
                    } catch (IOException e3) {
                        e = e3;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        return null;
                    }
                } catch (FileNotFoundException e4) {
                    e = e4;
                    bufferedReader = null;
                } catch (IOException e5) {
                    e = e5;
                    bufferedReader = null;
                } catch (Throwable th) {
                    th = th;
                    if (r1 != 0) {
                        try {
                            r1.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                r1 = Exists;
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return null;
    }

    public static String getUCRemoteDebugFilePath() {
        return readFileContent("uc_debug_path");
    }

    public void openLocPerformanceMonitor(String str, WVCallBackContext wVCallBackContext) {
        WVLocPerformanceMonitor.setOpenLocPerformanceMonitor(true);
    }

    public void closeLocPerformanceMonitor(String str, WVCallBackContext wVCallBackContext) {
        WVLocPerformanceMonitor.setOpenLocPerformanceMonitor(false);
    }

    public void openSpdyforDebug(String str, WVCallBackContext wVCallBackContext) {
        EnvUtil.setOpenSpdyforDebug(true);
    }

    public void closeSpdyforDebug(String str, WVCallBackContext wVCallBackContext) {
        EnvUtil.setOpenSpdyforDebug(false);
    }

    public void getLocPerformanceData(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        try {
            wVResult.setData(new JSONObject(WVLocPerformanceMonitor.getInstance().getMonitorData().toString()));
            wVCallBackContext.success(wVResult);
        } catch (Exception e) {
            wVCallBackContext.error(e.getMessage());
        }
    }

    public final void clearWindVaneCache(String str, WVCallBackContext wVCallBackContext) {
        this.mWebView.clearCache();
        wVCallBackContext.success();
    }

    public final void setUCEnabled(String str, WVCallBackContext wVCallBackContext) {
        try {
            if (!new JSONObject(str).optBoolean("enable", false)) {
                WVCommonConfig.getInstance();
                WVCommonConfig.commonConfig.useSystemWebView = true;
            } else {
                WVCommonConfig.getInstance();
                WVCommonConfig.commonConfig.useSystemWebView = false;
            }
            wVCallBackContext.success();
        } catch (Exception unused) {
            wVCallBackContext.error();
        }
    }

    public final void isUCEnabled(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        WVCommonConfig.getInstance();
        if (WVCommonConfig.commonConfig.useSystemWebView) {
            wVResult.addData("enabled", "false");
        } else {
            wVResult.addData("enabled", "true");
        }
        wVCallBackContext.success(wVResult);
    }

    public final void setWebViewDebugEnabled(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        try {
            boolean zOptBoolean = new JSONObject(str).optBoolean("enabled", false);
            IWVWebView iWVWebView = this.mWebView;
            if (iWVWebView instanceof WVWebView) {
                WebView.setWebContentsDebuggingEnabled(zOptBoolean);
            }
            this.mIsDebugOpen = zOptBoolean;
            wVCallBackContext.success();
        } catch (Throwable unused) {
            wVResult.addData("error", "failed to enable debugging");
            wVCallBackContext.error(wVResult);
        }
    }

    public final void setWebViewFinishJs(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        try {
            WVPageFinishJSRender.setJsContent(new JSONObject(str).optString("js"));
            wVCallBackContext.success();
        } catch (JSONException unused) {
            wVCallBackContext.error(WVResult.RET_PARAM_ERR);
        } catch (Throwable unused2) {
            wVResult.addData("error", "failed to enable setWebViewFinishJs");
            wVCallBackContext.error(wVResult);
        }
    }

    public final void clearWebViewFinishJs(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        try {
            WVPageFinishJSRender.clearJsRender();
            wVCallBackContext.success();
        } catch (Throwable unused) {
            wVResult.addData("error", "failed to enable clearWebViewFinishJs");
            wVCallBackContext.error(wVResult);
        }
    }

    public final void resetConfig(WVCallBackContext wVCallBackContext, String str) {
        WVConfigManager.getInstance().resetConfig();
        wVCallBackContext.success();
    }

    public final void reInitConfig(WVCallBackContext wVCallBackContext, String str) {
        String[] strArr = {"windvane_common", "windvane_domain", "WindVane_URL_config", "cookie_black_list", "windvane_uc_core"};
        for (int i = 0; i < 5; i++) {
            String str2 = strArr[i];
            Map<String, String> configs = OrangeConfig.getInstance().getConfigs(str2);
            if (configs == null || configs.size() == 0) {
                WVConfigManager.getInstance().updateConfigByKey(str2, "");
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                for (Map.Entry<String, String> entry : configs.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("appVersion", GlobalConfig.getInstance().getAppVersion());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            try {
                WVConfigManager.getInstance().updateConfigByKey(str2, jSONObject.toString());
            } catch (Throwable th) {
                TaoLog.m19e("WVDevelopTool", "reInitConfig failed " + th);
                th.printStackTrace();
            }
        }
        wVCallBackContext.success();
    }

    public final void updateConfig(WVCallBackContext wVCallBackContext, String str) {
        Map<String, String> configs;
        JSONObject jSONObject = new JSONObject();
        try {
            configs = OrangeConfig.getInstance().getConfigs("windvane_domain");
        } catch (JSONException e) {
            e.printStackTrace();
            wVCallBackContext.error();
        }
        if (configs != null && configs.size() != 0) {
            for (Map.Entry<String, String> entry : configs.entrySet()) {
                String value = entry.getValue();
                if (TextUtils.equals("aliDomain", entry.getKey()) || TextUtils.equals("thirdPartyDomain", entry.getKey())) {
                    value = ".*";
                }
                jSONObject.put(entry.getKey(), value);
            }
            jSONObject.put("appVersion", GlobalConfig.getInstance().getAppVersion());
            WVConfigManager.getInstance().updateConfigByKey("windvane_domain", jSONObject.toString());
            TaoLog.m22i("WVConfig", "receive name=[windvane_domain]; config=[" + jSONObject.toString() + "]");
            WVUrlMatchUtils.getInstance().urlMatcherConfig("AllowAllUrl", "{\"1\":{\"open\":\"allow\",\"api\":\"Group_All\",\"allowaccess\":\"false\"}}", "{\"Group_All\":[\"*\"]}", true);
            wVCallBackContext.success();
            return;
        }
        WVConfigManager.getInstance().updateConfigByKey("windvane_domain", "");
    }

    public final void readMemoryStatisitcs(WVCallBackContext wVCallBackContext, String str) {
        wVCallBackContext.success();
    }

    public final void setDebugEnabled(WVCallBackContext wVCallBackContext, String str) {
        WVResult wVResult = new WVResult();
        try {
            wVCallBackContext.success();
        } catch (Throwable unused) {
            wVResult.addData("error", "failed to setDebugEnabled");
            wVCallBackContext.error(wVResult);
        }
    }

    public final void getURLContentType(WVCallBackContext wVCallBackContext, String str) {
        WVResult wVResult = new WVResult();
        try {
            String strOptString = new JSONObject(str).optString("url", "");
            if (WVServerConfig.isBlackUrl(strOptString)) {
                wVResult.addData("type", (Object) (-1));
            } else if (WVServerConfig.isTrustedUrl(strOptString)) {
                wVResult.addData("type", (Object) 8);
            } else if (WVServerConfig.isThirdPartyUrl(strOptString)) {
                wVResult.addData("type", (Object) 2);
            } else {
                wVResult.addData("type", (Object) 1);
            }
            wVCallBackContext.success(wVResult);
        } catch (JSONException unused) {
            wVCallBackContext.error(WVResult.RET_PARAM_ERR);
        } catch (Throwable unused2) {
            wVResult.addData("error", "failed to getURLContentType");
            wVCallBackContext.error(wVResult);
        }
    }
}
