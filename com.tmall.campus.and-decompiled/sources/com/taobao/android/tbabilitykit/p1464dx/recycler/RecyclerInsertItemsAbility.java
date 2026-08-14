package com.taobao.android.tbabilitykit.p1464dx.recycler;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.dinamicx.eventchain.DXUIAbilityRuntimeContext;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: loaded from: classes6.dex */
public class RecyclerInsertItemsAbility extends RecyclerBaseAbility {
    private static final int ABILITY_ERROR_RECYCLER_INSERT_ITEMS = 30003;
    public static final String DXRECYCLERINSERTITEMS = "5583930555706880739";

    @Override // com.taobao.android.tbabilitykit.p1464dx.recycler.RecyclerBaseAbility
    public int getAbilityErrorType() {
        return 30003;
    }

    @Override // com.taobao.android.tbabilitykit.p1464dx.recycler.RecyclerBaseAbility
    public AKAbilityExecuteResult onPostMessageWithData(AKBaseAbilityData aKBaseAbilityData, DXRecyclerLayout dXRecyclerLayout, DXWidgetNode dXWidgetNode, DXUIAbilityRuntimeContext dXUIAbilityRuntimeContext) {
        DXWidgetNode widgetNode;
        JSONArray jSONArray;
        String string = aKBaseAbilityData.getString("targetNodeId");
        if (!TextUtils.isEmpty(string)) {
            widgetNode = dXWidgetNode.queryWidgetNodeByUserId(string);
        } else {
            widgetNode = dXUIAbilityRuntimeContext.getWidgetNode();
        }
        if (widgetNode == null) {
            return createErrorResult("当前widgetNode为空", true);
        }
        int i = aKBaseAbilityData.getInt("startIndex");
        String string2 = aKBaseAbilityData.getString("refreshType");
        try {
            jSONArray = aKBaseAbilityData.getJSONArray("data");
        } catch (Exception e) {
            e.printStackTrace();
            jSONArray = null;
        }
        if (jSONArray == null) {
            return new AKAbilityErrorResult(new AKAbilityError(30003, "data参数解析异常"), true);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("method", DXRecyclerLayout.MSG_METHOD_INSERT_ITEMS);
        jSONObject.put("data", (Object) jSONArray);
        jSONObject.put(AtomString.ATOM_EXT_current, (Object) widgetNode);
        jSONObject.put("startIndex", (Object) Integer.valueOf(i));
        jSONObject.put("refreshType", (Object) string2);
        dXRecyclerLayout.postEvent(getPostEvent(jSONObject, dXUIAbilityRuntimeContext));
        return new AKAbilityFinishedResult();
    }
}
