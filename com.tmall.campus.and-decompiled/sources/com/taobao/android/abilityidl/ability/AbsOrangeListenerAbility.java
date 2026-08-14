package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: OrangeListener.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsOrangeListenerAbility extends AbsAbilityLifecycle {
    public abstract void setListener(@NotNull IAbilityContext iAbilityContext, @NotNull OrangeListenerListenerInfo orangeListenerListenerInfo, @NotNull IOrangeListenerListener iOrangeListenerListener);

    public abstract void unsetListener(@NotNull IAbilityContext iAbilityContext, @NotNull IAbilityCallback iAbilityCallback);
}
