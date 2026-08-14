package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: NextRPC.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsNextRPCAbility extends AbsAbilityLifecycle {
    public abstract void bind(@NotNull IAbilityContext iAbilityContext, @NotNull NextRPCBindParams nextRPCBindParams, @NotNull IAbilityCallback iAbilityCallback);

    public abstract void cancel(@NotNull IAbilityContext iAbilityContext, @NotNull NextRPCCancelParams nextRPCCancelParams, @NotNull IAbilityCallback iAbilityCallback);

    public abstract void request(@NotNull IAbilityContext iAbilityContext, @NotNull NextRPCRequestParams nextRPCRequestParams, @NotNull INextRPCRequestNextRPCEvents iNextRPCRequestNextRPCEvents);

    public abstract void unbind(@NotNull IAbilityContext iAbilityContext, @NotNull NextRPCBindParams nextRPCBindParams, @NotNull IAbilityCallback iAbilityCallback);
}
