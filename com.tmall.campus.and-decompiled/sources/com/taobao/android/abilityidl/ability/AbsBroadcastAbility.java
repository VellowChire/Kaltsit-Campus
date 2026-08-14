package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Broadcast.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsBroadcastAbility extends AbsAbilityLifecycle {
    public abstract void addEventListener(@NotNull IAbilityContext iAbilityContext, @NotNull BroadcastAddEventListenerParams broadcastAddEventListenerParams, @NotNull IBroadcastEvents iBroadcastEvents);

    public abstract void dispatchEvent(@NotNull IAbilityContext iAbilityContext, @NotNull BroadcastDispatchEventParams broadcastDispatchEventParams, @NotNull IAbilityCallback iAbilityCallback);

    public abstract void removeEventListener(@NotNull IAbilityContext iAbilityContext, @NotNull BroadcastRemoveEventParams broadcastRemoveEventParams, @NotNull IAbilityCallback iAbilityCallback);
}
