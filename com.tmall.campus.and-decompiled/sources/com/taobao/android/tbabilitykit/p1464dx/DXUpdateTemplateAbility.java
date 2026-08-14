package com.taobao.android.tbabilitykit.p1464dx;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.dinamicx.DXEngineContext;
import com.taobao.android.dinamicx.DXRenderOptions;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.eventchain.DXUIAbilityRuntimeContext;
import com.taobao.android.tbabilitykit.C20185R;

/* JADX INFO: loaded from: classes6.dex */
public class DXUpdateTemplateAbility extends TAKAbsUpdateItem<DXUIAbilityRuntimeContext> {
    public static final String DXDXUPDATETEMPLATE_DXUPDATETEMPLATE = "-3230627156620387701";

    @Override // com.taobao.android.tbabilitykit.p1464dx.TAKAbsUpdateItem, com.taobao.android.abilitykit.AKBaseAbility
    public AKAbilityExecuteResult onExecuteWithData(AKBaseAbilityData aKBaseAbilityData, DXUIAbilityRuntimeContext dXUIAbilityRuntimeContext, AKIAbilityCallback aKIAbilityCallback) {
        DXRuntimeContext dXRootViewRuntimeContext = dXUIAbilityRuntimeContext.getDXRootViewRuntimeContext();
        Object obj = aKBaseAbilityData.get("actions");
        if (!(obj instanceof JSONArray)) {
            return createErrorResult("params.actions is not JSONArray", true);
        }
        if (dXRootViewRuntimeContext == null) {
            return createErrorResult("runtimeContext is null", true);
        }
        JSONObject jSONObject = new JSONObject();
        if (dXRootViewRuntimeContext.getData() == null) {
            return createErrorResult("data is null", true);
        }
        jSONObject.putAll(dXRootViewRuntimeContext.getData());
        AKAbilityExecuteResult aKAbilityExecuteResultExecuteUpdateActions = executeUpdateActions(jSONObject, (JSONArray) obj);
        if (aKAbilityExecuteResultExecuteUpdateActions.hasError()) {
            return aKAbilityExecuteResultExecuteUpdateActions;
        }
        refresh(dXRootViewRuntimeContext, ((AKAbilityFinishedResult) aKAbilityExecuteResultExecuteUpdateActions).getResult());
        return aKAbilityExecuteResultExecuteUpdateActions;
    }

    private boolean refresh(DXRuntimeContext dXRuntimeContext, JSONObject jSONObject) {
        DXEngineContext engineContext;
        DinamicXEngine engine;
        DXRootView rootView;
        if (dXRuntimeContext == null || (engineContext = dXRuntimeContext.getEngineContext()) == null || (engine = engineContext.getEngine()) == null || (rootView = dXRuntimeContext.getRootView()) == null) {
            return false;
        }
        rootView.setTag(C20185R.id.update_view_data, jSONObject);
        DXRenderOptions dXRenderOptionsBuild = new DXRenderOptions.Builder().withHeightSpec(dXRuntimeContext.getRootHeightSpec()).withWidthSpec(dXRuntimeContext.getRootWidthSpec()).withUserContext(dXRuntimeContext.getUserContext()).build();
        dXRuntimeContext.setData(jSONObject);
        engine.renderTemplate(dXRuntimeContext.getContext(), rootView, rootView.getDxTemplateItem(), dXRuntimeContext.getData(), 0, dXRenderOptionsBuild);
        return false;
    }
}
