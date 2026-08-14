package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PrivacyCompliance.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsPrivacyComplianceAbility extends AbsAbilityLifecycle {
    public abstract void requestMinorsStatus(@NotNull IAbilityContext iAbilityContext, @NotNull IPrivacyComplianceMinorsStatusEvent iPrivacyComplianceMinorsStatusEvent);
}
