package com.taobao.slide.plugin;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.taobao.slide.api.SlideLoad;

/* JADX INFO: loaded from: classes6.dex */
public class SlideWVPlugin extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (!"getApp".equals(str)) {
            return false;
        }
        getApp(str2, wVCallBackContext);
        return true;
    }

    public final void getApp(String str, WVCallBackContext wVCallBackContext) {
        try {
            JSONObject appSnapshot = SlideLoad.getInstance().getAppSnapshot();
            if (appSnapshot != null) {
                WVResult wVResult = new WVResult();
                wVResult.addData("value", appSnapshot);
                wVCallBackContext.success(wVResult);
            }
        } catch (JSONException unused) {
            WVResult wVResult2 = new WVResult();
            wVResult2.addData("msg", "HY_ERROR_EXECUTE");
            wVCallBackContext.error(wVResult2);
        }
    }
}
