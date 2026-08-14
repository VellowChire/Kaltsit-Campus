package com.taobao.android.dinamicx.eventchain;

import android.util.Log;
import com.alibaba.ability.IAbility;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.AKIBuilderAbility;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class DXLogAbility extends AKBaseAbility implements IAbility, AKIBuilderAbility {
    private static final String API_CHANGE = "log_change";
    private static final String API_LOGD = "logd";
    private static final String API_LOGE = "loge";
    private static DXLogAbility logAbility = new DXLogAbility();
    public static boolean swich = false;

    @Override // com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String str, @NotNull IAbilityContext iAbilityContext, @NotNull Map<String, ?> map, @NotNull AbilityCallback abilityCallback) {
        str.hashCode();
        switch (str) {
            case "logd":
                Log.d("DXLogAbility", JSON.toJSONString(map));
                break;
            case "loge":
                Log.e("DXLogAbility", JSON.toJSONString(map));
                break;
            case "log_change":
                swich = !swich;
                break;
        }
        return new FinishResult();
    }

    @Override // com.taobao.android.abilitykit.AKIBuilderAbility
    public AKBaseAbility build(Object obj) {
        return logAbility;
    }

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    public AKAbilityExecuteResult onExecuteWithData(AKBaseAbilityData aKBaseAbilityData, AKAbilityRuntimeContext aKAbilityRuntimeContext, AKIAbilityCallback aKIAbilityCallback) {
        Log.d("DXLogAbility", "onExecuteWithData" + JSON.toJSONString(aKBaseAbilityData));
        return new AKAbilityFinishedResult(new JSONObject());
    }
}
