package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Orange.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class OrangeGetParams {

    @JvmField
    @NotNull
    public String group;

    @JvmField
    @NotNull
    public String key;

    public OrangeGetParams() {
        this.group = "";
        this.key = "";
    }

    public OrangeGetParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "group", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("group 参数必传！");
        }
        this.group = stringValueOrDefault;
        String stringValueOrDefault2 = MegaUtils.getStringValueOrDefault(map, "key", null);
        if (stringValueOrDefault2 == null) {
            throw new RuntimeException("key 参数必传！");
        }
        this.key = stringValueOrDefault2;
    }
}
