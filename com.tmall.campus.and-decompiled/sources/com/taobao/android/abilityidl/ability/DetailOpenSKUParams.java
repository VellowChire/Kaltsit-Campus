package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Detail.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class DetailOpenSKUParams {

    @JvmField
    @Nullable
    public String itemID;

    @JvmField
    @Nullable
    public String originalURL;

    @JvmField
    @NotNull
    public String token;

    public DetailOpenSKUParams() {
        this.token = "";
    }

    public DetailOpenSKUParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "token", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("token 参数必传！");
        }
        this.token = stringValueOrDefault;
        this.itemID = MegaUtils.getStringValueOrDefault(map, "itemID", null);
        this.originalURL = MegaUtils.getStringValueOrDefault(map, "originalURL", null);
    }
}
