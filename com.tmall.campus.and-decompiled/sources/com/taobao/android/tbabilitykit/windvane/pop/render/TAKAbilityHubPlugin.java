package com.taobao.android.tbabilitykit.windvane.pop.render;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.webview.IWVWebView;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import com.alibaba.ability.env.AbilityEnv;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.amap.api.services.core.AMapException;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityEngineConfig;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import com.taobao.android.abilitykit.utils.Utils;
import com.taobao.android.tbabilitykit.C20185R;
import com.taobao.android.tbabilitykit.utils.BizUtils;

/* JADX INFO: loaded from: classes6.dex */
public class TAKAbilityHubPlugin extends WVApiPlugin {
    private static final String ABILITY_DEFAULT_TYPE = "unknownType";
    private static final String TAG = "TAKAbilityHubPlugin";
    private static final int WV_PLUGIN_ERROR_CODE = 20001;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [com.taobao.android.abilitykit.AKAbilityEngine, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.taobao.android.abilitykit.AKAbilityEngine] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.taobao.android.abilitykit.AKAbilityRuntimeContext, com.taobao.android.abilitykit.AKUIAbilityRuntimeContext] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.view.View] */
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    @RequiresApi(api = 4)
    public boolean execute(String str, String str2, final WVCallBackContext wVCallBackContext) {
        ?? view;
        if (!"dispatch".equals(str)) {
            failCallback(ABILITY_DEFAULT_TYPE, WV_PLUGIN_ERROR_CODE, "unsupported " + str, wVCallBackContext);
            return false;
        }
        IWVWebView webview = wVCallBackContext.getWebview();
        if (!(webview instanceof IWVWebView) || (view = webview.getView()) == 0) {
            failCallback(ABILITY_DEFAULT_TYPE, WV_PLUGIN_ERROR_CODE, "WebView is not view", wVCallBackContext);
            return false;
        }
        Object tag = view.getTag(C20185R.id.tak_pop_ability_engine_tag);
        JSONObject object = null;
        ?? aKAbilityEngine = tag instanceof AKAbilityEngine ? (AKAbilityEngine) tag : 0;
        if (aKAbilityEngine == 0) {
            aKAbilityEngine = new AKAbilityEngine(new AbilityEnv("AbilityKit", "windvane_hub"), (AKAbilityEngineConfig) null);
            view.setTag(C20185R.id.tak_pop_ability_engine_tag, aKAbilityEngine);
        }
        ?? aKUIAbilityRuntimeContext = new AKUIAbilityRuntimeContext();
        aKUIAbilityRuntimeContext.setContext(Utils.tryGetActivity(view.getContext()));
        aKUIAbilityRuntimeContext.setView(view);
        aKUIAbilityRuntimeContext.setAbilityEngine(aKAbilityEngine);
        if (!TextUtils.isEmpty(str2)) {
            try {
                object = JSON.parseObject(str2);
            } catch (Exception unused) {
            }
        }
        if (object == null) {
            failCallback(ABILITY_DEFAULT_TYPE, WV_PLUGIN_ERROR_CODE, "params parse error :" + str2, wVCallBackContext);
            return false;
        }
        wvCallBack(aKAbilityEngine.executeAbility(new AKBaseAbilityData(object), aKUIAbilityRuntimeContext, new AKIAbilityCallback() { // from class: com.taobao.android.tbabilitykit.windvane.pop.render.TAKAbilityHubPlugin.1
            @Override // com.taobao.android.abilitykit.AKIAbilityCallback
            public void callback(String str3, AKAbilityExecuteResult aKAbilityExecuteResult) {
                TAKAbilityHubPlugin.this.wvCallBack(aKAbilityExecuteResult, wVCallBackContext, str3, false);
            }

            public void finalize() throws Throwable {
                wVCallBackContext.success();
                super.finalize();
            }
        }), wVCallBackContext, "default", true);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wvCallBack(AKAbilityExecuteResult aKAbilityExecuteResult, WVCallBackContext wVCallBackContext, String str, boolean z) {
        if (aKAbilityExecuteResult instanceof AKAbilityErrorResult) {
            if (aKAbilityExecuteResult != null && (aKAbilityExecuteResult.getResult() instanceof AKAbilityError)) {
                AKAbilityError aKAbilityError = (AKAbilityError) aKAbilityExecuteResult.getResult();
                failCallback(str, aKAbilityError.getErrorId(), aKAbilityError.getErrorMsg(), wVCallBackContext);
                return;
            } else {
                failCallback(str, WV_PLUGIN_ERROR_CODE, AMapException.AMAP_CLIENT_UNKNOWN_ERROR, wVCallBackContext);
                return;
            }
        }
        if (aKAbilityExecuteResult instanceof AKAbilityFinishedResult) {
            successCallback(str, aKAbilityExecuteResult.getResult(), wVCallBackContext, z);
        } else {
            successCallback(str, aKAbilityExecuteResult != null ? aKAbilityExecuteResult.getResult() : null, wVCallBackContext, true);
        }
    }

    private static void successCallback(String str, Object obj, WVCallBackContext wVCallBackContext, boolean z) {
        if (z) {
            wVCallBackContext.successAndKeepAlive(BizUtils.genHubSucCallbackData(str, obj).toJSONString());
        } else {
            wVCallBackContext.success(BizUtils.genHubSucCallbackData(str, obj).toJSONString());
        }
    }

    private static void failCallback(String str, int i, String str2, WVCallBackContext wVCallBackContext) {
        wVCallBackContext.error(BizUtils.genHubFailCallbackData(str, i, str2).toJSONString());
    }
}
