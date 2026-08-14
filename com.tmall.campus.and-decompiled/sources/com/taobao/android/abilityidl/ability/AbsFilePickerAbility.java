package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: FilePicker.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsFilePickerAbility extends AbsAbilityLifecycle {
    public abstract void open(@NotNull IAbilityContext iAbilityContext, @NotNull FilePickerParam filePickerParam, @NotNull IFilePickerEvents iFilePickerEvents);
}
