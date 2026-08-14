package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NavBar.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class NavBarTitle {

    @JvmField
    @NotNull
    public String title;

    public NavBarTitle() {
        this.title = "";
    }

    public NavBarTitle(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "title", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("title 参数必传！");
        }
        this.title = stringValueOrDefault;
    }
}
