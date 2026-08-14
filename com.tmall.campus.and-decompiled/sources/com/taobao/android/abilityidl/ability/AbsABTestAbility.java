package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ABTest.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsABTestAbility extends AbsAbilityLifecycle {
    @NotNull
    public abstract Result<String, ErrorResult> getVariation(@NotNull IAbilityContext iAbilityContext, @NotNull ABTestGetVariationParams aBTestGetVariationParams);
}
