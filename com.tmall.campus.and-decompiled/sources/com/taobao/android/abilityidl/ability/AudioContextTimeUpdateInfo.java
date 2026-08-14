package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.IAbilityResult;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AudioContext.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AudioContextTimeUpdateInfo implements IAbilityResult {

    @JvmField
    @Nullable
    public Integer currentTime;

    @JvmField
    @Nullable
    public Integer duration;

    @JvmField
    @Nullable
    public Integer playableDuration;
}
