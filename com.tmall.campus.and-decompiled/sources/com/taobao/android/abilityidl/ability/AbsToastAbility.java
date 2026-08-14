package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Toast.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsToastAbility extends AbsAbilityLifecycle {
    public abstract void show(@NotNull IAbilityContext iAbilityContext, @NotNull ToastShowParams toastShowParams, @NotNull IAbilityCallback iAbilityCallback);
}
