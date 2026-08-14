package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.IAbilityResult;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HTTPRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class HTTPRequestResponseResult implements IAbilityResult {

    @JvmField
    @Nullable
    public String body;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> headers;

    @JvmField
    @Nullable
    public Integer status;
}
