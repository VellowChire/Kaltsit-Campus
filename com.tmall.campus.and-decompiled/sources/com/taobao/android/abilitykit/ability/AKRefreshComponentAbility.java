package com.taobao.android.abilitykit.ability;

import android.util.Log;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.AKIBuilderAbility;
import com.taobao.android.abilitykit.AKIContainer;

/* JADX INFO: loaded from: classes6.dex */
public class AKRefreshComponentAbility extends AKBaseAbility {
    private static final int ABILITY_ERROR_REFRESH_COMPONENT = 30000;
    public static final long REFRESH_COMPONENT_KEY = 2387479490361711282L;

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    public AKAbilityExecuteResult onExecuteWithData(AKBaseAbilityData aKBaseAbilityData, AKAbilityRuntimeContext aKAbilityRuntimeContext, AKIAbilityCallback aKIAbilityCallback) {
        if (aKBaseAbilityData == null) {
            return createErrorResult("params is null", true);
        }
        if (aKAbilityRuntimeContext == null) {
            return createErrorResult("abilityRuntimeContext is null", true);
        }
        AKIContainer container = aKAbilityRuntimeContext.getContainer();
        if (container == null) {
            return createErrorResult("abilityRuntimeContext.getContainer() is null", true);
        }
        Object obj = aKBaseAbilityData.get("data");
        if (!(obj instanceof JSONObject)) {
            return createErrorResult("params.data is not JSONObject", true);
        }
        try {
            if (container.refresh(aKAbilityRuntimeContext, (JSONObject) obj)) {
                return new AKAbilityFinishedResult();
            }
            return createErrorResult("iContainer.refresh result=false", true);
        } catch (Throwable th) {
            return createErrorResult("iContainer.refresh error=" + th.getMessage(), true);
        }
    }

    private AKAbilityErrorResult createErrorResult(String str, boolean z) {
        Log.e(getClass().getSimpleName(), str);
        return new AKAbilityErrorResult(new AKAbilityError(30000, str), z);
    }

    public static class Builder implements AKIBuilderAbility {
        @Override // com.taobao.android.abilitykit.AKIBuilderAbility
        public AKBaseAbility build(Object obj) {
            return new AKRefreshComponentAbility();
        }
    }
}
