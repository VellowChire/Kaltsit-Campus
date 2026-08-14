package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: APM.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsAPMAbility extends AbsAbilityLifecycle {
    public abstract void addPageProperty(@NotNull IAbilityContext iAbilityContext, @NotNull APMPagePropertyParams aPMPagePropertyParams, @NotNull IAPMResultEvents iAPMResultEvents);

    public abstract void addPageStage(@NotNull IAbilityContext iAbilityContext, @NotNull APMPageStageParams aPMPageStageParams, @NotNull IAPMResultEvents iAPMResultEvents);

    @NotNull
    public abstract Result<APMProcedureResult, ErrorResult> getCurrentProcedure(@NotNull IAbilityContext iAbilityContext);

    public abstract void requestSubCurrentProcedure(@NotNull IAbilityContext iAbilityContext, @NotNull IAPMProcedureGetterEvent iAPMProcedureGetterEvent);
}
