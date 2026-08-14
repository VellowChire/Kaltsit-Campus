package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UT.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class UTUpdatePageUtparamParams {

    @JvmField
    @Nullable
    public Boolean useTopVisiblePage;

    @JvmField
    @Nullable
    public String utParamJsonStr;

    public UTUpdatePageUtparamParams() {
    }

    public UTUpdatePageUtparamParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.useTopVisiblePage = MegaUtils.getBooleanValueOrDefault(map, "useTopVisiblePage", null);
        this.utParamJsonStr = MegaUtils.getStringValueOrDefault(map, "utParamJsonStr", null);
    }
}
