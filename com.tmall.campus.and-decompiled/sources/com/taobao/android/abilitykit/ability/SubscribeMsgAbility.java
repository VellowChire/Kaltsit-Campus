package com.taobao.android.abilitykit.ability;

import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.ability.AbilityMsgCenter;
import com.taobao.android.abilitykit.utils.JsonUtil;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: loaded from: classes6.dex */
public class SubscribeMsgAbility extends AKBaseAbility {
    public static final String SUBSCRIBEMSG_KEY = "5073668281949529077";

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    public AKAbilityExecuteResult onExecuteWithData(AKBaseAbilityData aKBaseAbilityData, AKAbilityRuntimeContext aKAbilityRuntimeContext, AKIAbilityCallback aKIAbilityCallback) {
        AKAbilityEngine abilityEngine = aKAbilityRuntimeContext.getAbilityEngine();
        if (abilityEngine == null) {
            return new AKAbilityErrorResult(new AKAbilityError(10013, "引擎为空"), true);
        }
        if (JsonUtil.getBoolean(aKBaseAbilityData.getParams(), AtomString.ATOM_EXT_replace, false)) {
            abilityEngine.getAbilityMsgCenter().unregisterReceiver(aKBaseAbilityData.getString("action"));
        }
        abilityEngine.getAbilityMsgCenter().registerReceiver(aKBaseAbilityData.getString("action"), new AbilityMsgCenter.MsgReceiver(aKIAbilityCallback, aKAbilityRuntimeContext, "true".equals(aKBaseAbilityData.getString("receiveOnce"))));
        return new AKAbilityFinishedResult();
    }
}
