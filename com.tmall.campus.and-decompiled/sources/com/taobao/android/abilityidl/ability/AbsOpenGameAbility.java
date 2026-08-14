package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: OpenGame.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsOpenGameAbility extends AbsAbilityLifecycle {
    public abstract void onFirstFrame(@NotNull IAbilityContext iAbilityContext, @NotNull IAbilityCallback iAbilityCallback);
}
