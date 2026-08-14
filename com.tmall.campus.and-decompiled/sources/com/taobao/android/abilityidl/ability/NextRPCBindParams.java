package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NextRPC.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class NextRPCBindParams {

    @JvmField
    @NotNull
    public String serviceName;

    public NextRPCBindParams() {
        this.serviceName = "";
    }

    public NextRPCBindParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "serviceName", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("serviceName 参数必传！");
        }
        this.serviceName = stringValueOrDefault;
    }
}
