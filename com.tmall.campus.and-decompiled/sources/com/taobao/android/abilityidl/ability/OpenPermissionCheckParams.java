package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Open.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class OpenPermissionCheckParams {

    @JvmField
    @NotNull
    public String apiName;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> params;

    public OpenPermissionCheckParams() {
        this.apiName = "";
    }

    public OpenPermissionCheckParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "apiName", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("apiName 参数必传！");
        }
        this.apiName = stringValueOrDefault;
        this.params = MegaUtils.getMapValueOrDefault(map, "params");
    }
}
