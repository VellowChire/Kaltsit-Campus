package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.IAbilityResult;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NextRPC.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class NextRPCMtopResponse implements IAbilityResult {

    @JvmField
    @Nullable
    public String currentId;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> data;

    @JvmField
    @Nullable
    public NextRPCErrorInfo errorInfo;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> responseHeader;

    @JvmField
    @Nullable
    public String strBody;
}
