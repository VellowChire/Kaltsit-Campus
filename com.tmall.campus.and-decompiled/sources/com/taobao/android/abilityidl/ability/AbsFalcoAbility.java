package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Falco.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsFalcoAbility extends AbsAbilityLifecycle {
    public abstract void updateScreenshotMonitorParams(@NotNull IAbilityContext iAbilityContext, @NotNull FalcoBizCustomParams falcoBizCustomParams, @NotNull IAbilityCallback iAbilityCallback);
}
