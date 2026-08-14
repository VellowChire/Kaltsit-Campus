package com.taobao.android.tbabilitykit.p1464dx.recycler;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.dinamicx.eventchain.DXUIAbilityRuntimeContext;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public class RecyclerUpdateStateAbility extends RecyclerBaseAbility {
    private static final int ABILITY_ERROR_RECYCLER_UPDATE_STATE = 30006;
    public static final String RECYCLERUPDATESTATE = "5078008358199333072";

    @Override // com.taobao.android.tbabilitykit.p1464dx.recycler.RecyclerBaseAbility
    public int getAbilityErrorType() {
        return 30006;
    }

    @Override // com.taobao.android.tbabilitykit.p1464dx.recycler.RecyclerBaseAbility
    public AKAbilityExecuteResult onPostMessageWithData(AKBaseAbilityData aKBaseAbilityData, DXRecyclerLayout dXRecyclerLayout, DXWidgetNode dXWidgetNode, DXUIAbilityRuntimeContext dXUIAbilityRuntimeContext) {
        String string = aKBaseAbilityData.getString("type");
        if (TextUtils.isEmpty(string)) {
            return new AKAbilityErrorResult(new AKAbilityError(getAbilityErrorType(), "type参数为空"), true);
        }
        String string2 = aKBaseAbilityData.getString("state");
        if (TextUtils.isEmpty(string2)) {
            return new AKAbilityErrorResult(new AKAbilityError(30006, "state参数为空"), true);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("method", (Object) ("DXRecyclerLayout#" + string));
        jSONObject.put("status", (Object) string2);
        dXRecyclerLayout.postEvent(getPostEvent(jSONObject, dXUIAbilityRuntimeContext));
        return new AKAbilityFinishedResult();
    }
}
