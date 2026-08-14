package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.IAbilityResult;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PrivacyCompliance.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class PrivacyComplianceMinorsStatusResult implements IAbilityResult {

    @JvmField
    @Nullable
    public String ageLevel;

    @JvmField
    @Nullable
    public Boolean isMinors;

    @JvmField
    @Nullable
    public Boolean isSystemMinors;
}
