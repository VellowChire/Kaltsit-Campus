package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.IAbilityResult;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NextRPC.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class NextRPCFinishResult implements IAbilityResult {

    @JvmField
    @Nullable
    public String errorType;

    @JvmField
    @Nullable
    public Boolean isSuccess;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> performance;
}
