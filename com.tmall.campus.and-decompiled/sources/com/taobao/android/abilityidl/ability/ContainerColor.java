package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Container.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ContainerColor {

    @JvmField
    @NotNull
    public String color;

    public ContainerColor() {
        this.color = "";
    }

    public ContainerColor(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "color", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("color 参数必传！");
        }
        this.color = stringValueOrDefault;
    }
}
