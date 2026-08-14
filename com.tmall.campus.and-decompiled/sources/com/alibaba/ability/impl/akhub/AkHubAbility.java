package com.alibaba.ability.impl.akhub;

import com.alibaba.ability.base.AbsBaseAbility;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.AbilityEnv;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.env.IAbilityEnv;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityEngineConfig;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.utils.AbilityUtils;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AkHubAbility.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class AkHubAbility extends AbsBaseAbility {
    public AKAbilityEngine akEngine;

    @Override // com.alibaba.ability.IAbility
    @NotNull
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.akEngine == null) {
            IAbilityEnv abilityEnv = context.getAbilityEnv();
            if (abilityEnv == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.alibaba.ability.env.AbilityEnv");
            }
            this.akEngine = new AKAbilityEngine((AbilityEnv) abilityEnv, (AKAbilityEngineConfig) null);
        }
        JSONObject jSONObject = new JSONObject(params);
        AKAbilityRuntimeContext akCtx = AbilityUtils.toAkCtx(context);
        if (akCtx.getAbilityEngine() == null) {
            akCtx.setAbilityEngine(this.akEngine);
        }
        Unit unit = Unit.INSTANCE;
        ExecuteResult megaResult = AbilityUtils.toMegaResult(AbilityUtils.exeAbility(api, jSONObject, akCtx, AbilityUtils.genMega2AkCallback(callback), true));
        Intrinsics.checkNotNullExpressionValue(megaResult, "toMegaResult(\n          …e\n            )\n        )");
        return megaResult;
    }
}
