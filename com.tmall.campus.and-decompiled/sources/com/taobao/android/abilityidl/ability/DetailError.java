package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.IAbilityResult;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Detail.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class DetailError implements IAbilityResult {

    @JvmField
    @Nullable
    public String errorCode;

    @JvmField
    @Nullable
    public String errorMSG;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> userInfo;
}
