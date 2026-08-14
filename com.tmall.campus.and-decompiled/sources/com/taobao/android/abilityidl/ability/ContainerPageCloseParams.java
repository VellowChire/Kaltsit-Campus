package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Container.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ContainerPageCloseParams {

    @JvmField
    @Nullable
    public Boolean supportSwipeBack;

    public ContainerPageCloseParams() {
    }

    public ContainerPageCloseParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.supportSwipeBack = MegaUtils.getBooleanValueOrDefault(map, "supportSwipeBack", null);
    }
}
