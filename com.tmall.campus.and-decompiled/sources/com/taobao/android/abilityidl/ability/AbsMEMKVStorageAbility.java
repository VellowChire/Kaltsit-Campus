package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MEMKVStorage.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsMEMKVStorageAbility extends AbsAbilityLifecycle {
    @NotNull
    public abstract Result<String, ErrorResult> getItem(@NotNull IAbilityContext iAbilityContext, @NotNull MEMKVStorageReadParam mEMKVStorageReadParam);

    @NotNull
    public abstract Result<Long, ErrorResult> getItemTTL(@NotNull IAbilityContext iAbilityContext, @NotNull MEMKVStorageReadParam mEMKVStorageReadParam);

    public abstract void removeItem(@NotNull IAbilityContext iAbilityContext, @NotNull MEMKVStorageReadParam mEMKVStorageReadParam, @NotNull IAbilityCallback iAbilityCallback);

    public abstract void setItem(@NotNull IAbilityContext iAbilityContext, @NotNull MEMKVStorageWriteParam mEMKVStorageWriteParam, @NotNull IAbilityCallback iAbilityCallback);

    public abstract void setItemTTL(@NotNull IAbilityContext iAbilityContext, @NotNull MEMKVStorageWriteTTLParam mEMKVStorageWriteTTLParam, @NotNull IAbilityCallback iAbilityCallback);
}
