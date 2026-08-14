package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Container.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ContainerSwizzleTabParams {

    @JvmField
    public int originIndex;

    @JvmField
    public int targetIndex;

    public ContainerSwizzleTabParams() {
    }

    public ContainerSwizzleTabParams(@Nullable Map<String, ? extends Object> map) {
        this();
        Integer intValueOrDefault = MegaUtils.getIntValueOrDefault(map, "originIndex", null);
        if (intValueOrDefault == null) {
            throw new RuntimeException("originIndex 参数必传！");
        }
        this.originIndex = intValueOrDefault.intValue();
        Integer intValueOrDefault2 = MegaUtils.getIntValueOrDefault(map, "targetIndex", null);
        if (intValueOrDefault2 == null) {
            throw new RuntimeException("targetIndex 参数必传！");
        }
        this.targetIndex = intValueOrDefault2.intValue();
    }
}
