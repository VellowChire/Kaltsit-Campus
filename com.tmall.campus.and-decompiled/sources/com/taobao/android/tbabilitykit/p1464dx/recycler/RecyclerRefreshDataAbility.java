package com.taobao.android.tbabilitykit.p1464dx.recycler;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.utils.JsonUtil;
import com.taobao.android.dinamicx.eventchain.DXUIAbilityRuntimeContext;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public class RecyclerRefreshDataAbility extends RecyclerBaseAbility {
    private static final int ABILITY_ERROR_RECYCLER_REFRESH_DATA = 30007;
    public static final String RECYCLERREFRESHDATA = "-7285141697498298699";

    @Override // com.taobao.android.tbabilitykit.p1464dx.recycler.RecyclerBaseAbility
    public int getAbilityErrorType() {
        return 30007;
    }

    @Override // com.taobao.android.tbabilitykit.p1464dx.recycler.RecyclerBaseAbility
    public AKAbilityExecuteResult onPostMessageWithData(AKBaseAbilityData aKBaseAbilityData, DXRecyclerLayout dXRecyclerLayout, DXWidgetNode dXWidgetNode, DXUIAbilityRuntimeContext dXUIAbilityRuntimeContext) {
        JSONArray jSONArray;
        try {
            jSONArray = aKBaseAbilityData.getJSONArray("data");
        } catch (Exception e) {
            e.printStackTrace();
            jSONArray = null;
        }
        if (jSONArray == null) {
            return new AKAbilityErrorResult(new AKAbilityError(30007, "data参数解析异常"), true);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("method", DXRecyclerLayout.MSG_METHOD_REFRESH_DATA);
        jSONObject.put("data", (Object) jSONArray);
        jSONObject.put("resetScroll", (Object) Boolean.valueOf(JsonUtil.getBoolean(aKBaseAbilityData.getParams(), "resetScroll", false)));
        dXRecyclerLayout.postEvent(getPostEvent(jSONObject, dXUIAbilityRuntimeContext));
        return new AKAbilityFinishedResult();
    }
}
