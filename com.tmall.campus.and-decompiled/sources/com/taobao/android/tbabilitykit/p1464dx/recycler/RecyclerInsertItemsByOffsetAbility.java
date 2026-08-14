package com.taobao.android.tbabilitykit.p1464dx.recycler;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.dinamicx.eventchain.DXUIAbilityRuntimeContext;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: loaded from: classes6.dex */
public class RecyclerInsertItemsByOffsetAbility extends RecyclerBaseAbility {
    private static final int ABILITY_ERROR_RECYCLER_INSERT_ITEMS_BY_OFFSET = 30010;
    public static final String RECYCLERINSERTITEMSBYOFFSET = "2259045112721041933";

    @Override // com.taobao.android.tbabilitykit.p1464dx.recycler.RecyclerBaseAbility
    public int getAbilityErrorType() {
        return 30010;
    }

    @Override // com.taobao.android.tbabilitykit.p1464dx.recycler.RecyclerBaseAbility
    public AKAbilityExecuteResult onPostMessageWithData(AKBaseAbilityData aKBaseAbilityData, DXRecyclerLayout dXRecyclerLayout, DXWidgetNode dXWidgetNode, DXUIAbilityRuntimeContext dXUIAbilityRuntimeContext) {
        if (aKBaseAbilityData == null || dXRecyclerLayout == null || dXWidgetNode == null || dXUIAbilityRuntimeContext == null) {
            return createErrorResult("RecyclerInsertItemsByOffsetAbility param check error", true);
        }
        String string = aKBaseAbilityData.getString("targetNodeId");
        DXWidgetNode widgetNode = TextUtils.isEmpty(string) ? dXUIAbilityRuntimeContext.getWidgetNode() : dXWidgetNode.queryWidgetNodeByUserId(string);
        if (widgetNode == null) {
            return createErrorResult("RecyclerInsertItemsByOffsetAbility 当前widgetNode为空", true);
        }
        JSONArray jSONArray = aKBaseAbilityData.getJSONArray("data");
        if (jSONArray == null) {
            return createErrorResult("RecyclerInsertItemsByOffsetAbility data参数解析异常", true);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("method", (Object) DXRecyclerLayout.MSG_METHOD_INSERT_ITEMS_BY_OFFSET);
        jSONObject.put(AtomString.ATOM_EXT_current, (Object) widgetNode);
        jSONObject.put("targetNodeId", (Object) string);
        jSONObject.put("data", (Object) jSONArray);
        jSONObject.put("recyclerNodeId", (Object) aKBaseAbilityData.getString("recyclerNodeId"));
        jSONObject.put(TypedValues.CycleType.S_WAVE_OFFSET, (Object) aKBaseAbilityData.getString(TypedValues.CycleType.S_WAVE_OFFSET));
        jSONObject.put("isRelative", (Object) aKBaseAbilityData.getBoolean("isRelative"));
        jSONObject.put("isRelativeOrder", (Object) aKBaseAbilityData.getBoolean("isRelativeOrder"));
        dXRecyclerLayout.postEvent(getPostEvent(jSONObject, dXUIAbilityRuntimeContext));
        return new AKAbilityFinishedResult();
    }
}
