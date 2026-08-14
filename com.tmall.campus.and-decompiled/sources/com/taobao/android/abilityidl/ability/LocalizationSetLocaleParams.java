package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Localization.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class LocalizationSetLocaleParams {

    @JvmField
    @NotNull
    public String language;

    @JvmField
    @NotNull
    public String location;

    public LocalizationSetLocaleParams() {
        this.language = "";
        this.location = "";
    }

    public LocalizationSetLocaleParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String strCast2Enum = LocalizationLanguage.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, "language", null));
        if (strCast2Enum == null) {
            throw new RuntimeException("language 参数必传！");
        }
        this.language = strCast2Enum;
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "location", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("location 参数必传！");
        }
        this.location = stringValueOrDefault;
    }
}
