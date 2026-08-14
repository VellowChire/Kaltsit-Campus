package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: App.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsAppAbility extends AbsAbilityLifecycle {
    @NotNull
    public abstract Result<Double, ErrorResult> getBottomBarHeight(@NotNull IAbilityContext iAbilityContext);

    @NotNull
    public abstract Result<String, ErrorResult> getEnv(@NotNull IAbilityContext iAbilityContext);

    @NotNull
    public abstract Result<AppGetInfoResult, ErrorResult> getInfo(@NotNull IAbilityContext iAbilityContext);

    @NotNull
    public abstract Result<Double, ErrorResult> getNavBarHeight(@NotNull IAbilityContext iAbilityContext);

    @NotNull
    public abstract Result<String, ErrorResult> getTTID(@NotNull IAbilityContext iAbilityContext);

    @NotNull
    public abstract Result<String, ErrorResult> getUTDID(@NotNull IAbilityContext iAbilityContext);

    @NotNull
    public abstract Result<String, ErrorResult> getVersion(@NotNull IAbilityContext iAbilityContext);

    @NotNull
    public abstract Result<Boolean, ErrorResult> isForeground(@NotNull IAbilityContext iAbilityContext);

    public abstract void suspend(@NotNull IAbilityContext iAbilityContext, @NotNull IAbilityCallback iAbilityCallback);
}
