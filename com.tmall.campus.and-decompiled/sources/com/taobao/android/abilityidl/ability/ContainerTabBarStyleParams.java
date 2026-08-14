package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.taobao.accs.common.Constants;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Container.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ContainerTabBarStyleParams {

    @JvmField
    @NotNull
    public String mode;

    public ContainerTabBarStyleParams() {
        this.mode = "default";
    }

    public ContainerTabBarStyleParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String strCast2Enum = ContainerTabBarStyleMode.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, Constants.KEY_MODE, "default"));
        this.mode = strCast2Enum != null ? strCast2Enum : "default";
    }
}
