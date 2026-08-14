package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Loading.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class LoadingParams {

    @JvmField
    @Nullable
    public String message;

    @JvmField
    @Nullable
    public String style;

    public LoadingParams() {
    }

    public LoadingParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.message = MegaUtils.getStringValueOrDefault(map, "message", null);
        this.style = LoadingStyle.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, "style", null));
    }
}
