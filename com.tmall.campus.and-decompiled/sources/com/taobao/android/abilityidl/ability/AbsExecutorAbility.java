package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.AbsAbilityLifecycle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Executor.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsExecutorAbility extends AbsAbilityLifecycle {
    public abstract void batchExecute(@NotNull IAbilityContext iAbilityContext, @NotNull ExecutorBatchExecute executorBatchExecute, @NotNull IExecutorFinishEvents iExecutorFinishEvents);
}
