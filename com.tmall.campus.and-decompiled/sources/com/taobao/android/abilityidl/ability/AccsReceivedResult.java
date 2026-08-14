package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.IAbilityResult;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Accs.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AccsReceivedResult implements IAbilityResult {

    @JvmField
    @Nullable
    public Map<String, ? extends Object> data;

    @JvmField
    @Nullable
    public String dataID;

    @JvmField
    @Nullable
    public String serviceID;
}
