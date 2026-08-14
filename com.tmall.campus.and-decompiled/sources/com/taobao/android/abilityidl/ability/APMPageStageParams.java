package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: APM.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class APMPageStageParams {

    @JvmField
    @NotNull
    public String key;

    @JvmField
    public double value;

    public APMPageStageParams() {
        this.key = "";
    }

    public APMPageStageParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "key", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("key 参数必传！");
        }
        this.key = stringValueOrDefault;
        Double doubleValueOrDefault = MegaUtils.getDoubleValueOrDefault(map, "value", null);
        if (doubleValueOrDefault == null) {
            throw new RuntimeException("value 参数必传！");
        }
        this.value = doubleValueOrDefault.doubleValue();
    }
}
