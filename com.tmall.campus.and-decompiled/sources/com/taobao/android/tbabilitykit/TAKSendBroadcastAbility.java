package com.taobao.android.tbabilitykit;

import android.content.Intent;
import android.text.TextUtils;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.alibaba.fastjson.JSONObject;
import com.taobao.accs.common.Constants;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.utils.JsonUtil;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class TAKSendBroadcastAbility extends AKBaseAbility {
    public static final String SENDBROADCAST = "-2419143124621388726";

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    public AKAbilityExecuteResult onExecuteWithData(AKBaseAbilityData aKBaseAbilityData, AKAbilityRuntimeContext aKAbilityRuntimeContext, AKIAbilityCallback aKIAbilityCallback) {
        if (aKBaseAbilityData != null) {
            String string = JsonUtil.getString(aKBaseAbilityData.getParams(), "action", "");
            if (!TextUtils.isEmpty(string)) {
                Intent intent = new Intent(string);
                JSONObject jSONObject = JsonUtil.getJSONObject(aKBaseAbilityData.getParams(), "content", null);
                if (jSONObject != null) {
                    intent.putExtra("content", jSONObject.toJSONString());
                }
                JSONObject jSONObject2 = JsonUtil.getJSONObject(aKBaseAbilityData.getParams(), Constants.KEY_USER_ID, null);
                if (jSONObject2 != null) {
                    for (Map.Entry<String, Object> entry : jSONObject2.entrySet()) {
                        intent.putExtra(entry.getKey().toString(), entry.getValue().toString());
                    }
                }
                LocalBroadcastManager.getInstance(aKAbilityRuntimeContext.getContext()).sendBroadcast(intent);
            } else {
                return new AKAbilityErrorResult(new AKAbilityError(-100001, "action is null"), false);
            }
        }
        return new AKAbilityFinishedResult();
    }
}
