package com.taobao.android.tbabilitykit.p1464dx.recycler;

import android.text.TextUtils;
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
public class RecyclerDeleteItemsAbility extends RecyclerBaseAbility {
    private static final int ABILITY_ERROR_RECYCLER_DELETE_ITEMS = 30002;
    public static final String RECYCLERDELETEITEMS = "569819291112290497";

    @Override // com.taobao.android.tbabilitykit.p1464dx.recycler.RecyclerBaseAbility
    public int getAbilityErrorType() {
        return 30002;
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
        try {
            jSONArray = aKBaseAbilityData.getJSONArray("data");
        } catch (Exception e) {
            e.printStackTrace();
            jSONArray = null;
        }
        if (jSONArray == null) {
            return createErrorResult("data参数解析异常", true);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("method", DXRecyclerLayout.MSG_METHOD_DELETE_ITEMS);
        jSONObject.put("data", (Object) jSONArray);
        jSONObject.put(AtomString.ATOM_EXT_current, (Object) widgetNode);
        jSONObject.put("refreshType", (Object) aKBaseAbilityData.getString("refreshType"));
        jSONObject.put("params", (Object) aKBaseAbilityData.getParams());
        dXRecyclerLayout.postEvent(getPostEvent(jSONObject, dXUIAbilityRuntimeContext));
        return new AKAbilityFinishedResult();
    }
}
