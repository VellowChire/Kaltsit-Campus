package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UT.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class UTUpdatePageNameParams {

    @JvmField
    @NotNull
    public String pageName;

    @JvmField
    @Nullable
    public Boolean useTopVisiblePage;

    public UTUpdatePageNameParams() {
        this.pageName = "";
    }

    public UTUpdatePageNameParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.useTopVisiblePage = MegaUtils.getBooleanValueOrDefault(map, "useTopVisiblePage", null);
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "pageName", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("pageName 参数必传！");
        }
        this.pageName = stringValueOrDefault;
    }
}
