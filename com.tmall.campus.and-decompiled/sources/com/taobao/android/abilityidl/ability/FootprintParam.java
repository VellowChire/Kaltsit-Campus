package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Footprint.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class FootprintParam {

    @JvmField
    @NotNull
    public String type;

    public FootprintParam() {
        this.type = "";
    }

    public FootprintParam(@Nullable Map<String, ? extends Object> map) {
        this();
        String strCast2Enum = FootprintType.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, "type", null));
        if (strCast2Enum == null) {
            throw new RuntimeException("type 参数必传！");
        }
        this.type = strCast2Enum;
    }
}
