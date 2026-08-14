package com.taobao.mtop.wvplugin;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.jsbridge.WindVaneInterface;
import android.text.TextUtils;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import java.util.HashMap;
import mtopsdk.common.util.TBSdkLog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class MtopWVPlugin extends WVApiPlugin {
    public MtopBridge mtopBridge = new MtopBridge(this);
    public ANetBridge aNetBridge = new ANetBridge();

    public static void register() {
        WVPluginManager.registerPlugin("MtopWVPlugin", MtopWVPlugin.class);
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i("mtopsdk.MtopWVPlugin", "register MtopWVPlugin succeed!");
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("send".equals(str)) {
            send(wVCallBackContext, str2);
            return true;
        }
        if ("sendANet".equals(str)) {
            this.aNetBridge.sendRequest(wVCallBackContext, str2);
            return true;
        }
        if ("isSupportAccountSite".equals(str)) {
            isSupportAccountSite(wVCallBackContext, str2);
            return true;
        }
        if (!"falcoExtend".equals(str)) {
            return false;
        }
        falcoExtend(wVCallBackContext, str2);
        return true;
    }

    @WindVaneInterface
    public void falcoExtend(WVCallBackContext wVCallBackContext, String str) {
        if (TextUtils.isEmpty(str)) {
            wVCallBackContext.error();
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("falcoId");
            if (TextUtils.isEmpty(strOptString)) {
                wVCallBackContext.error("falcoId is null.");
                return;
            }
            long j = jSONObject.getLong("mtopStart");
            long j2 = jSONObject.getLong("mtopEnd");
            HashMap map = new HashMap();
            map.put("preProcessStart", Long.valueOf(j));
            map.put("postProcessEnd", Long.valueOf(j2));
            FullTraceAnalysis.getInstance().falcoExtend(strOptString, map);
            wVCallBackContext.success();
        } catch (NoSuchMethodError unused) {
            TBSdkLog.m86610e("mtopsdk.MtopWVPlugin", "falcoExtend not support.");
            wVCallBackContext.error("not support.");
        } catch (JSONException unused2) {
            TBSdkLog.m86610e("mtopsdk.MtopWVPlugin", "falcoExtend params invalid.");
            wVCallBackContext.error("params invalid.");
        } catch (Throwable unused3) {
            TBSdkLog.m86610e("mtopsdk.MtopWVPlugin", "falcoExtend execute error.");
            wVCallBackContext.error("execute error.");
        }
    }

    @WindVaneInterface
    public void send(WVCallBackContext wVCallBackContext, String str) {
        this.mtopBridge.sendRequest(wVCallBackContext, str);
    }

    @WindVaneInterface
    public void isSupportAccountSite(WVCallBackContext wVCallBackContext, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                wVCallBackContext.error();
            } else {
                if (this.mtopBridge.isSupportAccountSite((String) new JSONObject(str).get("accountSite"))) {
                    wVCallBackContext.success();
                } else {
                    wVCallBackContext.error();
                }
            }
        } catch (Throwable unused) {
            if (wVCallBackContext != null) {
                wVCallBackContext.error();
                TBSdkLog.m86610e("mtopsdk.MtopWVPlugin", "isSupportAccountSite execute error!");
            }
        }
    }

    public void wvCallback(MtopResult mtopResult) {
        if (mtopResult.isSuccess()) {
            mtopResult.getJsContext().success(mtopResult.toString());
        } else {
            mtopResult.getJsContext().error(mtopResult.toString());
        }
        mtopResult.setJsContext(null);
    }

    public String getUserAgent() {
        try {
            return this.mWebView.getUserAgentString();
        } catch (Exception unused) {
            return "";
        }
    }

    public String getCurrentUrl() {
        try {
            return this.mWebView.getUrl();
        } catch (Exception unused) {
            return "";
        }
    }
}
