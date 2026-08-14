package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: HDUserIntentAnalyzer.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsHDUserIntentAnalyzerAbility extends AbsAbilityLifecycle {
    public abstract void trigger(@NotNull IAbilityContext iAbilityContext, @NotNull HDUserIntentAnalyzerFeatureParams hDUserIntentAnalyzerFeatureParams, @NotNull IAbilityCallback iAbilityCallback);
}
