package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.IAbilityResult;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Accs.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AccsConnectFailResult implements IAbilityResult {

    @JvmField
    @Nullable
    public Boolean connected;

    @JvmField
    @Nullable
    public Integer errorCode;

    @JvmField
    @Nullable
    public String errordetail;

    @JvmField
    @Nullable
    public String tag;
}
