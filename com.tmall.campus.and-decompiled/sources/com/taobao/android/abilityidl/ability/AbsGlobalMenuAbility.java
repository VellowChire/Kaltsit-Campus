package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: GlobalMenu.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsGlobalMenuAbility extends AbsAbilityLifecycle {
    public abstract void show(@NotNull IAbilityContext iAbilityContext, @NotNull GlobalMenuMenuParams globalMenuMenuParams, @NotNull IGlobalMenuEvents iGlobalMenuEvents);
}
