package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: OpenContainer.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsOpenContainerAbility extends AbsAbilityLifecycle {
    public abstract void preLoadAppInfo(@NotNull IAbilityContext iAbilityContext, @NotNull OpenContainerAppInfoModel openContainerAppInfoModel, @NotNull IOpenContainerLoadAppInfoCallbackEvents iOpenContainerLoadAppInfoCallbackEvents);
}
