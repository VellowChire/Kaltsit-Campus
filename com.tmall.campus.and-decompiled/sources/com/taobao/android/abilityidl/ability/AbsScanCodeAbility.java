package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ScanCode.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsScanCodeAbility extends AbsAbilityLifecycle {
    public abstract void scan(@NotNull IAbilityContext iAbilityContext, @NotNull ScanCodeScanParams scanCodeScanParams, @NotNull IScanCodeCompletedEvents iScanCodeCompletedEvents);
}
