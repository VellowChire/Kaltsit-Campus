package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: System.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsSystemAbility extends AbsAbilityLifecycle {
    @NotNull
    public abstract Result<String, ErrorResult> checkAppInstallStatus(@NotNull IAbilityContext iAbilityContext, @NotNull SystemCheckAppInstallStatusParams systemCheckAppInstallStatusParams);

    @NotNull
    public abstract Result<String, ErrorResult> checkLocation(@NotNull IAbilityContext iAbilityContext);

    @NotNull
    public abstract Result<Boolean, ErrorResult> isNFCReadingSupported(@NotNull IAbilityContext iAbilityContext);

    @NotNull
    public abstract Result<Boolean, ErrorResult> isVoiceOverOn(@NotNull IAbilityContext iAbilityContext);

    public abstract void openAppSettings(@NotNull IAbilityContext iAbilityContext, @NotNull IAbilityCallback iAbilityCallback);

    public abstract void openBrowser(@NotNull IAbilityContext iAbilityContext, @NotNull SystemOpenBrowserParams systemOpenBrowserParams, @NotNull IAbilityCallback iAbilityCallback);

    public abstract void openLocationSettings(@NotNull IAbilityContext iAbilityContext, @NotNull IAbilityCallback iAbilityCallback);

    public abstract void openNotificationSettings(@NotNull IAbilityContext iAbilityContext, @NotNull IAbilityCallback iAbilityCallback);

    public abstract void requestNotificationSettings(@NotNull IAbilityContext iAbilityContext, @NotNull ISystemNotificationEvents iSystemNotificationEvents);
}
