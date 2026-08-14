package com.taobao.android.tbabilitykit.weex.pop.render;

import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import com.alibaba.ability.env.AbilityEnv;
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
import com.taobao.android.tbabilitykit.C20185R;
import com.taobao.android.tbabilitykit.utils.BizUtils;
import com.taobao.weex.annotation.JSMethod;
import com.taobao.weex.bridge.JSCallback;
import com.taobao.weex.common.WXModule;

/* JADX INFO: loaded from: classes6.dex */
public class TAKAbilityHubModule extends WXModule {
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    @JSMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void dispatch(String str, JSONObject jSONObject, final JSCallback jSCallback) {
        AKAbilityEngine aKAbilityEngine;
        if (this.mWXSDKInstance == null) {
            errorCallback("", -1, "内部错误", jSCallback);
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (!TextUtils.isEmpty(str)) {
            jSONObject2.put("type", (Object) str);
        }
        if (jSONObject != null) {
            jSONObject2.put("params", (Object) jSONObject);
        }
        View containerView = this.mWXSDKInstance.getContainerView();
        if (containerView != null) {
            Object tag = containerView.getTag(C20185R.id.tak_pop_ability_engine_tag);
            aKAbilityEngine = tag instanceof AKAbilityEngine ? (AKAbilityEngine) tag : null;
        }
        if (aKAbilityEngine == null) {
            aKAbilityEngine = new AKAbilityEngine(new AbilityEnv("AbilityKit", "weex_hub"), (AKAbilityEngineConfig) null);
        }
        AKUIAbilityRuntimeContext aKUIAbilityRuntimeContext = new AKUIAbilityRuntimeContext();
        aKUIAbilityRuntimeContext.setContext(this.mWXSDKInstance.getUIContext());
        aKUIAbilityRuntimeContext.setView(containerView);
        aKAbilityEngine.executeAbility(new AKBaseAbilityData(jSONObject2), aKUIAbilityRuntimeContext, new AKIAbilityCallback() { // from class: com.taobao.android.tbabilitykit.weex.pop.render.TAKAbilityHubModule.1
            @Override // com.taobao.android.abilitykit.AKIAbilityCallback
            public void callback(String str2, AKAbilityExecuteResult aKAbilityExecuteResult) {
                if (jSCallback == null) {
                    return;
                }
                if (aKAbilityExecuteResult instanceof AKAbilityErrorResult) {
                    Object result = aKAbilityExecuteResult.getResult();
                    if (!(result instanceof AKAbilityError)) {
                        TAKAbilityHubModule.this.errorCallback(str2, -1, AMapException.AMAP_CLIENT_UNKNOWN_ERROR, jSCallback);
                        return;
                    } else {
                        AKAbilityError aKAbilityError = (AKAbilityError) result;
                        TAKAbilityHubModule.this.errorCallback(str2, aKAbilityError.getErrorId(), aKAbilityError.getErrorMsg(), jSCallback);
                        return;
                    }
                }
                if (aKAbilityExecuteResult instanceof AKAbilityFinishedResult) {
                    TAKAbilityHubModule.this.successCallback(str2, aKAbilityExecuteResult.getResult(), jSCallback);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void successCallback(String str, Object obj, JSCallback jSCallback) {
        if (jSCallback == null) {
            return;
        }
        jSCallback.invoke(BizUtils.genHubSucCallbackData(str, obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void errorCallback(String str, int i, String str2, @Nullable JSCallback jSCallback) {
        if (jSCallback == null) {
            return;
        }
        jSCallback.invoke(BizUtils.genHubFailCallbackData(str, i, str2));
    }
}
