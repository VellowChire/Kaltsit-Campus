package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AudioContext.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AudioContextPrepareParams {

    @JvmField
    @NotNull
    public String src;

    public AudioContextPrepareParams() {
        this.src = "";
    }

    public AudioContextPrepareParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "src", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("src 参数必传！");
        }
        this.src = stringValueOrDefault;
    }
}
