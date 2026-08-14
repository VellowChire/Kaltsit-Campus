package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.IAbilityResult;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Executor.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ExecutorAPIResult implements IAbilityResult {

    @JvmField
    @Nullable
    public String name;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> result;

    @JvmField
    @Nullable
    public String status;
}
