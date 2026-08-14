package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AudioContext.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AudioContextSeekParams {

    @JvmField
    public int position;

    public AudioContextSeekParams() {
    }

    public AudioContextSeekParams(@Nullable Map<String, ? extends Object> map) {
        this();
        Integer intValueOrDefault = MegaUtils.getIntValueOrDefault(map, "position", null);
        if (intValueOrDefault == null) {
            throw new RuntimeException("position 参数必传！");
        }
        this.position = intValueOrDefault.intValue();
    }
}
