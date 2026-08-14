package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PopCenter.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class PopCenterActionParams {

    @JvmField
    @NotNull
    public String action;

    public PopCenterActionParams() {
        this.action = "";
    }

    public PopCenterActionParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "action", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("action 参数必传！");
        }
        this.action = stringValueOrDefault;
    }
}
