package com.taobao.android.tbabilitykit.p1464dx.recycler;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKFullTracingRuntimeContext;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.dinamicx.DXEngineContext;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.eventchain.DXUIAbilityRuntimeContext;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.event.DXMsgCenterEvent;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public abstract class RecyclerBaseAbility extends AKBaseAbility<DXUIAbilityRuntimeContext> {
    public abstract int getAbilityErrorType();

    public abstract AKAbilityExecuteResult onPostMessageWithData(AKBaseAbilityData aKBaseAbilityData, DXRecyclerLayout dXRecyclerLayout, DXWidgetNode dXWidgetNode, DXUIAbilityRuntimeContext dXUIAbilityRuntimeContext);

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    public boolean shouldFinishAbilitySpan() {
        return false;
    }

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    public AKAbilityExecuteResult onExecuteWithData(AKBaseAbilityData aKBaseAbilityData, DXUIAbilityRuntimeContext dXUIAbilityRuntimeContext, AKIAbilityCallback aKIAbilityCallback) {
        DXWidgetNode dXWidgetNodeFindRecentRecyclerLayout;
        DXRuntimeContext dXRootViewRuntimeContext = dXUIAbilityRuntimeContext.getDXRootViewRuntimeContext();
        if (dXRootViewRuntimeContext == null) {
            return createErrorResult("runtimeContext为空", true);
        }
        if (dXUIAbilityRuntimeContext.getDXRootView() == null) {
            return createErrorResult("rootView为空", true);
        }
        DXEngineContext engineContext = dXRootViewRuntimeContext.getEngineContext();
        if (engineContext == null) {
            return createErrorResult("engineContext为空", true);
        }
        if (engineContext.getEngine() == null) {
            return createErrorResult("dinamicXEngine为空", true);
        }
        String string = aKBaseAbilityData.getString("recyclerNodeId");
        DXRuntimeContext dXRootViewRuntimeContext2 = dXUIAbilityRuntimeContext.getDXRootViewRuntimeContext();
        if (dXRootViewRuntimeContext2 == null) {
            return createErrorResult("rootViewContext为空", true);
        }
        DXWidgetNode widgetNode = dXRootViewRuntimeContext2.getWidgetNode();
        if (widgetNode == null) {
            return createErrorResult("rootWidget为空", true);
        }
        if (!TextUtils.isEmpty(string)) {
            dXWidgetNodeFindRecentRecyclerLayout = dXUIAbilityRuntimeContext.getWidgetNode();
            if (dXWidgetNodeFindRecentRecyclerLayout == null || !string.equals(dXWidgetNodeFindRecentRecyclerLayout.getUserId())) {
                dXWidgetNodeFindRecentRecyclerLayout = widgetNode.queryWidgetNodeByUserId(string);
            }
        } else {
            dXWidgetNodeFindRecentRecyclerLayout = findRecentRecyclerLayout(dXUIAbilityRuntimeContext.getWidgetNode());
        }
        if (!(dXWidgetNodeFindRecentRecyclerLayout instanceof DXRecyclerLayout)) {
            return createErrorResult("RecyclerLayout 没有找到", true);
        }
        return onPostMessageWithData(aKBaseAbilityData, (DXRecyclerLayout) dXWidgetNodeFindRecentRecyclerLayout, widgetNode, dXUIAbilityRuntimeContext);
    }

    public DXRecyclerLayout findRecentRecyclerLayout(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode == null) {
            return null;
        }
        if (dXWidgetNode instanceof DXRecyclerLayout) {
            return (DXRecyclerLayout) dXWidgetNode;
        }
        return findRecentRecyclerLayout(dXWidgetNode.getParentWidget());
    }

    public DXEvent getPostEvent(JSONObject jSONObject, DXUIAbilityRuntimeContext dXUIAbilityRuntimeContext) {
        String string = jSONObject.getString("method");
        if (dXUIAbilityRuntimeContext instanceof AKFullTracingRuntimeContext) {
            jSONObject.put(DXRecyclerLayout.ABILITY_SPAN, (Object) getAbilitySpan());
        }
        DXMsgCenterEvent dXMsgCenterEvent = new DXMsgCenterEvent(DXHashConstant.DX_VIEW_EVENT_ON_MSG_CENTER_EVENT);
        dXMsgCenterEvent.setParams(jSONObject);
        dXMsgCenterEvent.setType(DXMsgConstant.DX_MSG_TYPE_GENERAL);
        dXMsgCenterEvent.setMethod(string);
        return dXMsgCenterEvent;
    }

    public AKAbilityErrorResult createErrorResult(String str, boolean z) {
        return new AKAbilityErrorResult(new AKAbilityError(getAbilityErrorType(), str), z);
    }
}
