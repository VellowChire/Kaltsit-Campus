package com.taobao.mtop.statplugin;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.jsbridge.WindVaneInterface;
import anetwork.channel.stat.NetworkStat;
import com.taobao.mtop.UTAdapter;
import java.util.HashMap;
import java.util.Iterator;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class MtopStatPlugin extends WVApiPlugin {
    public static void register() {
        WVPluginManager.registerPlugin("MtopStatPlugin", MtopStatPlugin.class);
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i("mtopsdk.MtopStatPlugin", "register MtopStatPlugin succeed!");
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("get".equals(str)) {
            getStat(wVCallBackContext, str2);
            return true;
        }
        if (!"commitUT".equals(str)) {
            return false;
        }
        commitUT(wVCallBackContext, str2);
        return true;
    }

    @WindVaneInterface
    public void getStat(WVCallBackContext wVCallBackContext, String str) {
        try {
            String string = new JSONObject(str).getString("url");
            String str2 = NetworkStat.getNetworkStat().get(string);
            if (TBSdkLog.isPrintLog()) {
                TBSdkLog.m86607d("mtopsdk.MtopStatPlugin", "[getStat] url=" + string + " stat=" + str2);
            }
            if (StringUtils.isNotBlank(str)) {
                wVCallBackContext.success(str2);
            } else {
                wVCallBackContext.error(str2);
            }
        } catch (JSONException e) {
            TBSdkLog.m86613e("mtopsdk.MtopStatPlugin", "JSON解析失败", e);
            wVCallBackContext.error("JSON解析失败");
        } catch (Exception e2) {
            TBSdkLog.m86613e("mtopsdk.MtopStatPlugin", "发生异常", e2);
            wVCallBackContext.error("发生异常");
        }
    }

    @WindVaneInterface
    public void commitUT(WVCallBackContext wVCallBackContext, String str) {
        HashMap map;
        try {
            if (TBSdkLog.isPrintLog()) {
                TBSdkLog.m86607d("mtopsdk.MtopStatPlugin", "[commitUT] params=" + str);
            }
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("pageName");
            int i = jSONObject.getInt("eventId");
            String strOptString = jSONObject.optString("arg1");
            String strOptString2 = jSONObject.optString("arg2");
            String strOptString3 = jSONObject.optString("arg3");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("args");
            if (jSONObjectOptJSONObject != null) {
                HashMap map2 = new HashMap();
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String string2 = itKeys.next().toString();
                    map2.put(string2, jSONObjectOptJSONObject.optString(string2));
                }
                map = map2;
            } else {
                map = null;
            }
            UTAdapter.commit(string, i, strOptString, strOptString2, strOptString3, map);
            wVCallBackContext.success();
        } catch (JSONException e) {
            TBSdkLog.m86613e("mtopsdk.MtopStatPlugin", "JSON解析失败", e);
            wVCallBackContext.error("JSON解析失败");
        } catch (Exception e2) {
            TBSdkLog.m86613e("mtopsdk.MtopStatPlugin", "发生异常", e2);
            wVCallBackContext.error("发生异常");
        }
    }
}
