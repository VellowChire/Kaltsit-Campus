package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Container.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ContainerTabBarBadgeSetParams {

    @JvmField
    public int index;

    @JvmField
    @NotNull
    public String text;

    public ContainerTabBarBadgeSetParams() {
        this.text = "";
    }

    public ContainerTabBarBadgeSetParams(@Nullable Map<String, ? extends Object> map) {
        this();
        Integer intValueOrDefault = MegaUtils.getIntValueOrDefault(map, "index", null);
        if (intValueOrDefault == null) {
            throw new RuntimeException("index 参数必传！");
        }
        this.index = intValueOrDefault.intValue();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "text", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("text 参数必传！");
        }
        this.text = stringValueOrDefault;
    }
}
