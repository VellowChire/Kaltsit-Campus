package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.IAbilityResult;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: OrangeListener.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class OrangeListenerUpdateInfo implements IAbilityResult {

    @JvmField
    public boolean fromCache;

    @JvmField
    @NotNull
    public String group = "";

    @JvmField
    @NotNull
    public String configVersion = "";
}
