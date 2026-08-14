package com.taobao.android.tbabilitykit.p1464dx;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.utils.JsonUtil;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.eventchain.DXUIAbilityRuntimeContext;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetRefreshOption;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: loaded from: classes6.dex */
public class DXRefreshTemplateAbility extends AKBaseAbility<DXUIAbilityRuntimeContext> {
    public static final String REFRESHTEMPLATE = "3886183279055418426";

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    public AKAbilityExecuteResult onExecuteWithData(AKBaseAbilityData aKBaseAbilityData, DXUIAbilityRuntimeContext dXUIAbilityRuntimeContext, AKIAbilityCallback aKIAbilityCallback) {
        DXWidgetNode widgetNode;
        DXWidgetRefreshOption dXWidgetRefreshOptionBuild;
        if (dXUIAbilityRuntimeContext == null) {
            return createErrorResult("abilityRuntimeContext为空", true);
        }
        DXRuntimeContext dXRootViewRuntimeContext = dXUIAbilityRuntimeContext.getDXRootViewRuntimeContext();
        if (dXRootViewRuntimeContext == null) {
            return createErrorResult("runtimeContext为空", true);
        }
        DXWidgetNode widgetNode2 = dXRootViewRuntimeContext.getWidgetNode();
        if (widgetNode2 == null) {
            return createErrorResult("rootWidget为空", true);
        }
        String string = aKBaseAbilityData.getString("userId");
        if (!TextUtils.isEmpty(string)) {
            widgetNode = widgetNode2.queryWidgetNodeByUserId(string);
        } else {
            widgetNode = dXUIAbilityRuntimeContext.getWidgetNode();
        }
        if (widgetNode == null) {
            return createErrorResult("查找当前widget为空", true);
        }
        String string2 = aKBaseAbilityData.getString("type");
        JSONObject jSONObject = aKBaseAbilityData.getJSONObject("option");
        if (jSONObject == null) {
            dXWidgetRefreshOptionBuild = new DXWidgetRefreshOption();
        } else {
            boolean z = JsonUtil.getBoolean(jSONObject, "needRefreshChildren", false);
            int i = JsonUtil.getInt(jSONObject, "refreshChildrenStrategy", 0);
            dXWidgetRefreshOptionBuild = new DXWidgetRefreshOption.DXRefreshOptionBuilder().withDxRefreshChildrenStrategy(i).withNeedRefreshChildren(z).withRefreshImmediately(JsonUtil.getBoolean(jSONObject, "refreshImmediately", false)).build();
        }
        DinamicXEngine engine = dXRootViewRuntimeContext.getEngineContext().getEngine();
        if (engine != null) {
            if (DinamicConstant.DEFAULT_TEMPLATE_TYPE.equals(string2)) {
                engine.refreshTemplateWithNode(widgetNode, 1, dXWidgetRefreshOptionBuild);
            } else if (AtomString.ATOM_EXT_parse.equals(string2)) {
                engine.refreshTemplateWithNode(widgetNode, 0, dXWidgetRefreshOptionBuild);
            }
            return new AKAbilityFinishedResult();
        }
        return createErrorResult("engine为空", true);
    }

    public AKAbilityErrorResult createErrorResult(String str, boolean z) {
        return new AKAbilityErrorResult(new AKAbilityError(18426, str), z);
    }
}
