package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NavBar.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class NavBarTitleImage {

    @JvmField
    @NotNull
    public String url;

    public NavBarTitleImage() {
        this.url = "";
    }

    public NavBarTitleImage(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "url", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("url 参数必传！");
        }
        this.url = stringValueOrDefault;
    }
}
