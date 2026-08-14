package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ImagePreview.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsImagePreviewAbility extends AbsAbilityLifecycle {
    public abstract void remove(@NotNull IAbilityContext iAbilityContext, @NotNull ImagePreviewRemoveParams imagePreviewRemoveParams, @NotNull IAbilityCallback iAbilityCallback);

    public abstract void show(@NotNull IAbilityContext iAbilityContext, @NotNull ImagePreviewShowParam imagePreviewShowParam, @NotNull IImagePreviewShowEvents iImagePreviewShowEvents);
}
