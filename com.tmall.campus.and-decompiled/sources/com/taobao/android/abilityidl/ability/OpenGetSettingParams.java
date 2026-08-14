package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Open.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class OpenGetSettingParams {

    @JvmField
    @Nullable
    public Boolean withSubscriptions;

    public OpenGetSettingParams() {
    }

    public OpenGetSettingParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.withSubscriptions = MegaUtils.getBooleanValueOrDefault(map, "withSubscriptions", null);
    }
}
