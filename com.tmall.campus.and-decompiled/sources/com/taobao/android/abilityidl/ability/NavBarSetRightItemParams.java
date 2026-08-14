package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NavBar.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class NavBarSetRightItemParams {

    @JvmField
    @NotNull
    public String darkImageUrl;

    @JvmField
    @NotNull
    public String lightImageUrl;

    public NavBarSetRightItemParams() {
        this.lightImageUrl = "";
        this.darkImageUrl = "";
    }

    public NavBarSetRightItemParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "lightImageUrl", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("lightImageUrl 参数必传！");
        }
        this.lightImageUrl = stringValueOrDefault;
        String stringValueOrDefault2 = MegaUtils.getStringValueOrDefault(map, "darkImageUrl", null);
        if (stringValueOrDefault2 == null) {
            throw new RuntimeException("darkImageUrl 参数必传！");
        }
        this.darkImageUrl = stringValueOrDefault2;
    }
}
