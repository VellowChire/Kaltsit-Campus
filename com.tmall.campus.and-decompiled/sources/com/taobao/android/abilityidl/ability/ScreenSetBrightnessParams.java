package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.result.IAbilityResult;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Screen.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ScreenSetBrightnessParams implements IAbilityResult {

    @JvmField
    @Nullable
    public Integer brightness;

    public ScreenSetBrightnessParams() {
    }

    public ScreenSetBrightnessParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.brightness = MegaUtils.getIntValueOrDefault(map, "brightness", null);
    }
}
