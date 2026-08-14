package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.IAbilityResult;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HTTPRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class HTTPRequestFailResult implements IAbilityResult {

    @JvmField
    @Nullable
    public String errorCode;

    @JvmField
    @Nullable
    public String errorMsg;
}
