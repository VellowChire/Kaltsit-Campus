package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ErrorViewWidget.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsErrorViewWidgetAbility extends AbsAbilityLifecycle {
    public abstract void dismiss(@NotNull IAbilityContext iAbilityContext, @NotNull IAbilityCallback iAbilityCallback);

    public abstract void show(@NotNull IAbilityContext iAbilityContext, @NotNull ErrorViewWidgetShowParams errorViewWidgetShowParams, @NotNull IErrorViewWidgetShowEvent iErrorViewWidgetShowEvent);
}
