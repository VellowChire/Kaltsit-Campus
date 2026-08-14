package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Footprint.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsFootprintAbility extends AbsAbilityLifecycle {
    public abstract void requestFootprintList(@NotNull IAbilityContext iAbilityContext, @NotNull FootprintParam footprintParam, @NotNull IFootprintEvent iFootprintEvent);
}
