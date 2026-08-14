package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: GeneralSetting.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsGeneralSettingAbility extends AbsAbilityLifecycle {
    @NotNull
    public abstract Result<String, ErrorResult> get(@NotNull IAbilityContext iAbilityContext, @NotNull GeneralSettingParams generalSettingParams);

    public abstract void setChangeListener(@NotNull IAbilityContext iAbilityContext, @NotNull GeneralSettingParams generalSettingParams, @NotNull IGeneralSettingChangeListenerEvents iGeneralSettingChangeListenerEvents);

    @NotNull
    public abstract Result<Object, ErrorResult> unsetChangeListener(@NotNull IAbilityContext iAbilityContext, @NotNull GeneralSettingParams generalSettingParams);
}
