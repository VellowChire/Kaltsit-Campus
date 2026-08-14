package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UT.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class UTUpdateNextPagePropertiesParams {

    @JvmField
    @Nullable
    public Map<String, ? extends Object> utData;

    public UTUpdateNextPagePropertiesParams() {
    }

    public UTUpdateNextPagePropertiesParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.utData = MegaUtils.getMapValueOrDefault(map, "utData");
    }
}
