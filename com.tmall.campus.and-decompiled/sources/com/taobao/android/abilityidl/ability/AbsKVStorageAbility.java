package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: KVStorage.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsKVStorageAbility extends AbsAbilityLifecycle {
    @NotNull
    public abstract Result<Object, ErrorResult> clear(@NotNull IAbilityContext iAbilityContext, @NotNull KVStorageBizParam kVStorageBizParam);

    @NotNull
    public abstract Result<List<String>, ErrorResult> getAllKeys(@NotNull IAbilityContext iAbilityContext, @NotNull KVStorageBizParam kVStorageBizParam);

    @NotNull
    public abstract Result<KVStorageCurrentInfo, ErrorResult> getCurrentInfo(@NotNull IAbilityContext iAbilityContext, @NotNull KVStorageBizParam kVStorageBizParam);

    @NotNull
    public abstract Result<KVStorageCurrentInfoAndKeys, ErrorResult> getCurrentInfoAndKeys(@NotNull IAbilityContext iAbilityContext, @NotNull KVStorageBizParam kVStorageBizParam);

    @NotNull
    public abstract Result<String, ErrorResult> getItem(@NotNull IAbilityContext iAbilityContext, @NotNull KVStorageReadParam kVStorageReadParam);

    @NotNull
    public abstract Result<Object, ErrorResult> removeItem(@NotNull IAbilityContext iAbilityContext, @NotNull KVStorageReadParam kVStorageReadParam);

    @NotNull
    public abstract Result<Object, ErrorResult> setItem(@NotNull IAbilityContext iAbilityContext, @NotNull KVStorageWriteParam kVStorageWriteParam);
}
