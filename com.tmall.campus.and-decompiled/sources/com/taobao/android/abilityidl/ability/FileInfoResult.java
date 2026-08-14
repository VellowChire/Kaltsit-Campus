package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.IAbilityResult;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: File.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class FileInfoResult implements IAbilityResult {

    @JvmField
    @Nullable
    public Double accessTime;

    @JvmField
    @Nullable
    public String digest;

    @JvmField
    @Nullable
    public Double modifyTime;

    @JvmField
    @Nullable
    public Double size;

    @JvmField
    @Nullable
    public String type;
}
