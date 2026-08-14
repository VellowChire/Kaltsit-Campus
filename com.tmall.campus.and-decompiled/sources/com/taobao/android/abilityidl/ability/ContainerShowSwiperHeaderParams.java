package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Container.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ContainerShowSwiperHeaderParams {

    @JvmField
    @NotNull
    public String headerPageId;

    @JvmField
    public double height;

    public ContainerShowSwiperHeaderParams() {
        this.headerPageId = "";
    }

    public ContainerShowSwiperHeaderParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "headerPageId", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("headerPageId 参数必传！");
        }
        this.headerPageId = stringValueOrDefault;
        Double doubleValueOrDefault = MegaUtils.getDoubleValueOrDefault(map, "height", null);
        if (doubleValueOrDefault == null) {
            throw new RuntimeException("height 参数必传！");
        }
        this.height = doubleValueOrDefault.doubleValue();
    }
}
