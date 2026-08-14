package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Container.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ContainerRemoveSwiperItemParams {

    @JvmField
    public int index;

    @JvmField
    public int tabIndex;

    public ContainerRemoveSwiperItemParams() {
    }

    public ContainerRemoveSwiperItemParams(@Nullable Map<String, ? extends Object> map) {
        this();
        Integer intValueOrDefault = MegaUtils.getIntValueOrDefault(map, "tabIndex", null);
        if (intValueOrDefault == null) {
            throw new RuntimeException("tabIndex 参数必传！");
        }
        this.tabIndex = intValueOrDefault.intValue();
        Integer intValueOrDefault2 = MegaUtils.getIntValueOrDefault(map, "index", null);
        if (intValueOrDefault2 == null) {
            throw new RuntimeException("index 参数必传！");
        }
        this.index = intValueOrDefault2.intValue();
    }
}
