package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TinyApp.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsTinyAppAbility extends AbsAbilityLifecycle {
    public abstract void addUserActiveAddIconListener(@NotNull IAbilityContext iAbilityContext, @NotNull ITinyAppUserActiveAddIconEvents iTinyAppUserActiveAddIconEvents);

    public abstract void checkAddIconButton(@NotNull IAbilityContext iAbilityContext, @NotNull ITinyAppCheckAddIconButtonEvents iTinyAppCheckAddIconButtonEvents);

    public abstract void removeUserActiveAddIconListener(@NotNull IAbilityContext iAbilityContext, @NotNull IAbilityCallback iAbilityCallback);

    public abstract void showActiveReplacePopup(@NotNull IAbilityContext iAbilityContext, @NotNull IAbilityCallback iAbilityCallback);

    public abstract void showICONChangeGuide(@NotNull IAbilityContext iAbilityContext, @NotNull TinyAppICONChangeGuideParams tinyAppICONChangeGuideParams, @NotNull IAbilityCallback iAbilityCallback);
}
