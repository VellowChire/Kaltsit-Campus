package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Accelerometer.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsAccelerometerAbility extends AbsAbilityLifecycle {
    public abstract void setShakeListener(@NotNull IAbilityContext iAbilityContext, @NotNull AccelerometerShakeListenerParams accelerometerShakeListenerParams, @NotNull IAccelerometerShakeListenerEvents iAccelerometerShakeListenerEvents);

    public abstract void unsetShakeListener(@NotNull IAbilityContext iAbilityContext, @NotNull IAbilityCallback iAbilityCallback);
}
