package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UT.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class UTUpdateNextPageUtparamCntParams {

    @JvmField
    @Nullable
    public String utParamJsonStr;

    public UTUpdateNextPageUtparamCntParams() {
    }

    public UTUpdateNextPageUtparamCntParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.utParamJsonStr = MegaUtils.getStringValueOrDefault(map, "utParamJsonStr", null);
    }
}
