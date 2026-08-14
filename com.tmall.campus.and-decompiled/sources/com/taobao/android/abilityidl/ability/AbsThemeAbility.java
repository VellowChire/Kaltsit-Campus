package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsThemeAbility extends AbsAbilityLifecycle {
    public abstract void requestThemeInfo(@NotNull IAbilityContext iAbilityContext, @NotNull ThemeRequestThemeInfoParams themeRequestThemeInfoParams, @NotNull IThemeRequestThemeInfoEvents iThemeRequestThemeInfoEvents);

    public abstract void requestThemeType(@NotNull IAbilityContext iAbilityContext, @NotNull IThemeRequestThemeTypeEvents iThemeRequestThemeTypeEvents);
}
