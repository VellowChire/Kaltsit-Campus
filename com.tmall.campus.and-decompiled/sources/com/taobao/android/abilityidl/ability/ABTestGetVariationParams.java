package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ABTest.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ABTestGetVariationParams {

    @JvmField
    @NotNull
    public String component;

    @JvmField
    @NotNull
    public String module;

    @JvmField
    @NotNull
    public String variable;

    public ABTestGetVariationParams() {
        this.component = "";
        this.module = "";
        this.variable = "";
    }

    public ABTestGetVariationParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "component", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("component 参数必传！");
        }
        this.component = stringValueOrDefault;
        String stringValueOrDefault2 = MegaUtils.getStringValueOrDefault(map, "module", null);
        if (stringValueOrDefault2 == null) {
            throw new RuntimeException("module 参数必传！");
        }
        this.module = stringValueOrDefault2;
        String stringValueOrDefault3 = MegaUtils.getStringValueOrDefault(map, "variable", null);
        if (stringValueOrDefault3 == null) {
            throw new RuntimeException("variable 参数必传！");
        }
        this.variable = stringValueOrDefault3;
    }
}
