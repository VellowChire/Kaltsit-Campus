package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.IAbilityResult;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UT.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class UTResultWithData implements IAbilityResult {

    @JvmField
    @Nullable
    public Boolean success;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> utData;
}
