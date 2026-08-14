package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NavBar.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class NavBarTheme {

    @JvmField
    @NotNull
    public String theme;

    public NavBarTheme() {
        this.theme = "";
    }

    public NavBarTheme(@Nullable Map<String, ? extends Object> map) {
        this();
        String strCast2Enum = NavBarThemeEnum.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, "theme", null));
        if (strCast2Enum == null) {
            throw new RuntimeException("theme 参数必传！");
        }
        this.theme = strCast2Enum;
    }
}
