package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.IAbilityResult;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PopCenter.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class PopCenterTriggerSuccessResult implements IAbilityResult {

    @JvmField
    public boolean shouldPop;

    @JvmField
    @NotNull
    public String restrictCode = "";

    @JvmField
    @NotNull
    public String code = "";
}
