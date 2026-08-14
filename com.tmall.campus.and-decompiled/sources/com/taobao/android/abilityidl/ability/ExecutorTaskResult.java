package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.IAbilityResult;
import java.util.List;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Executor.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ExecutorTaskResult implements IAbilityResult {

    @JvmField
    @Nullable
    public List<ExecutorAPIResult> apiResults;

    @JvmField
    @Nullable
    public String status;
}
