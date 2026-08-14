package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: RUM.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsRUMAbility extends AbsAbilityLifecycle {
    public abstract void addContainerProperty(@NotNull IAbilityContext iAbilityContext, @NotNull RUMPropertyParams rUMPropertyParams, @NotNull IRUMResultEvents iRUMResultEvents);

    public abstract void addContainerStage(@NotNull IAbilityContext iAbilityContext, @NotNull RUMStageParams rUMStageParams, @NotNull IRUMResultEvents iRUMResultEvents);

    public abstract void addCustomProperty(@NotNull IAbilityContext iAbilityContext, @NotNull RUMPropertyParams rUMPropertyParams, @NotNull IRUMResultEvents iRUMResultEvents);

    public abstract void addCustomStage(@NotNull IAbilityContext iAbilityContext, @NotNull RUMStageParams rUMStageParams, @NotNull IRUMResultEvents iRUMResultEvents);

    public abstract void addStandardProperty(@NotNull IAbilityContext iAbilityContext, @NotNull RUMPropertyParams rUMPropertyParams, @NotNull IRUMResultEvents iRUMResultEvents);

    public abstract void addStandardStage(@NotNull IAbilityContext iAbilityContext, @NotNull RUMStageParams rUMStageParams, @NotNull IRUMResultEvents iRUMResultEvents);

    @NotNull
    public abstract Result<RUMDataResult, ErrorResult> getCurrentPageData(@NotNull IAbilityContext iAbilityContext);
}
