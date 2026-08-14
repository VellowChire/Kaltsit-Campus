package com.taobao.android.tbabilitykit.p1464dx;

import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.eventchain.DXUIAbilityRuntimeContext;
import com.taobao.android.dinamicx.widget.DXWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public class DXPartialUpdateTemplateAbility extends TAKAbsUpdateItem<DXUIAbilityRuntimeContext> {
    public static final String DX_PARTIAL_UPDATE = "-3922734880382485599";

    @Override // com.taobao.android.tbabilitykit.p1464dx.TAKAbsUpdateItem, com.taobao.android.abilitykit.AKBaseAbility
    public AKAbilityExecuteResult onExecuteWithData(AKBaseAbilityData aKBaseAbilityData, DXUIAbilityRuntimeContext dXUIAbilityRuntimeContext, AKIAbilityCallback aKIAbilityCallback) {
        DXRuntimeContext dXRootViewRuntimeContext = dXUIAbilityRuntimeContext.getDXRootViewRuntimeContext();
        if (dXRootViewRuntimeContext == null) {
            return createErrorResult("runtimeContext为空", true);
        }
        DXWidgetNode widgetNode = dXRootViewRuntimeContext.getWidgetNode();
        if (widgetNode == null) {
            return createErrorResult("rootWidget为空", true);
        }
        DXWidgetNode dXWidgetNodeQueryWidgetNodeByUserId = widgetNode.queryWidgetNodeByUserId(aKBaseAbilityData.getString("userId"));
        if (dXWidgetNodeQueryWidgetNodeByUserId == null) {
            dXWidgetNodeQueryWidgetNodeByUserId = dXUIAbilityRuntimeContext.getWidgetNode();
        }
        if (dXWidgetNodeQueryWidgetNodeByUserId == null) {
            return createErrorResult("查找当前widget为空", true);
        }
        if (DinamicConstant.DEFAULT_TEMPLATE_TYPE.equals(aKBaseAbilityData.getString("type"))) {
            dXWidgetNodeQueryWidgetNodeByUserId.setNeedLayout(true);
        } else {
            dXWidgetNodeQueryWidgetNodeByUserId.setNeedParse(true);
        }
        return new AKAbilityFinishedResult();
    }
}
