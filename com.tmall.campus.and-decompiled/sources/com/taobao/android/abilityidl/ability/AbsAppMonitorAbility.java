package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AppMonitor.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsAppMonitorAbility extends AbsAbilityLifecycle {
    public abstract void alarmFail(@NotNull IAbilityContext iAbilityContext, @NotNull AppMonitorAlarmFailParams appMonitorAlarmFailParams, @NotNull IAbilityCallback iAbilityCallback);

    public abstract void alarmSuccess(@NotNull IAbilityContext iAbilityContext, @NotNull AppMonitorAlarmSuccessParams appMonitorAlarmSuccessParams, @NotNull IAbilityCallback iAbilityCallback);

    public abstract void counter(@NotNull IAbilityContext iAbilityContext, @NotNull AppMonitorAlarmCountParams appMonitorAlarmCountParams, @NotNull IAbilityCallback iAbilityCallback);
}
