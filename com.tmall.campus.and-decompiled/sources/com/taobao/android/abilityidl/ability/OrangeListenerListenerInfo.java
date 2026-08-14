package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OrangeListener.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class OrangeListenerListenerInfo {

    @JvmField
    @NotNull
    public String group;

    public OrangeListenerListenerInfo() {
        this.group = "";
    }

    public OrangeListenerListenerInfo(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "group", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("group 参数必传！");
        }
        this.group = stringValueOrDefault;
    }
}
