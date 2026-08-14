package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Location.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsLocationAbility extends AbsAbilityLifecycle {
    @NotNull
    public abstract Result<LocationData, ErrorResult> getCache(@NotNull IAbilityContext iAbilityContext);

    public abstract void request(@NotNull IAbilityContext iAbilityContext, @NotNull LocationRequestLocationParams locationRequestLocationParams, @NotNull ILocationRequestLocationEvents iLocationRequestLocationEvents);
}
