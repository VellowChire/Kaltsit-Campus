package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AudioContext.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AudioContextBoolProperty {

    @JvmField
    public boolean value;

    public AudioContextBoolProperty() {
    }

    public AudioContextBoolProperty(@Nullable Map<String, ? extends Object> map) {
        this();
        Boolean booleanValueOrDefault = MegaUtils.getBooleanValueOrDefault(map, "value", null);
        if (booleanValueOrDefault == null) {
            throw new RuntimeException("value 参数必传！");
        }
        this.value = booleanValueOrDefault.booleanValue();
    }
}
