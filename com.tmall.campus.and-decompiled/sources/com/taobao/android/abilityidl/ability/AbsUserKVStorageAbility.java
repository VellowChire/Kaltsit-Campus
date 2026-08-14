package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: UserKVStorage.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsUserKVStorageAbility extends AbsAbilityLifecycle {
    @NotNull
    public abstract Result<Object, ErrorResult> clear(@NotNull IAbilityContext iAbilityContext, @NotNull UserKVStorageBizParam userKVStorageBizParam);

    @NotNull
    public abstract Result<List<String>, ErrorResult> getAllKeys(@NotNull IAbilityContext iAbilityContext, @NotNull UserKVStorageBizParam userKVStorageBizParam);

    @NotNull
    public abstract Result<UserKVStorageCurrentInfo, ErrorResult> getCurrentInfo(@NotNull IAbilityContext iAbilityContext, @NotNull UserKVStorageBizParam userKVStorageBizParam);

    @NotNull
    public abstract Result<String, ErrorResult> getItem(@NotNull IAbilityContext iAbilityContext, @NotNull UserKVStorageReadParam userKVStorageReadParam);

    @NotNull
    public abstract Result<Object, ErrorResult> removeItem(@NotNull IAbilityContext iAbilityContext, @NotNull UserKVStorageReadParam userKVStorageReadParam);

    @NotNull
    public abstract Result<Object, ErrorResult> setItem(@NotNull IAbilityContext iAbilityContext, @NotNull UserKVStorageWriteParam userKVStorageWriteParam);
}
