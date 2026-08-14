package com.taobao.android.weex_ability.page;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import com.taobao.android.abilitykit.ability.pop.model.AKPopParams;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex_framework.MUSDKManager;
import com.taobao.android.weex_framework.adapter.IWXNavigationAdapter;
import com.taobao.android.weex_framework.monitor.MUSExceptionMonitor;
import com.taobao.android.weex_framework.util.MUSLog;

/* JADX INFO: loaded from: classes6.dex */
public class WXNavigationAdapter implements IWXNavigationAdapter {
    public static final String INSTANCE_ID = "instanceId";
    private static final String LOG_TAG = "MUSNativeApiModel";
    public static final String MUS = "com.taobao.android.intent.category.MUS";
    private static final String WEEX_POP_ID = "wx_popId";

    @Override // com.taobao.android.weex_framework.adapter.IWXNavigationAdapter
    public void pop(WeexInstance weexInstance, String str) {
        if (weexInstance != null) {
            String bundleUrl = weexInstance.getBundleUrl();
            if (TextUtils.isEmpty(bundleUrl) || !bundleUrl.contains("wx_popId")) {
                return;
            }
            dismissDialog(weexInstance.getContext(), bundleUrl);
        }
    }

    @Override // com.taobao.android.weex_framework.adapter.IWXNavigationAdapter
    public void replace(WeexInstance weexInstance, String str) {
        if (weexInstance != null) {
            String bundleUrl = weexInstance.getBundleUrl();
            if (!TextUtils.isEmpty(bundleUrl) && bundleUrl.contains("wx_popId")) {
                dismissDialog(weexInstance.getContext(), bundleUrl);
            }
        }
        if (!TextUtils.isEmpty(str)) {
            if (MUSDKManager.getInstance().getActivityNav() != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", (Object) str);
                if (MUSDKManager.getInstance().getActivityNav().push(weexInstance.getContext(), ((WeexInstanceImpl) weexInstance).getAdapterMUSInstance(), jSONObject.toJSONString())) {
                    if (weexInstance.getContext() instanceof Activity) {
                        ((Activity) weexInstance.getContext()).finish();
                        return;
                    }
                    return;
                }
            }
            try {
                String string = JSON.parseObject(str).getString("url");
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                Uri uri = Uri.parse(string);
                String scheme = uri.getScheme();
                Uri.Builder builderBuildUpon = uri.buildUpon();
                if (TextUtils.isEmpty(scheme)) {
                    builderBuildUpon.scheme("http");
                }
                Intent intent = new Intent("android.intent.action.VIEW", builderBuildUpon.build());
                intent.addCategory("com.taobao.android.intent.category.MUS");
                intent.putExtra("instanceId", weexInstance.getInstanceId());
                weexInstance.getContext().startActivity(intent);
                if (weexInstance.getContext() instanceof Activity) {
                    ((Activity) weexInstance.getContext()).finish();
                    return;
                }
                return;
            } catch (Exception e) {
                MUSExceptionMonitor.getInstance().record("MUSNativeApiModel.push", e);
                MUSLog.m78527e(LOG_TAG, e);
                return;
            }
        }
        MUSLog.m78525e(LOG_TAG, "param is empty");
    }

    private void dismissDialog(Context context, String str) {
        String queryParameter;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Uri uri = Uri.parse(str);
        if (uri != null && uri.isHierarchical() && uri.getQueryParameter("wx_popId") != null) {
            queryParameter = uri.getQueryParameter("wx_popId");
        } else {
            queryParameter = "";
        }
        if (TextUtils.isEmpty(queryParameter)) {
            return;
        }
        AKUIAbilityRuntimeContext aKUIAbilityRuntimeContext = new AKUIAbilityRuntimeContext();
        aKUIAbilityRuntimeContext.setContext(context);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "dismissStdPop");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(AKPopParams.KEY_POP_ID, (Object) queryParameter);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("animation", (Object) "fadeInOut");
        jSONObject3.put("tapEnable", (Object) Boolean.TRUE);
        jSONObject3.put("pushType", (Object) "outterJump");
        jSONObject3.put("originHeight", (Object) 1);
        jSONObject3.put("maxHeight", (Object) 1);
        jSONObject2.put(AKPopParams.KEY_POP_CONFIG, (Object) jSONObject3);
        jSONObject.put("params", (Object) jSONObject2);
        new AKAbilityEngine().executeAbility(new AKBaseAbilityData(jSONObject), aKUIAbilityRuntimeContext, new AKIAbilityCallback() { // from class: com.taobao.android.weex_ability.page.WXNavigationAdapter.1
            @Override // com.taobao.android.abilitykit.AKIAbilityCallback
            public void callback(String str2, AKAbilityExecuteResult aKAbilityExecuteResult) {
            }
        });
    }
}
