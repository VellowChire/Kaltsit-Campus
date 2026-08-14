package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CacheTracker.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsCacheTrackerAbility extends AbsAbilityLifecycle {
    public abstract void report(@NotNull IAbilityContext iAbilityContext, @NotNull CacheTrackerCacheStatParams cacheTrackerCacheStatParams, @NotNull IAbilityCallback iAbilityCallback);
}
