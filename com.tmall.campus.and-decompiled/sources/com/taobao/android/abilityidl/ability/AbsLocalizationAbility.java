package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Localization.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsLocalizationAbility extends AbsAbilityLifecycle {
    @NotNull
    public abstract Result<String, ErrorResult> getLanguage(@NotNull IAbilityContext iAbilityContext);

    @NotNull
    public abstract Result<String, ErrorResult> getLocation(@NotNull IAbilityContext iAbilityContext);

    @NotNull
    public abstract Result<Boolean, ErrorResult> isCnSite(@NotNull IAbilityContext iAbilityContext);

    @NotNull
    public abstract Result<Boolean, ErrorResult> isI18nEdition(@NotNull IAbilityContext iAbilityContext);

    public abstract void setLocale(@NotNull IAbilityContext iAbilityContext, @NotNull LocalizationSetLocaleParams localizationSetLocaleParams, @NotNull ILocalizationSetLocaleEvents iLocalizationSetLocaleEvents);
}
