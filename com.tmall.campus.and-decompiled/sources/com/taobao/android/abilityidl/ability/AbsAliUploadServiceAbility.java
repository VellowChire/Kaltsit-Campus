package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AliUploadService.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsAliUploadServiceAbility extends AbsAbilityLifecycle {
    public abstract void cancel(@NotNull IAbilityContext iAbilityContext, @NotNull IAbilityCallback iAbilityCallback);

    public abstract void upload(@NotNull IAbilityContext iAbilityContext, @NotNull AliUploadServiceUploaderParams aliUploadServiceUploaderParams, @NotNull IAliUploadServiceUploaderEvents iAliUploadServiceUploaderEvents);
}
