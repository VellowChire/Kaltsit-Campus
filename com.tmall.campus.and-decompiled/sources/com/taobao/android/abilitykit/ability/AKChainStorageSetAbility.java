package com.taobao.android.abilitykit.ability;

import android.text.TextUtils;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.megautils.KeyPathUtils;

/* JADX INFO: loaded from: classes6.dex */
public class AKChainStorageSetAbility extends AKBaseAbility {
    public static final String CHAIN_STORAGE_SET_KEY = "-672072475718291693";
    private static final String KEY_SET_KEY = "key";
    private static final String KEY_SET_VALUE = "value";

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    public AKAbilityExecuteResult onExecuteWithData(AKBaseAbilityData aKBaseAbilityData, AKAbilityRuntimeContext aKAbilityRuntimeContext, AKIAbilityCallback aKIAbilityCallback) {
        String string = aKBaseAbilityData.getString("key");
        if (TextUtils.isEmpty(string)) {
            return new AKAbilityErrorResult(new AKAbilityError(10007, "KEY 入参为空"), false);
        }
        Object obj = aKBaseAbilityData.get("value");
        if ("1.0".equals(aKBaseAbilityData.getVersion())) {
            aKAbilityRuntimeContext.getChainStorage().put(string, obj);
        } else if (!KeyPathUtils.setValue(string, aKAbilityRuntimeContext.getChainStorage(), obj)) {
            return new AKAbilityErrorResult(new AKAbilityError(10007, "更新数据出错"), false);
        }
        return new AKAbilityFinishedResult();
    }
}
