package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ThemeRequestThemeInfoParams {

    @JvmField
    @Nullable
    public String moduleName;

    public ThemeRequestThemeInfoParams() {
    }

    public ThemeRequestThemeInfoParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.moduleName = MegaUtils.getStringValueOrDefault(map, "moduleName", null);
    }
}
