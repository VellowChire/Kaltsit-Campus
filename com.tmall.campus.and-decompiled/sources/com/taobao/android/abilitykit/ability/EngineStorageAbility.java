package com.taobao.android.abilitykit.ability;

import com.alibaba.ability.IAbility;
import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.AbilityEnv;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.env.IAbilityEnv;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.megautils.KeyPathUtils;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: EngineStorageAbility.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class EngineStorageAbility implements IAbility {

    @NotNull
    public static final String API_GET = "get";

    @NotNull
    public static final String API_REMOVE = "remove";

    @NotNull
    public static final String API_SET = "set";

    @NotNull
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: EngineStorageAbility.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.alibaba.ability.IAbility
    @NotNull
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull AbilityCallback callback) {
        AKAbilityEngine aKAbilityEngine;
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IAbilityEnv abilityEnv = context.getAbilityEnv();
        if (!(abilityEnv instanceof AbilityEnv)) {
            abilityEnv = null;
        }
        AbilityEnv abilityEnv2 = (AbilityEnv) abilityEnv;
        if (abilityEnv2 == null || (aKAbilityEngine = (AKAbilityEngine) abilityEnv2.getUserEnv()) == null) {
            return new ErrorResult("400", "NoAkEngine", (Map) null, 4, (DefaultConstructorMarker) null);
        }
        String stringValue = MegaUtils.getStringValue(params, "key", null);
        if (stringValue == null) {
            return new ErrorResult("400", "NoKey", (Map) null, 4, (DefaultConstructorMarker) null);
        }
        int iHashCode = api.hashCode();
        if (iHashCode != -934610812) {
            if (iHashCode == 102230) {
                if (api.equals("get")) {
                    JSONObject jSONObject = new JSONObject(1);
                    jSONObject.put("result", aKAbilityEngine.getEngineStorage().get(stringValue));
                    Unit unit = Unit.INSTANCE;
                    return new FinishResult(jSONObject, null, 2, null);
                }
            } else if (iHashCode == 113762 && api.equals("set")) {
                Object obj = params.get("value");
                if (!KeyPathUtils.setValue(stringValue, aKAbilityEngine.getEngineStorage(), obj)) {
                    return new ErrorResult("KeyPathSetFail", "Please check input: key=" + stringValue + ", value=" + obj, (Map) null, 4, (DefaultConstructorMarker) null);
                }
                return new FinishResult(null, null, 3, null);
            }
        } else if (api.equals(API_REMOVE)) {
            aKAbilityEngine.getEngineStorage().remove(stringValue);
            return new FinishResult(null, null, 3, null);
        }
        return new ErrorResult("501", (String) null, (Map) null, 6, (DefaultConstructorMarker) null);
    }
}
