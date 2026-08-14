package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.IAbilityResult;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NextRPC.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class NextRPCErrorInfo implements IAbilityResult {

    @JvmField
    @Nullable
    public String errorMsg;

    @JvmField
    @Nullable
    public String mappingCode;

    @JvmField
    @Nullable
    public String responseCode;

    @JvmField
    @Nullable
    public String retCode;
}
