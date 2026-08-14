package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Container.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ContainerTabSwitchParams {

    @JvmField
    @Nullable
    public Integer index;

    public ContainerTabSwitchParams() {
    }

    public ContainerTabSwitchParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.index = MegaUtils.getIntValueOrDefault(map, "index", null);
    }
}
