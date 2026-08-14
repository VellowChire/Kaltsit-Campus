package com.ali.user.open.core.util;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.callback.MemberCallback;
import com.ali.user.open.core.context.KernelContext;
import com.ali.user.open.core.model.RichWUA;
import com.ali.user.open.core.model.WUAData;
import com.ali.user.open.core.service.StorageService;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex_framework.common.MUSConfig;

/* JADX INFO: loaded from: classes2.dex */
public class RiskControlInfoContext {
    public static String buildRiskControlInfo() {
        JSONObject jSONObject = new JSONObject();
        StorageService storageService = (StorageService) AliMemberSDK.getService(StorageService.class);
        WUAData wua = storageService.getWUA();
        if (wua != null) {
            jSONObject.put("wua", (Object) wua.wua);
            jSONObject.put("t", (Object) wua.f4315t);
        }
        jSONObject.put("umidToken", (Object) storageService.getUmid());
        Context applicationContext = KernelContext.getApplicationContext();
        jSONObject.put(MUSConfig.OS_NAME, (Object) "android");
        jSONObject.put("osVersion", (Object) Build.VERSION.RELEASE);
        String str = Build.MODEL;
        jSONObject.put("deviceModel", (Object) str);
        jSONObject.put("deviceName", (Object) str);
        jSONObject.put("deviceBrand", (Object) Build.MANUFACTURER);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        applicationContext.getResources().getDisplayMetrics();
        jSONObject.put("screenSize", (Object) (displayMetrics.widthPixels + "x" + displayMetrics.heightPixels));
        jSONObject.put("appStore", (Object) AliMemberSDK.ttid);
        jSONObject.put("ssid", (Object) SystemUtils.getSSID(applicationContext));
        jSONObject.put("bssid", (Object) SystemUtils.getBSSID(applicationContext));
        return jSONObject.toJSONString();
    }

    public static void getRiskControlInfo(final MemberCallback<String> memberCallback) {
        StorageService storageService;
        if (memberCallback == null || (storageService = (StorageService) AliMemberSDK.getService(StorageService.class)) == null) {
            return;
        }
        storageService.getWUAData(new MemberCallback<RichWUA>() { // from class: com.ali.user.open.core.util.RiskControlInfoContext.1
            @Override // com.ali.user.open.core.callback.MemberCallback
            public void onSuccess(RichWUA richWUA) {
                JSONObject common = RiskControlInfoContext.getCommon();
                if (richWUA != null) {
                    common.put("wua", (Object) richWUA.wua);
                    common.put("t", (Object) richWUA.f4314t);
                }
                memberCallback.onSuccess(common.toJSONString());
            }

            @Override // com.ali.user.open.core.callback.FailureCallback
            public void onFailure(int i, String str) {
                memberCallback.onSuccess(RiskControlInfoContext.getCommon().toJSONString());
            }
        });
    }

    public static JSONObject getCommon() {
        JSONObject jSONObject = new JSONObject();
        StorageService storageService = (StorageService) AliMemberSDK.getService(StorageService.class);
        if (storageService != null) {
            jSONObject.put("umidToken", (Object) storageService.getUmid());
        }
        Context applicationContext = KernelContext.getApplicationContext();
        jSONObject.put(MUSConfig.OS_NAME, (Object) "android");
        jSONObject.put("osVersion", (Object) Build.VERSION.RELEASE);
        String str = Build.MODEL;
        jSONObject.put("deviceModel", (Object) str);
        jSONObject.put("deviceName", (Object) str);
        jSONObject.put("deviceBrand", (Object) Build.MANUFACTURER);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        applicationContext.getResources().getDisplayMetrics();
        jSONObject.put("screenSize", (Object) (displayMetrics.widthPixels + "x" + displayMetrics.heightPixels));
        jSONObject.put("appStore", (Object) AliMemberSDK.ttid);
        jSONObject.put("ssid", (Object) SystemUtils.getSSID(applicationContext));
        jSONObject.put("bssid", (Object) SystemUtils.getBSSID(applicationContext));
        return jSONObject;
    }
}
