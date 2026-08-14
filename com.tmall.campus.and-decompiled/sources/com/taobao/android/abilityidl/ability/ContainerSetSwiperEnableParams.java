package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Container.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ContainerSetSwiperEnableParams {

    @JvmField
    public boolean enable;

    @JvmField
    public int tabIndex;

    public ContainerSetSwiperEnableParams() {
    }

    public ContainerSetSwiperEnableParams(@Nullable Map<String, ? extends Object> map) {
        this();
        Boolean booleanValueOrDefault = MegaUtils.getBooleanValueOrDefault(map, "enable", null);
        if (booleanValueOrDefault == null) {
            throw new RuntimeException("enable 参数必传！");
        }
        this.enable = booleanValueOrDefault.booleanValue();
        Integer intValueOrDefault = MegaUtils.getIntValueOrDefault(map, "tabIndex", null);
        if (intValueOrDefault == null) {
            throw new RuntimeException("tabIndex 参数必传！");
        }
        this.tabIndex = intValueOrDefault.intValue();
    }
}
